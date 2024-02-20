package com.ba.fingerprint.scannerservice.exception;

import lombok.Data;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class ExceptionHandlers {

    @ResponseBody
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(ServiceExceptionHolder.ServerNotFoundException.class)
    public ResponseEntity<?> handleServerNotFoundException(final ServiceExceptionHolder.ServerNotFoundException ex) {
        return new ResponseEntity<>(new ExceptionBean(ex.getCode(), ex.getMessage()), HttpStatus.BAD_REQUEST);
    }

    @ResponseBody
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(ServiceExceptionHolder.IdNotFoundInDBException.class)
    public ResponseEntity<?> handleIdNotFoundInDBException(final ServiceExceptionHolder.IdNotFoundInDBException ex) {
        return new ResponseEntity<>(new ExceptionBean(ex.getCode(), ex.getMessage()), HttpStatus.NOT_FOUND);
    }

    @ResponseBody
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(ServiceExceptionHolder.RefreshTokenException.class)
    public ResponseEntity<?> handleRefreshTokenException(final ServiceExceptionHolder.RefreshTokenException ex) {
        return new ResponseEntity<>(new ExceptionBean(ex.getCode(), ex.getMessage()), HttpStatus.NOT_FOUND);
    }

    @ResponseBody
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(ServiceExceptionHolder.ScannerException.class)
    public ResponseEntity<?> handleCustomException(final ServiceExceptionHolder.ScannerException ex) {
        return new ResponseEntity<>(new ExceptionBean(ex.getCode(), ex.getMessage()), HttpStatus.BAD_REQUEST);
    }

    @ResponseBody
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(FingerprintException.class)
    public ResponseEntity<?> handleCustomException(final FingerprintException ex) {
        return new ResponseEntity<>(new ExceptionBean(522, ex.getMessage()), HttpStatus.BAD_REQUEST);
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Map<String, String> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage()));
        return errors;
    }




    @Data
    private static class ExceptionBean {
        Integer code;
        String message;


        public ExceptionBean(Integer code, String message) {
            this.code = code;
            this.message = message;
        }

    }
}
