package com.klu;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    List<Course> courses = new ArrayList<>();

    @PostMapping
    public ResponseEntity<String> addCourse(@RequestBody Course course) {
        courses.add(course);
        return new ResponseEntity<>("Course Added Successfully", HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Course>> getCourses() {
        return new ResponseEntity<>(courses, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateCourse(@PathVariable int id, @RequestBody Course newCourse) {

        for (Course c : courses) {
            if (c.getCourseId() == id) {
                c.setTitle(newCourse.getTitle());
                c.setDuration(newCourse.getDuration());
                c.setFee(newCourse.getFee());
                return new ResponseEntity<>("Course Updated", HttpStatus.OK);
            }
        }

        return new ResponseEntity<>("Course Not Found", HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCourse(@PathVariable int id) {

        Iterator<Course> it = courses.iterator();

        while (it.hasNext()) {
            Course c = it.next();
            if (c.getCourseId() == id) {
                it.remove();
                return new ResponseEntity<>("Course Deleted", HttpStatus.OK);
            }
        }

        return new ResponseEntity<>("Course Not Found", HttpStatus.NOT_FOUND);
    }
}