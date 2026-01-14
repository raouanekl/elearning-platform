package com.example.successcorner.controller;

import com.example.successcorner.model.Course;
import com.example.successcorner.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Controller
@RequestMapping("/teacher")
public class TeacherController {

    @Autowired
    private CourseService courseService;

    private static final String UPLOAD_DIR = "uploads/courses/";

    @GetMapping("/dashboard")
    public String teacherDashboard() {
        return "teacher/dashboard";
    }

    @GetMapping("/courses/add")
    public String showAddCourseForm(Model model) {
        model.addAttribute("course", new Course());
        return "teacher/add-course";
    }

    @PostMapping("/courses/save")
    public String saveCourse(@ModelAttribute("course") Course course,
                           @RequestParam("file") MultipartFile file,
                           Authentication authentication) {
        try {
            if (!file.isEmpty()) {
                // Create upload directory if not exists
                File uploadDir = new File(UPLOAD_DIR);
                if (!uploadDir.exists()) {
                    uploadDir.mkdirs();
                }

                // Save file
                String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
                Path filePath = Paths.get(UPLOAD_DIR + fileName);
                Files.write(filePath, file.getBytes());

                course.setFileName(file.getOriginalFilename());
                course.setFilePath(fileName);
            }

            course.setUploadedBy(authentication.getName());
            courseService.saveCourse(course);
            
            return "redirect:/teacher/dashboard?success";
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/teacher/courses/add?error";
        }
    }

    @GetMapping("/courses")
    public String listCourses(Model model) {
        model.addAttribute("courses", courseService.getAllCourses());
        return "teacher/courses";
    }
}