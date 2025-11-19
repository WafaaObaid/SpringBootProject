
package com.wafaa.eventService.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "student")
public class student {
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Integer id;
     private Integer club_id;
     private String title;
     private String category;
     private String status;
     private boolean is_paid;
     
     public student(){
         
     }
     
     public student( Integer club_id, String title, String category, String status,boolean is_paid){
         this.club_id = club_id;
         this.title = title;
         this.category = category;
         this.status = status;
         this.is_paid = is_paid;
         
     }

   
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

 
    public Integer getClub_id() {
        return club_id;
    }

    
    public void setClub_id(Integer club_id) {
        this.club_id = club_id;
    }

   
    public String getTitle() {
        return title;
    }

   
    public void setTitle(String title) {
        this.title = title;
    }

   
    public String getCategory() {
        return category;
    }

    
    public void setCategory(String category) {
        this.category = category;
    }

   
    public String getStatus() {
        return status;
    }

   
    public void setStatus(String status) {
        this.status = status;
    }

   
    public boolean isIs_paid() {
        return is_paid;
    }

    public void setIs_paid(boolean is_paid) {
        this.is_paid = is_paid;
    }
     
     @Override
    public String toString(){
        return "Student {id "+id +
                ", club_id "+club_id+"\n"+
                ", title "+title+"\n"+
                ", category "+category+"\n"+
                ", status "+status+"\n"+
                ", is_paid"+is_paid+"\n";
    }
     
}
