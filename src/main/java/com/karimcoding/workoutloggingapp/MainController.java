package com.karimcoding.workoutloggingapp;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @GetMapping("/landingpage")
    public String landingPage() {
        if (loggedIn){return "/home";}

        return "landingPage";
    }

    @GetMapping("/home")
    public String home() {
        return "home";
    }

    @GetMapping("/login")
    public String logIn() {
        return "logIn";
    }

    @GetMapping("/signup")
    public String signUp() {
        return "signUp";
    }

    @GetMapping("/error")
    public String error() {
        return "error";
    }

}
