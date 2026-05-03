package com.example.Todolist.ToDoList;


import com.example.Todolist.ToDoList.Entity.Task;
import com.example.Todolist.ToDoList.repo.Taskrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class TaskController {

    @Autowired
    private Taskrepository repo;

    @GetMapping("/")
    public String get(Model md){
        md.addAttribute("tasks",repo.findAll());
        return "index";

    }

    @PostMapping("/add")
    public String gettask(Model md, @RequestParam("title") String title){
        Task t=new Task();
        t.setTitle(title);
        t.setCompleted(false);
        repo.save(t);
        List<Task> li=repo.findAll();
        md.addAttribute("tasks",li);
        return "index";
    }

    @GetMapping("/complete/{id}")
    public String completed(@PathVariable Long id)throws Exception {
        Task t=repo.findById(id).orElseThrow(()->new RuntimeException("Id didnt found"));
        t.setCompleted(true);
        repo.save(t);

        return "redirect:/";

    }

    @GetMapping("/undo/{id}")
    public String undo(@PathVariable Long id){
        Task t=repo.findById(id).orElseThrow(()-> new RuntimeException("id not found"));
        t.setCompleted(false);
        System.out.println(t.getTitle()+"Is not completed");
        repo.save(t);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        Task t=repo.findById(id).orElse(null);
        repo.delete(t);
        System.out.println(id +"of task delted");
        return "redirect:/";
    }
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id,Model md){
        Task t=repo.findById(id).orElse(null);
        md.addAttribute("task",t);
        return "update";
    }

    @PostMapping("/update")
    public String getupdated(@ModelAttribute ("task") Task t){
        repo.save(t);
        return "redirect:/";


    }
}
