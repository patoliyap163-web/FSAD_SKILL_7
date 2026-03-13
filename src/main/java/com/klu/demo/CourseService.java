package com.klu.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.demo.Course;
import com.klu.demo.CourseRepo;
@Service
public class CourseService {
 @Autowired
 CourseRepo cr;
 //create
   public Course addCourse(Course course) {
         return cr.save(course);
     }
   
     // READ ALL
     public List<Course> getAllCourses() {
         return cr.findAll();
     }
     
  // READ BY ID
     public Course getCourseById(Long id) {
         return cr.findById(id).orElse(null);
     }
 //update
     public Course updateCourse(Long id, Course course) {
    	 Course existing = cr.findById(id).orElse(null);

         if (existing != null) {


             if (course.getTitle() != null) {
                 existing.setTitle(course.getTitle());
             }

             if (course.getDuration() != null) {
                 existing.setDuration(course.getDuration());
             }

             if (course.getFee() != 0) {
                 existing.setFee(course.getFee());
             }
                
             return cr.save(existing);
         }

         return null;
     }
   
  // DELETE
     public void deleteCourse(Long id) {
         cr.deleteById(id);
     }
}