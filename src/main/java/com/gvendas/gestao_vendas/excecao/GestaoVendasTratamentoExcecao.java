package com.gvendas.gestao_vendas.excecao;

import org.apache.catalina.connector.Response;
import org.hibernate.validator.constraints.Length;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;

@ControllerAdvice
public class GestaoVendasTratamentoExcecao extends ResponseEntityExceptionHandler {

    public static final String NOT_BLANK = "NotBlank";
    public static final String LENGTH = "Length";

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatus status, WebRequest request) {

        List<Erro> erros = gerarListaDeErros(ex);
        return handleExceptionInternal(ex, erros, headers, HttpStatus.BAD_REQUEST, request);
    }

    @ExceptionHandler(EmptyResultDataAccessException.class)
    public ResponseEntity<Object> handleEmptyResultDataAccessException(EmptyResultDataAccessException ex, WebRequest request){
        String msgUsuario = "Recurso não encontrado.";
        String msgDesenvolvedor = ex.toString();
        List<Erro> erros = Arrays.asList(new Erro(msgUsuario, msgDesenvolvedor));
        return handleExceptionInternal(ex, erros, new HttpHeaders(), HttpStatus.NOT_FOUND, request);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Object> handleDataIntegrityViolationException(DataIntegrityViolationException ex, WebRequest request){
        String msgUsuario = "Recurso não encontrado";
        String msgDev = ex.toString();
        Erro erro = new Erro(msgUsuario, msgDev);
        return handleExceptionInternal(ex, erro, new HttpHeaders(), HttpStatus.BAD_REQUEST, request);
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<Object> handleNoSuchElementException(NoSuchElementException ex, WebRequest request){
        String msgUsuario = "Recurso não encontrado.";
        String msgDev = ex.toString();
        Erro erro = new Erro(msgUsuario, msgDev);
        return handleExceptionInternal(ex, erro, new HttpHeaders(), HttpStatus.BAD_REQUEST, request);
    }

    @ExceptionHandler(RegraNegocioException.class)
    public  ResponseEntity<Object> handleRegraNegocioException(RegraNegocioException ex, WebRequest request){
        String msgUsuario = ex.getMessage();
        String msgDev = ex.getMessage();
        Erro erro = new Erro(msgUsuario, msgDev);
        return handleExceptionInternal(ex, erro, new HttpHeaders(), HttpStatus.BAD_REQUEST, request);
    }

    List<Erro> gerarListaDeErros(BindingResult bindingResult){
        List<Erro> erros = new ArrayList<>();
        bindingResult.getFieldErrors().forEach(fieldError -> {
            String msgUsuario = tratarMsgErrorUsuario(fieldError);
            String msgDesenvolvedor = fieldError.toString();
            erros.add(new Erro(msgUsuario, msgDesenvolvedor));
        });

        return erros;
    }

    private String tratarMsgErrorUsuario(FieldError fieldError) {
        String code = fieldError.getCode();
        String defaultMessage = fieldError.getDefaultMessage();
        if(code.equals(NOT_BLANK)){
            return defaultMessage.concat(" é obrigatório.");
        }
        if(code.equals(LENGTH)){
            return defaultMessage.concat(String.format(" deve ter entre %s e %s caracteres", fieldError.getArguments()[2], fieldError.getArguments()[1]));
        }
        return fieldError.toString();
    }
}
