package com.example.Todolist.ToDoList;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class Exceptionhander {

    @ExceptionHandler(Exception.class)
    public String getException(Exception ex){
        return "500";
    }
}
