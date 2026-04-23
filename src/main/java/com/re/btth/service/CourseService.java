package com.re.btth.service;

import com.re.btth.model.Course;
import com.re.btth.repo.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {
    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> filterCourses(String level, long maxTuition) {
        return courseRepository.findAllActive().stream()
                .filter(course -> "ALL".equalsIgnoreCase(level) || course.getLevel().equalsIgnoreCase(level))
                .filter(course -> course.getTuitionFee() <= maxTuition)
                .toList();
    }

    public Optional<Course> getByCode(String code) {
        return courseRepository.findByCode(code);
    }

    public Optional<Course> getById(int id) {
        return courseRepository.findById(id);
    }

    public void updateCourse(Course formCourse) {
        Optional<Course> optionalCourse = courseRepository.findById(formCourse.getId());
        if (optionalCourse.isEmpty()) {
            return;
        }

        Course storedCourse = optionalCourse.get();
        storedCourse.setTuitionFee(formCourse.getTuitionFee());
        storedCourse.setStartDate(formCourse.getStartDate());
        courseRepository.save(storedCourse);
    }

    public boolean archiveCourse(int id) {
        Optional<Course> optionalCourse = courseRepository.findById(id);
        if (optionalCourse.isEmpty()) {
            return false;
        }

        Course course = optionalCourse.get();
        if (course.getStudentCount() > 0) {
            return false;
        }

        course.setArchived(true);
        courseRepository.save(course);
        return true;
    }
}
