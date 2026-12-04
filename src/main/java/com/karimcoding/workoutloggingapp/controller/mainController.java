package com.karimcoding.workoutloggingapp.controller;

import com.karimcoding.workoutloggingapp.dao.WorkoutDao;
import com.karimcoding.workoutloggingapp.entity.Activity;
import com.karimcoding.workoutloggingapp.entity.TrainingSession;
import lombok.RequiredArgsConstructor;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.context.request.SessionScope;

import java.util.List;

@RequiredArgsConstructor
public class mainController {

    WorkoutDao workoutDao;

    @PostMapping("/home")
    public String home(Model model){

        List<Activity> sessions= workoutDao.findAll();


        // I added the Activity class so everything can be held in one database.
        // But now I don't know how to fetch data from a database like the one I have...
        // Should my database only hold sessions and be aware of them
        // Or should it be aware of even the contents of sessions?
        //

        model.addAttribute("sessions", sessions);
        return "index";
    }

    @PostMapping("/addSession")
    public String session(Model model){
        return "";
    }

    @PostMapping("/addExercise")
    public String exercise(Model model){
        //TODO
        return null;
    }
}