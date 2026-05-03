package com.example.Todolist.ToDoList.repo;

import com.example.Todolist.ToDoList.Entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Taskrepository extends JpaRepository<Task,Long> {

}
