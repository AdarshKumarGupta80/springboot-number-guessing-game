package com.Mini_Projects.NumberGuessingGame.service;


import com.Mini_Projects.NumberGuessingGame.Model.Player;
import com.Mini_Projects.NumberGuessingGame.Repo.repository;
import com.Mini_Projects.NumberGuessingGame.dto.LeaderboardDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class GameService {

    private int scr=5;int m=0;
    int rannum,i;
    public String message;
    String username;
    @Autowired
    private repository repo;
    private Player plyr;

    public String Rules(){
        message = " !! WELCOME TO THE NUMBER GUESSING GAME !!"+"\n" + "  You Will Get 5 Attempts To Guess The Numbers " +"\n"+" You Can Only Enter The Numbers Between 1 to 100";
        return message;
    }

    public String play(Player plyr) {
        Random random = new Random();
        this.plyr =plyr;
        i=0;
        scr=5;
        rannum = random.nextInt(100) + 1;
        System.out.println(rannum);
        message ="Number Is Generated, Now Try Your Guess";
        return message;
    }
    public String guess(int num){
        m=0;
        i++;
        if(i<=5) {
            if (num >= 1 && num <= 100) {
                if (num > rannum) {
                    message = ("!! NUMBER GUESSED WAS HIGH !! ");
                    scr--;
                } else if (num < rannum) {
                    message = ("!! NUMBER GUESSED WAS LOW !! ");
                    scr--;
                } else {
                    m++;
                    result();
                }
            } else {
                message = ("Invalid input.");
            }
        }
        else{
            message="OUT OF ATTEMPTS"+"\n"+" -------> The Actual Number is =" + rannum + " <-------";
            result();
        }
        return message;
        }
    public String result(){
            if ( m == 0) {
                message =  (" YOUR CURRENT SCORE IS 0 OUT OF 50");
                plyr.setScore(0);
                repo.save(plyr);
            } else {
                message =("!! GUESSED NUMBER MATCHED !!"+"\n"+" Your Current Score is " + scr * 10 + " Out Of 50");
                plyr.setScore(scr * 10);
                repo.save(plyr);
            }
        return message;

}

    public List<LeaderboardDTO> getLeaderboard() {

            List<Player> players = repo.findAllByOrderByScoreDesc();

            List<LeaderboardDTO> leaderboard = new ArrayList<>();
            int rank = 1;

            for (Player p : players) {

                LeaderboardDTO dto = new LeaderboardDTO();

                dto.setRank(rank);
                dto.setUserName(p.getUserName());
                dto.setScore(p.getScore());

                leaderboard.add(dto);

                rank++;
            }

            return leaderboard;
        }
    }

