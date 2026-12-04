package com.karimcoding.workoutloggingapp.dao;

import com.karimcoding.workoutloggingapp.entity.Activity;
import com.karimcoding.workoutloggingapp.entity.TrainingSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkoutDao extends JpaRepository<Activity, Integer> {



}