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
import com.example.myapplication.adapter.MatchAdapter;
import com.example.myapplication.data.DataProvider;
import com.example.myapplication.model.Match;
import com.example.myapplication.repository.MatchRepository;

import java.util.Comparator;
import java.util.List;

public class MatchesFragment extends Fragment {

    private MatchRepository matchRepository;
    private MatchAdapter matchAdapter;
    private String currentSearchQuery = "";
    private int currentSortOption = 0;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_matches, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        matchRepository = new MatchRepository(DataProvider.createSampleMatches());

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Lambda expression for click handler
        matchAdapter = new MatchAdapter(matchRepository.getAll(), match ->
                Toast.makeText(getContext(),
                        match.getHomeTeam() + " " + match.getScore() + " " + match.getAwayTeam(),
                        Toast.LENGTH_SHORT).show()
        );
        recyclerView.setAdapter(matchAdapter);

        setupSearch(view);
        setupSort(view);
    }

    private void setupSearch(View view) {
        EditText etSearch = view.findViewById(R.id.etSearch);

        // Lambda expression with TextWatcher for real-time filtering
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
        String[] sortOptions = {"Sort by Date (Newest)", "Sort by Date (Oldest)",
                "Sort by Home Team", "Sort by League"};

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
        // Lambda expression for filtering using Repository's generic filter method
        List<Match> filtered = matchRepository.filter(match ->
                match.getHomeTeam().toLowerCase().contains(currentSearchQuery) ||
                match.getAwayTeam().toLowerCase().contains(currentSearchQuery) ||
                match.getLeague().toLowerCase().contains(currentSearchQuery) ||
                match.getVenue().toLowerCase().contains(currentSearchQuery)
        );

        // Lambda expressions with Comparator for sorting
        Comparator<Match> comparator;
        switch (currentSortOption) {
            case 1:
                comparator = (m1, m2) -> m1.getDate().compareTo(m2.getDate());
                break;
            case 2:
                comparator = (m1, m2) -> m1.getHomeTeam().compareToIgnoreCase(m2.getHomeTeam());
                break;
            case 3:
                comparator = (m1, m2) -> m1.getLeague().compareToIgnoreCase(m2.getLeague());
                break;
            default:
                comparator = (m1, m2) -> m2.getDate().compareTo(m1.getDate());
                break;
        }

        filtered.sort(comparator);
        matchAdapter.updateData(filtered);
    }
}
