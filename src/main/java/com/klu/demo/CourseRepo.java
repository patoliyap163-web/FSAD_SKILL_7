package com.klu.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klu.demo.Course;
@Repository
public interface CourseRepo extends JpaRepository<Course , Long> {

}
