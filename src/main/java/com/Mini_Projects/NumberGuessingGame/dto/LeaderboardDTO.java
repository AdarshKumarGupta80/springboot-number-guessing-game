package com.Mini_Projects.NumberGuessingGame.dto;


import lombok.Data;

@Data
public class LeaderboardDTO {

    private int rank;
    private String userName;
    private int score;

}