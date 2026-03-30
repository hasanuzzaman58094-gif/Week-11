package com.example.myapplication.iterator;

import com.example.myapplication.model.Team;

import java.util.List;
import java.util.NoSuchElementException;

public class TeamIterator implements CustomIterator<Team> {
    private final List<Team> teams;
    private int currentIndex;

    public TeamIterator(List<Team> teams) {
        this.teams = teams;
        this.currentIndex = 0;
    }

    @Override
    public boolean hasNext() {
        return currentIndex < teams.size();
    }

    @Override
    public Team next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more teams to iterate");
        }
        return teams.get(currentIndex++);
    }

    public void reset() {
        currentIndex = 0;
    }
}
