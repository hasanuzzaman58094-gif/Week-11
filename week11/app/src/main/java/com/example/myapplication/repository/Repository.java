package com.example.myapplication.repository;

import com.example.myapplication.model.SoccerEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Repository<T extends SoccerEntity> {
    protected List<T> items;

    public Repository() {
        this.items = new ArrayList<>();
    }

    public Repository(List<T> items) {
        this.items = new ArrayList<>(items);
    }

    public List<T> getAll() {
        return new ArrayList<>(items);
    }

    public void add(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Cannot add null item to repository");
        }
        items.add(item);
    }

    public List<T> filter(Predicate<T> predicate) {
        return items.stream()
                .filter(predicate)
                .collect(Collectors.toList());
    }

    public int size() {
        return items.size();
    }
}
