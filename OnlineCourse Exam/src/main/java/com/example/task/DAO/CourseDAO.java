
package com.example.task.DAO;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import com.example.task.Model.CourseEntity;

@Component
public class CourseDAO {

    private final JpaRepository<CourseEntity, Long> repository;

    public CourseDAO(JpaRepository<CourseEntity, Long> repository) {
        this.repository = repository;
    }

    public CourseEntity saveCourse(CourseEntity course) {
        return repository.save(course);
    }

    public List<CourseEntity> getAllCourses() {
        return repository.findAll();
    }

    public CourseEntity getCourseById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public void deleteCourseById(Long id) {
        repository.deleteById(id);
    }

    public CourseEntity updateCourse(Long id, CourseEntity course) {

        CourseEntity oldData = repository.findById(id).orElseThrow();

        oldData.setStudentName(course.getStudentName());
        oldData.setCourseName(course.getCourseName());
        oldData.setInstructorName(course.getInstructorName());
        oldData.setRating(course.getRating());
        oldData.setReviewTitle(course.getReviewTitle());
        oldData.setReviewDescription(course.getReviewDescription());
        oldData.setReviewDate(course.getReviewDate());
        oldData.setRecommendationStatus(course.getRecommendationStatus());

        return repository.save(oldData);
    }
}
