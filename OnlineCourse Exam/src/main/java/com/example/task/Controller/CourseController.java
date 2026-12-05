
package com.example.task.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.task.Model.CourseEntity;
import com.example.task.Repository.CourseRepository;
import com.example.task.Service.CourseService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/course-reviews")
public class CourseController {

    private final CourseService service;
    private final CourseRepository repository;

    public CourseController(
            CourseService service,
            CourseRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @PostMapping
    public CourseEntity addCourse(@RequestBody CourseEntity course) {
        return service.addCourse(course);
    }

    @GetMapping
    public List<CourseEntity> getCourses() {
        return service.getAllCourses();
    }

    @GetMapping("/{id}")
    public CourseEntity getCourseById(@PathVariable Long id) {
        return service.getCourseById(id);
    }

    @PutMapping("/{id}")
    public CourseEntity updateCourse(
            @PathVariable Long id,
            @RequestBody CourseEntity course) {

        CourseEntity oldData = repository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Course review not found with ID: " + id));

        oldData.setStudentName(course.getStudentName());
        oldData.setCourseName(course.getCourseName());
        oldData.setInstructorName(course.getInstructorName());
        oldData.setRating(course.getRating());
        oldData.setReviewTitle(course.getReviewTitle());
        oldData.setReviewDescription(course.getReviewDescription());
        oldData.setReviewDate(course.getReviewDate());
        oldData.setRecommendationStatus(
                course.getRecommendationStatus());

        return repository.save(oldData);
    }

    @DeleteMapping("/{id}")
    public String deleteCourse(@PathVariable Long id) {
        service.deleteCourseById(id);
        return "Course review deleted successfully";
    }
}
