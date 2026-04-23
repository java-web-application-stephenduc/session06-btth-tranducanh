package com.re.btth.repo;

import com.re.btth.model.Course;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class CourseRepository {
    private static final List<Course> COURSES = new ArrayList<>();

    static {
        COURSES.add(new Course(
                1,
                "IELTS-6.5",
                "IELTS Foundation 6.5",
                "Intermediate",
                5000000,
                "Ms. Linh",
                "12 weeks",
                "Lo trinh 3 giai doan: Foundation, Skills Boost, Mock Test.",
                false,
                15,
                LocalDate.of(2026, 5, 12),
                false));
        COURSES.add(new Course(
                2,
                "IELTS-7.0",
                "IELTS Intensive 7.0",
                "Advanced",
                7200000,
                "Mr. Minh",
                "14 weeks",
                "Luyen de chuyen sau va chua bai viet theo tieu chi band 7+.",
                true,
                25,
                LocalDate.of(2026, 6, 1),
                false));
        COURSES.add(new Course(
                3,
                "ENG-A1",
                "English Starter A1",
                "Beginner",
                3000000,
                "Ms. Trang",
                "10 weeks",
                "Xay dung nen tang tu vung, phat am va hoi thoai co ban.",
                false,
                0,
                LocalDate.of(2026, 5, 20),
                false));
        COURSES.add(new Course(
                4,
                "ENG-B1",
                "English Communication B1",
                "Intermediate",
                4200000,
                "Mr. Huy",
                "10 weeks",
                "Tap trung speaking theo tinh huong cong viec va doi song.",
                false,
                9,
                LocalDate.of(2026, 5, 25),
                false));
        COURSES.add(new Course(
                5,
                "ENG-C1",
                "Academic English C1",
                "Advanced",
                6500000,
                "Ms. Ngan",
                "16 weeks",
                "Nang cao ky nang doc hoc thuat, viet essay va thuyet trinh.",
                false,
                0,
                LocalDate.of(2026, 6, 10),
                false));
    }

    public List<Course> findAllActive() {
        return COURSES.stream().filter(course -> !course.isArchived()).toList();
    }

    public Optional<Course> findById(int id) {
        return COURSES.stream().filter(course -> course.getId() == id).findFirst();
    }

    public Optional<Course> findByCode(String code) {
        return COURSES.stream()
                .filter(course -> !course.isArchived())
                .filter(course -> course.getCode().equalsIgnoreCase(code))
                .findFirst();
    }

    public void save(Course updatedCourse) {
        for (int i = 0; i < COURSES.size(); i++) {
            if (COURSES.get(i).getId() == updatedCourse.getId()) {
                COURSES.set(i, updatedCourse);
                return;
            }
        }
    }
}
