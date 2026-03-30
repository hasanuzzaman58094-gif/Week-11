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
import com.example.myapplication.adapter.PlayerAdapter;
import com.example.myapplication.data.DataProvider;
import com.example.myapplication.model.Player;
import com.example.myapplication.repository.PlayerRepository;

import java.util.Comparator;
import java.util.List;

public class PlayersFragment extends Fragment {

    private PlayerRepository playerRepository;
    private PlayerAdapter playerAdapter;
    private String currentSearchQuery = "";
    private int currentSortOption = 0;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_players, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        playerRepository = new PlayerRepository(DataProvider.createSamplePlayers());

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Lambda expression for click handler
        playerAdapter = new PlayerAdapter(playerRepository.getAll(), player ->
                Toast.makeText(getContext(),
                        player.getName() + " (#" + player.getJerseyNumber() + ") - " + player.getTeam(),
                        Toast.LENGTH_SHORT).show()
        );
        recyclerView.setAdapter(playerAdapter);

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
        String[] sortOptions = {"Sort by Name (A-Z)", "Sort by Name (Z-A)",
                "Sort by Age", "Sort by Position", "Sort by Jersey Number"};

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
        List<Player> filtered = playerRepository.filter(player ->
                player.getName().toLowerCase().contains(currentSearchQuery) ||
                player.getTeam().toLowerCase().contains(currentSearchQuery) ||
                player.getPosition().toLowerCase().contains(currentSearchQuery) ||
                player.getCountry().toLowerCase().contains(currentSearchQuery)
        );

        // Lambda expressions with Comparator for sorting
        Comparator<Player> comparator;
        switch (currentSortOption) {
            case 1:
                comparator = (p1, p2) -> p2.getName().compareToIgnoreCase(p1.getName());
                break;
            case 2:
                comparator = Comparator.comparingInt(Player::getAge);
                break;
            case 3:
                comparator = (p1, p2) -> p1.getPosition().compareToIgnoreCase(p2.getPosition());
                break;
            case 4:
                comparator = Comparator.comparingInt(Player::getJerseyNumber);
                break;
            default:
                comparator = (p1, p2) -> p1.getName().compareToIgnoreCase(p2.getName());
                break;
        }

        filtered.sort(comparator);
        playerAdapter.updateData(filtered);
    }
}
