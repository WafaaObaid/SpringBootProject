
package com.wafaa.eventService.logic;

import com.wafaa.eventService.models.student;
import com.wafaa.eventService.repositories.studentRepositories;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EventLogic {
    
    @Autowired
    private studentRepositories studentrepositories;
    
    public String index(){
        return String.format("%s", "Welcome to University Application"); //welcome stmt
    }
    
    // read all students 
    public String showAll(){
        List<student> s= studentrepositories.findAll();
        String str="";
        for(student ss: s){
            str+=ss+"<br>";
        }
         return String.format("%s", str);

    }
    
    
    // create new student
    public String insert(Integer club_id,  String title,  String category,
                           String status, boolean is_paid){
        student s = new student(club_id, title, category, status, is_paid);
        studentrepositories.save(s); // save it to database
        return "Student has inserted "+s.toString();
        
    }
    
    
// read student by his/her id
    public Optional<student> readStudent( Integer id){
        return studentrepositories.findById(id);
    }
    
    //update student data
    public String update(Integer id, Integer club_id, String title, String category,
                           String status, boolean is_paid){
        
        student s = studentrepositories.findById(id).orElseThrow(() -> new IllegalStateException("Cannot find student"));
        
        s.setId(id);
        s.setClub_id(club_id);
        s.setTitle(title);
        s.setStatus(status);
        s.setCategory(category);
        s.setIs_paid(is_paid);
        studentrepositories.save(s);
        return "Student updated "+s.toString();
        
    }
    //delete student by his/her id
    public String delete( Integer id){
        studentrepositories.deleteById(id);
        return "Student "+id+" deleted";
        
    }
    
    
}


