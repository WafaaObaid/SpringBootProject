
package com.wafaa.eventService.repositories;

import com.wafaa.eventService.models.student;
import org.springframework.data.jpa.repository.JpaRepository;


public interface studentRepositories extends JpaRepository<student, Integer> {
    
}
