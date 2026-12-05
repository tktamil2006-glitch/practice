
package com.example.task.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.task.DAO.CourseDAO;
import com.example.task.Model.CourseEntity;

@Service
public class CourseService {

    private final CourseDAO dao;

    public CourseService(CourseDAO dao) {
        this.dao = dao;
    }

    public CourseEntity addCourse(CourseEntity course) {
        return dao.saveCourse(course);
    }

    public List<CourseEntity> getAllCourses() {
        return dao.getAllCourses();
    }

    public CourseEntity getCourseById(Long id) {
        return dao.getCourseById(id);
    }

    public CourseEntity updateCourse(Long id, CourseEntity course) {
        return dao.updateCourse(id, course);
    }

    public void deleteCourseById(Long id) {
        dao.deleteCourseById(id);
    }
}
