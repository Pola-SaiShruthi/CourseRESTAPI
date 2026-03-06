package com.klh.demo.controller;

import com.klh.demo.model.Course;
import com.klh.demo.service.CourseService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Course>> getAll() {
        return ResponseEntity.ok(service.getAllCourses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        Course course = service.getCourseById(id);

        if (course != null)
            return ResponseEntity.ok(course);

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Course not found");
    }

    @PostMapping
    public ResponseEntity<String> addCourse(@RequestBody Course course) {

        service.addCourse(course);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Course Added Successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateCourse(@PathVariable int id,
                                               @RequestBody Course course) {

        boolean updated = service.updateCourse(id, course);

        if (updated)
            return ResponseEntity.ok("Course Updated Successfully");

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Course not found");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCourse(@PathVariable int id) {

        boolean deleted = service.deleteCourse(id);

        if (deleted)
            return ResponseEntity.ok("Course Deleted Successfully");

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Course not found");
    }

    @GetMapping("/search/{title}")
    public ResponseEntity<List<Course>> search(@PathVariable String title) {

        return ResponseEntity.ok(service.searchByTitle(title));
    }
}