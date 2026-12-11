package com.karimcoding.workoutloggingapp;

import com.karimcoding.workoutloggingapp.entities.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class MainController {

    DataBase dataBase;
    boolean loggedIn;

    @GetMapping("/")
    public String landingPage() {
        if (loggedIn){return "home";}

        return "landingPage";
    }

    @GetMapping("/home")
    public String home() {
        return "home";
    }

    @GetMapping("/login")
    public String logIn(Model model,
                        @RequestParam String name,
                        @RequestParam String email,
                        @RequestParam String password) {

        for (User user: dataBase.getUsers()) {
            if (       user.name().equals(name)
                    && user.email().equals(email)
                    && user.password().equals(password))
            {return "home";} else {return "error";}
        }

        return "logIn";
    }

    @GetMapping("/signup")
    public String signUp() {return "signUp";}

    @GetMapping("/error")
    public String error() {return "error";}

}
