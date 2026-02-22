package br.com.rian.workflow.exeception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class ResouceNotFoundExeception extends RuntimeException{


    public ResouceNotFoundExeception(String message){
        super(message);
    }

}
