package com.spring.studentregistration.controller;

import com.spring.studentregistration.entity.Student;
import com.spring.studentregistration.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Show all students
    @GetMapping
    public String listStudents(Model model) {
        model.addAttribute("students", studentService.findAll());
        return "students"; // students.html
    }

    // Show add new form
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("student", new Student());
        return "student-form"; // student-form.html
    }

    // Save new or edited student
    @PostMapping("/save")
    public String saveStudent(@Valid @ModelAttribute("student") Student student,
                              BindingResult result,
                              Model model,RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "student-form"; // show form again with errors
        }
        studentService.save(student);
        redirectAttributes.addFlashAttribute("successMessage", "✅ Student saved successfully!");
        return "redirect:/students";
    }

    // Edit form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        studentService.findById(id).ifPresent(s -> model.addAttribute("student", s));
        return "student-form";
    }

    // Delete student
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteById(id);
        return "redirect:/students";
    }
    
}
