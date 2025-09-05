package com.serena.bookstore.exception;

import com.serena.bookstore.core.BaseResult;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    //handle miss request params
    @ExceptionHandler(MissingServletRequestParameterException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public BaseResult handlerAllException(MissingServletRequestParameterException e) {
        BaseResult result = new BaseResult();
        result.setCode(HttpStatus.BAD_REQUEST.value());
        result.setMsg(e.getMessage());
        return result;
    }

    @ExceptionHandler(NoHandlerFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public BaseResult handlerNoFoundException(NoHandlerFoundException e) {
        BaseResult result = new BaseResult();
        result.setCode(HttpStatus.NOT_FOUND.value());
        result.setMsg("Resource Not Found, please verify your access url");
        return result;
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public BaseResult handlerInternalServerException(Exception e) {
        BaseResult result = new BaseResult();
        result.setCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
        result.setMsg("Server is temporarily unavailable. Please contact the administrator.");
        return result;
    }

}
