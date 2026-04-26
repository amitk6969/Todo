package com.app.todoapp.Controller;

import com.app.todoapp.Services.Taskservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class TaskController {

    @Autowired
     public final Taskservice taskService;
}
