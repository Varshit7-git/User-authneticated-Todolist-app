package com.example.Todolist.ToDoList.service;

import com.example.Todolist.ToDoList.repo.Taskrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class taskService {

    @Autowired
    private Taskrepository taskrepository;


}
