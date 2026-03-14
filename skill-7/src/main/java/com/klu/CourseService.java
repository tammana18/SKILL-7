package com.klu;

import java.util.*;

public class CourseService {

    List<Course> courses = new ArrayList<>();

    
    public String addCourse(Course course) {
        courses.add(course);
        return "Course Added Successfully";
    }

    
    public List<Course> getAllCourses() {
        return courses;
    }

    
    public String updateCourse(int id, Course newCourse) {

        for (Course c : courses) {

            if (c.getCourseId() == id) {

                c.setTitle(newCourse.getTitle());
                c.setDuration(newCourse.getDuration());
                c.setFee(newCourse.getFee());

                return "Course Updated Successfully";
            }
        }

        return "Course Not Found";
    }

    
    public String deleteCourse(int id) {

        Iterator<Course> it = courses.iterator();

        while (it.hasNext()) {

            Course c = it.next();

            if (c.getCourseId() == id) {
                it.remove();
                return "Course Deleted Successfully";
            }
        }

        return "Course Not Found";
    }
}