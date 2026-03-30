package com.example.myapplication.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.model.Match;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class MatchAdapter extends RecyclerView.Adapter<MatchAdapter.MatchViewHolder> {

    private List<Match> matches;
    private Consumer<Match> onItemClick;

    public MatchAdapter(List<Match> matches, Consumer<Match> onItemClick) {
        this.matches = new ArrayList<>(matches);
        this.onItemClick = onItemClick;
    }

    @NonNull
    @Override
    public MatchViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_match, parent, false);
        return new MatchViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MatchViewHolder holder, int position) {
        Match match = matches.get(position);
        holder.tvHomeTeam.setText(match.getHomeTeam());
        holder.tvAwayTeam.setText(match.getAwayTeam());
        holder.tvScore.setText(match.getScore());
        holder.tvMatchLeague.setText(match.getLeague());
        holder.tvMatchVenue.setText(match.getVenue());
        holder.tvMatchDate.setText(match.getDate());

        holder.itemView.setOnClickListener(v -> onItemClick.accept(match));
    }

    @Override
    public int getItemCount() {
        return matches.size();
    }

    public void updateData(List<Match> newMatches) {
        this.matches = new ArrayList<>(newMatches);
        notifyDataSetChanged();
    }

    static class MatchViewHolder extends RecyclerView.ViewHolder {
        TextView tvHomeTeam, tvAwayTeam, tvScore, tvMatchLeague, tvMatchVenue, tvMatchDate;

        MatchViewHolder(@NonNull View itemView) {
            super(itemView);
            tvHomeTeam = itemView.findViewById(R.id.tvHomeTeam);
            tvAwayTeam = itemView.findViewById(R.id.tvAwayTeam);
            tvScore = itemView.findViewById(R.id.tvScore);
            tvMatchLeague = itemView.findViewById(R.id.tvMatchLeague);
            tvMatchVenue = itemView.findViewById(R.id.tvMatchVenue);
            tvMatchDate = itemView.findViewById(R.id.tvMatchDate);
        }
    }
}
