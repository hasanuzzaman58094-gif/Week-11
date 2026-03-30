package com.example.myapplication.repository;

import com.example.myapplication.model.Team;

import java.util.List;

public class TeamRepository extends Repository<Team> {

    public TeamRepository() {
        super();
    }

    public TeamRepository(List<Team> teams) {
        super(teams);
    }

    public List<Team> filterByLeague(String league) {
        return filter(team -> team.getLeague().equalsIgnoreCase(league));
    }

    public List<Team> filterByCountry(String country) {
        return filter(team -> team.getCountry().equalsIgnoreCase(country));
    }
}
