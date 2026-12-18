package com.example.exercise12q1.Model;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Tracker {

    private int id;
    private String title;
    private String description;
    private boolean status;

}
