package com.example.myapplication.fragment;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.adapter.TeamAdapter;
import com.example.myapplication.data.DataProvider;
import com.example.myapplication.iterator.TeamIterator;
import com.example.myapplication.model.Team;
import com.example.myapplication.repository.TeamRepository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TeamsFragment extends Fragment {

    private TeamRepository teamRepository;
    private TeamAdapter teamAdapter;
    private List<Team> currentList;
    private String currentSearchQuery = "";
    private int currentSortOption = 0;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_teams, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        teamRepository = new TeamRepository(DataProvider.createSampleTeams());

        // Demonstrate TeamIterator usage: log all teams
        TeamIterator iterator = new TeamIterator(teamRepository.getAll());
        List<Team> iteratedTeams = new ArrayList<>();
        while (iterator.hasNext()) {
            iteratedTeams.add(iterator.next());
        }
        currentList = iteratedTeams;

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Lambda expression for click handler
        teamAdapter = new TeamAdapter(currentList, team ->
                Toast.makeText(getContext(),
                        team.getName() + " - " + team.getStadium(),
                        Toast.LENGTH_SHORT).show()
        );
        recyclerView.setAdapter(teamAdapter);

        setupSearch(view);
        setupSort(view);
    }

    private void setupSearch(View view) {
        EditText etSearch = view.findViewById(R.id.etSearch);

        // Lambda expression with TextWatcher for filtering
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                currentSearchQuery = s.toString().toLowerCase();
                applyFilterAndSort();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void setupSort(View view) {
        Spinner spinnerSort = view.findViewById(R.id.spinnerSort);
        String[] sortOptions = {"Sort by Name (A-Z)", "Sort by Name (Z-A)",
                "Sort by Country", "Sort by Founded Year"};

        ArrayAdapter<String> sortAdapter = new ArrayAdapter<>(
                requireContext(), android.R.layout.simple_spinner_item, sortOptions);
        sortAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSort.setAdapter(sortAdapter);

        spinnerSort.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View v, int position, long id) {
                currentSortOption = position;
                applyFilterAndSort();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void applyFilterAndSort() {
        // Lambda expression for filtering using Repository's filter method
        List<Team> filtered = teamRepository.filter(team ->
                team.getName().toLowerCase().contains(currentSearchQuery) ||
                team.getCountry().toLowerCase().contains(currentSearchQuery) ||
                team.getLeague().toLowerCase().contains(currentSearchQuery)
        );

        // Lambda expressions with Comparator for sorting
        Comparator<Team> comparator;
        switch (currentSortOption) {
            case 1:
                comparator = (t1, t2) -> t2.getName().compareToIgnoreCase(t1.getName());
                break;
            case 2:
                comparator = (t1, t2) -> t1.getCountry().compareToIgnoreCase(t2.getCountry());
                break;
            case 3:
                comparator = Comparator.comparingInt(Team::getFoundedYear);
                break;
            default:
                comparator = (t1, t2) -> t1.getName().compareToIgnoreCase(t2.getName());
                break;
        }

        filtered.sort(comparator);
        currentList = filtered;
        teamAdapter.updateData(currentList);
    }
}
