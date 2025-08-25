package com.spring.studentregistration.controller;

//package com.spring.studentregistration.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GallaryController {

    @GetMapping("/admissions/new")
    public String showGallery() {
        // Returns the Thymeleaf HTML file name without .html
        return "gallary";
    }
}
