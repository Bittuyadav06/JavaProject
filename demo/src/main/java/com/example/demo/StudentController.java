package com.example.demo.controller;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    @Autowired
    private StudentRepository repo;

    // -------- Home / Login --------
    @GetMapping("/")
    public String home() {
        return "redirect:/form";
    }

    @GetMapping("/form")
    public String showLogin() {
        return "form";
    }

    @PostMapping("/form")
    public String loginSubmit(@RequestParam String name,
                              @RequestParam String password) {



        return "redirect:/studentform";
    }

    // -------- Student Form --------
    @GetMapping("/studentform")
    public String showStudentForm(Model model) {
        model.addAttribute("student", new Student());
        return "studentform";
    }

    @PostMapping("/save")
    public String saveStudent(@ModelAttribute Student student, Model model) {
        try {
            repo.save(student);
            return "success";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage", "Email or Admission Number already exists!");
            model.addAttribute("student", student);
            return "studentform";
        }
    }
    // -------- AJAX Endpoints for real-time uniqueness --------
    @ResponseBody
    @GetMapping("/check/email")
    public boolean checkEmail(@RequestParam String email) {
        return repo.existsByEmail(email); // returns true if exists
    }

    @ResponseBody
    @GetMapping("/check/admission")
    public boolean checkAdmission(@RequestParam String admissionNumber) {
        return repo.existsByAdmissionNumber(admissionNumber); // returns true if exists
    }
    @GetMapping("/students")
    public String viewAllStudents(Model model) {
        model.addAttribute("students", repo.findAll());
        return "students";  // this page shows the table
    }


}