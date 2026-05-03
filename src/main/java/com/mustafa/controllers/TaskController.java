package com.mustafa.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.mustafa.entities.Task;
import com.mustafa.entities.User;
import com.mustafa.services.TaskService;
import com.mustafa.services.UserService;

@Controller
@RequestMapping(value = "/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @Autowired
    private UserService userService; 

    @RequestMapping(value = "/list", method = RequestMethod.GET)
    public ModelAndView getAllTasks() {
        ModelAndView view = new ModelAndView("tasksPage"); 
        List<Task> data = taskService.list();
        view.addObject("tasks", data);
        return view;
    }

    @RequestMapping(value = "/getPageTaskAdd", method = RequestMethod.GET)
    public ModelAndView getPageTaskAdd() {
        ModelAndView view = new ModelAndView("addTask");
        
        view.addObject("task", new Task());
        List<User> users = userService.list();
        view.addObject("users", users); 
        
        return view;
    }

    @RequestMapping(value = "/save", method = RequestMethod.POST)
    public String addTask(@ModelAttribute("task") Task task) {
        taskService.saveTask(task);
        return "redirect:/tasks/list";
    }

    @RequestMapping(value = "/delete/{id}")
    public String delete(@PathVariable("id") int id) {
        Task t = taskService.getTask(id);
        if(t != null) {
            taskService.deleteTask(t);
        }
        return "redirect:/tasks/list";
    }

     @RequestMapping("/edit/{id}")
    public ModelAndView editTask(@PathVariable("id") int id) {
        ModelAndView view = new ModelAndView("editTask"); 
        Task task = taskService.getTask(id);
        view.addObject("task", task); 
        
        List<User> users = userService.list(); 
        view.addObject("users", users);
        
        return view;
    }

    @RequestMapping(value = "/update", method = RequestMethod.POST)
    public String updateTask(@ModelAttribute("task") Task task) {
        taskService.saveTask(task);
        return "redirect:/tasks/list";
    }
}