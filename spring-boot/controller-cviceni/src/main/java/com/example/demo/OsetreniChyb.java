package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class OsetreniChyb {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail chybaValidace(MethodArgumentNotValidException e) {
        Map<String,String> chyby = new HashMap<>();
        for(FieldError chyba : e.getBindingResult().getFieldErrors()) {
            chyby.put(chyba.getField(), chyba.getDefaultMessage());
        }
        ProblemDetail pd = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Vstup obsahuje chyby");
        pd.setProperty("chyby", chyby);
        return pd;
    }

    @ExceptionHandler(DuplicitniKnihaException.class)
    public ProblemDetail duplicitniKniha(DuplicitniKnihaException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }
}
