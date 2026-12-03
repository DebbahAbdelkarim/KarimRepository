package com.karimcoding.workoutloggingapp.controller;

import com.karimcoding.workoutloggingapp.dao.WorkoutDao;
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

        List<TrainingSession> sessions= workoutDao.findAll();

        model.addAttribute("sessions", sessions);
        return "index";
    }
}
