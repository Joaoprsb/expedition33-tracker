package com.joaoprsb.expedition33tracker.exceptions;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.OffsetDateTime;
import java.util.List;

@Slf4j
@RestControllerAdvice
public class TratadorGlobalDeExcecoes {

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<ErroResposta> tratarNaoEncontrado(
            RecursoNaoEncontradoException ex,
            HttpServletRequest request
    ){
        return montarResposta(HttpStatus.NOT_FOUND, "Recurso não encontrado", ex.getMessage(), request, null);
    }
    @ExceptionHandler(ConflitoNegocioException.class)
    public ResponseEntity<ErroResposta> tratarConflito(
            ConflitoNegocioException ex,
            HttpServletRequest request
    ) {
        return montarResposta(HttpStatus.CONFLICT, "Conflito de negócio", ex.getMessage(), request, null);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResposta> tratarValidacao(
            MethodArgumentNotValidException ex,
            HttpServletRequest request
    ) {
        List<ErroResposta.ErroCampo> campos = ex.getBindingResult().getFieldErrors().stream()
                .map(erro -> new ErroResposta.ErroCampo(erro.getField(), erro.getDefaultMessage()))
                .toList();

        return montarResposta(
                HttpStatus.BAD_REQUEST,
                "Erro de validação",
                "Um ou mais campos estão inválidos.",
                request,
                campos
        );
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErroResposta> tratarTipoInvalido(
            MethodArgumentTypeMismatchException ex,
            HttpServletRequest request
    ) {
        String mensagem = "O parâmetro '%s' recebeu um valor inválido: '%s'."
                .formatted(ex.getName(), ex.getValue());
        return montarResposta(HttpStatus.BAD_REQUEST, "Parâmetro inválido", mensagem, request, null);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErroResposta> tratarJsonInvalido(
            HttpMessageNotReadableException ex,
            HttpServletRequest request
    ) {
        return montarResposta(
                HttpStatus.BAD_REQUEST,
                "JSON inválido",
                "O corpo da requisição está malformado ou com tipo de dado incorreto.",
                request,
                null
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroResposta> tratarErroGenerico(
            Exception ex,
            HttpServletRequest request
    ) {
        log.error("Erro inesperado em {} {}", request.getMethod(), request.getRequestURI(), ex);
        return montarResposta(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Erro interno",
                "Ocorreu um erro inesperado. Tente novamente mais tarde.",
                request,
                null
        );
    }

    private ResponseEntity<ErroResposta> montarResposta(
            HttpStatus status,
            String erro,
            String mensagem,
            HttpServletRequest request,
            List<ErroResposta.ErroCampo> campos
    ) {
        ErroResposta corpo = new ErroResposta(
                OffsetDateTime.now(),
                status.value(),
                erro,
                mensagem,
                request.getRequestURI(),
                campos
        );
        return ResponseEntity.status(status).body(corpo);
    }
}
