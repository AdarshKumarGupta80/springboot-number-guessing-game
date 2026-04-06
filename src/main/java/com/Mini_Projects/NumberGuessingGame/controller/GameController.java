package com.Mini_Projects.NumberGuessingGame.controller;


import com.Mini_Projects.NumberGuessingGame.Model.Player;
import com.Mini_Projects.NumberGuessingGame.dto.LeaderboardDTO;
import com.Mini_Projects.NumberGuessingGame.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/game")
public class GameController {
    @Autowired
    private GameService service ;

 @GetMapping("/rules")
    public String rules(){
        return service.Rules();
    }

    @PostMapping("/start")
    public String play(@RequestBody Player plyr) {
        return service.play(plyr);
    }

    @PostMapping("/guess")
    public String guess(@RequestBody Integer num){
        if(num == null){
            return "Please enter a number";
        }

        return service.guess(num);
    }

    @GetMapping("/leaderboard")
    public List<LeaderboardDTO> leaderboard() {
        return service.getLeaderboard();
    }
}
