package com.example.myapplication.repository;

import com.example.myapplication.model.Player;

import java.util.List;

public class PlayerRepository extends Repository<Player> {

    public PlayerRepository() {
        super();
    }

    public PlayerRepository(List<Player> players) {
        super(players);
    }

    public List<Player> filterByTeam(String team) {
        return filter(player -> player.getTeam().equalsIgnoreCase(team));
    }

    public List<Player> filterByPosition(String position) {
        return filter(player -> player.getPosition().equalsIgnoreCase(position));
    }
}
