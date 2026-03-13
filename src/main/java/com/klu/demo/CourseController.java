package com.klu.demo;

	import java.util.List;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.web.bind.annotation.CrossOrigin;
	import org.springframework.web.bind.annotation.DeleteMapping;
	import org.springframework.web.bind.annotation.GetMapping;
	import org.springframework.web.bind.annotation.PathVariable;
	import org.springframework.web.bind.annotation.PostMapping;
	import org.springframework.web.bind.annotation.PutMapping;
	import org.springframework.web.bind.annotation.RequestBody;
	import org.springframework.web.bind.annotation.RequestMapping;
	import org.springframework.web.bind.annotation.RestController;

	import com.klu.demo.Course;
	import com.klu.demo.CourseService;

	@RestController
	@CrossOrigin
	@RequestMapping("/api/courses")

public class CourseController {
	  @Autowired
	  CourseService cs;
	  
	    // CREATE Course
	    @PostMapping
	    public Course addCourse(@RequestBody Course course) {
	        return cs.addCourse(course);
	    }

	    // READ All Courses
	    @GetMapping
	    public List<Course> getAllCourses() {
	        return cs.getAllCourses();
	    }

	    // READ Course By ID
	    @GetMapping("/{id}")
	    public Course getCourseById(@PathVariable Long id) {
	        return cs.getCourseById(id);
	    }

	    // UPDATE Product
	    @PutMapping("/{id}")
	    public Course updateCourse(@PathVariable Long id,
	                                 @RequestBody Course course) {
	        return cs.updateCourse(id, course);
	    }

	    // DELETE Product
	    @DeleteMapping("/{id}")
	    public String deleteCourse(@PathVariable Long id) {
	        cs.deleteCourse(id);
	        return "Course deleted successfully";
	    }
	    
	}


