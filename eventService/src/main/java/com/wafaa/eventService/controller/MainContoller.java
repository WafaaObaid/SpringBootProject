
package com.wafaa.eventService.controller;

import com.wafaa.eventService.logic.EventLogic;
import com.wafaa.eventService.models.student;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api")
public class MainContoller {
    
    @Autowired
    private EventLogic eventLogic;
    
    @GetMapping("/")
    public String index(){
        return eventLogic.index();
    }
  
    @GetMapping("/showStudents")
    public String showAll(){
        return eventLogic.showAll();
    }
        
    
   @GetMapping("/insertStudent")
    public String insert(
            @RequestParam Integer club_id,
            @RequestParam String title,
            @RequestParam String category,
            @RequestParam String status,
            @RequestParam boolean is_paid){
        return eventLogic.insert(club_id, title, category, status, is_paid);
        
    }
    
    
    @GetMapping("/readStudent")
    public Optional<student> readStudent(@RequestParam Integer id){
        return eventLogic.readStudent(id);
    }
    
     @GetMapping("/update")
    public String update(
            @RequestParam Integer id,
            @RequestParam Integer club_id,
            @RequestParam String title,
            @RequestParam String category,
            @RequestParam String status,
            @RequestParam boolean is_paid) {
        return eventLogic.update(id, club_id, title, category, status, is_paid);
    }
    
    
    @GetMapping("/deleteStudent")
    public String delete(@RequestParam Integer id) {
        return eventLogic.delete(id);
    
    
    
    }
}
    
    
    
    
    
    
    
    

