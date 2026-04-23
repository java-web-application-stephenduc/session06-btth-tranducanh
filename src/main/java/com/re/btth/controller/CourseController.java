package com.re.btth.controller;

import com.re.btth.model.Course;
import com.re.btth.service.CourseService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/course")
public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/list")
    public String listCourses(
            @RequestParam(value = "level", defaultValue = "ALL") String level,
            @RequestParam(value = "maxFee", defaultValue = "100000000") long maxFee,
            Model model) {
        List<Course> courses = courseService.filterCourses(level, maxFee);
        model.addAttribute("courses", courses);
        model.addAttribute("selectedLevel", level);
        model.addAttribute("maxFee", maxFee);
        return "course-list";
    }

    @GetMapping("/detail/{code}")
    public String courseDetail(@PathVariable("code") String code, Model model) {
        Optional<Course> optionalCourse = courseService.getByCode(code);
        if (optionalCourse.isEmpty()) {
            return "redirect:/course/list";
        }

        model.addAttribute("course", optionalCourse.get());
        return "course-detail";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable("id") int id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Course> optionalCourse = courseService.getById(id);
        if (optionalCourse.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy khóa học cần cập nhật");
            return "redirect:/course/list";
        }

        model.addAttribute("course", optionalCourse.get());
        return "course-form";
    }

    @PostMapping("/edit")
    public String updateCourse(@ModelAttribute("course") Course course, RedirectAttributes redirectAttributes) {
        courseService.updateCourse(course);
        redirectAttributes.addFlashAttribute("successMessage", "Cập nhật khóa học thành công");
        return "redirect:/course/list";
    }

    @PostMapping("/delete/{id}")
    public String deleteCourse(@PathVariable("id") int id, RedirectAttributes redirectAttributes) {
        boolean deleted = courseService.archiveCourse(id);
        if (!deleted) {
            redirectAttributes.addFlashAttribute("errorMessage", "Không thể hủy khóa học đã có học viên đăng ký");
            return "redirect:/course/list";
        }

        redirectAttributes.addFlashAttribute("successMessage", "Hủy/Lưu trữ khóa học thành công");
        return "redirect:/course/list";
    }

    @GetMapping("/consult")
    public String consultPage() {
        return "course-consult";
    }
}