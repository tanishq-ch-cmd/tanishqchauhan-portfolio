package com.tanishqchcmd;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("activePage", "home");
        return "index";
    }

    @GetMapping("/projects/timethread")
    public String timethread(Model model) {
        model.addAttribute("activePage", "projects");
        return "project-timethread";
    }

    @GetMapping("/projects/svalinn")
    public String svalinn(Model model) {
        model.addAttribute("activePage", "projects");
        return "project-svalinn";
    }

    @GetMapping("/cybersecurity")
    public String cybersecurity() {
        return "cybersecurity";

    }
}