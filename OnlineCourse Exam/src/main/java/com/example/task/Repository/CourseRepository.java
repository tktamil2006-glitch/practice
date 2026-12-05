
package com.example.task.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.task.Model.CourseEntity;

public interface CourseRepository extends JpaRepository<CourseEntity, Long> {

}
