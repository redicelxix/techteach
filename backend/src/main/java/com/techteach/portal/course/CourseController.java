package com.techteach.portal.course;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {
    private final CourseRepository courses;

    public CourseController(CourseRepository courses) {
        this.courses = courses;
    }

    @GetMapping
    public List<CourseSummary> listCourses() {
        return courses.findAllByActiveTrueOrderByTitleAsc().stream()
                .map(CourseSummary::from)
                .toList();
    }

    public record CourseSummary(String id, String title, String teacherName, String category, String level,
                                long pricePaise, int lessons, int hours, String rating, String description) {
        static CourseSummary from(Course course) {
            return new CourseSummary(course.getId(), course.getTitle(), course.getTeacherName(), course.getCategory(),
                    course.getLevel(), course.getPricePaise(), course.getLessons(), course.getHours(),
                    course.getRating(), course.getDescription());
        }
    }
}
