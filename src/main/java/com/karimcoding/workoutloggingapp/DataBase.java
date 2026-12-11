package com.karimcoding.workoutloggingapp;

import com.karimcoding.workoutloggingapp.entities.User;
import lombok.Getter;

import java.util.List;


public class DataBase {
    @Getter
    List<User> users = List.of(
            new User("Adel","firstUser@gmail.com", "123"),
            new User("Bachir","secondUser@gmail.com" , "456"),
            new User("Chihab","thirdUser@gmail.com" , "789"));
}
