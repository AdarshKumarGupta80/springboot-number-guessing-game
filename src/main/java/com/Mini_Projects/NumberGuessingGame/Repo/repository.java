package com.Mini_Projects.NumberGuessingGame.Repo;
import com.Mini_Projects.NumberGuessingGame.Model.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface repository extends JpaRepository<Player, Integer> {
    List<Player> findAllByOrderByScoreDesc();
}

