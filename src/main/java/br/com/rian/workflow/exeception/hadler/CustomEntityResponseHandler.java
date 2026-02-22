package br.com.rian.workflow.exeception.hadler;

import br.com.rian.workflow.exeception.ExeceptionResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.NoHandlerFoundException;

import java.util.Date;

@RestControllerAdvice
public class CustomEntityResponseHandler {

    private ExeceptionResponse buildResponse(String message, WebRequest request) {
        return new ExeceptionResponse(
                new Date(),
                message,
                request.getDescription(false)
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ExeceptionResponse> handleValidation(
            MethodArgumentNotValidException ex,
            WebRequest request) {

        String errorMessage = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getDefaultMessage())
                .findFirst()
                .orElse("Erro de validação");

        return new ResponseEntity<>(
                buildResponse(errorMessage, request),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ExeceptionResponse> handleMissingParam(
            MissingServletRequestParameterException ex,
            WebRequest request) {

        return new ResponseEntity<>(
                buildResponse("Parâmetro obrigatório ausente: " + ex.getParameterName(), request),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ExeceptionResponse> handleMethodNotAllowed(
            HttpRequestMethodNotSupportedException ex,
            WebRequest request) {

        return new ResponseEntity<>(
                buildResponse("Método HTTP não permitido para este endpoint", request),
                HttpStatus.METHOD_NOT_ALLOWED
        );
    }

    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<ExeceptionResponse> handleNotFound(
            NoHandlerFoundException ex,
            WebRequest request) {

        return new ResponseEntity<>(
                buildResponse("Endpoint não encontrado", request),
                HttpStatus.NOT_FOUND
        );
    }

    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public ResponseEntity<ExeceptionResponse> handleMediaType(
            HttpMediaTypeNotSupportedException ex,
            WebRequest request) {

        return new ResponseEntity<>(
                buildResponse("Content-Type não suportado", request),
                HttpStatus.UNSUPPORTED_MEDIA_TYPE
        );
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ExeceptionResponse> handleRuntime(
            RuntimeException ex,
            WebRequest request) {

        return new ResponseEntity<>(
                buildResponse(ex.getMessage(), request),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExeceptionResponse> handleGlobal(
            Exception ex,
            WebRequest request) {

        return new ResponseEntity<>(
                buildResponse("Erro interno do servidor", request),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}