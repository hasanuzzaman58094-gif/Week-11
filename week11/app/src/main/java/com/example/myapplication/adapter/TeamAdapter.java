package com.example.myapplication.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.model.Team;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class TeamAdapter extends RecyclerView.Adapter<TeamAdapter.TeamViewHolder> {

    private List<Team> teams;
    private Consumer<Team> onItemClick;

    public TeamAdapter(List<Team> teams, Consumer<Team> onItemClick) {
        this.teams = new ArrayList<>(teams);
        this.onItemClick = onItemClick;
    }

    @NonNull
    @Override
    public TeamViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_team, parent, false);
        return new TeamViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TeamViewHolder holder, int position) {
        Team team = teams.get(position);
        holder.tvTeamName.setText(team.getName());
        holder.tvTeamCountry.setText(team.getCountry());
        holder.tvTeamLeague.setText(team.getLeague());
        holder.tvTeamStadium.setText(team.getStadium());
        holder.tvTeamFounded.setText("Est. " + team.getFoundedYear());

        holder.itemView.setOnClickListener(v -> onItemClick.accept(team));
    }

    @Override
    public int getItemCount() {
        return teams.size();
    }

    public void updateData(List<Team> newTeams) {
        this.teams = new ArrayList<>(newTeams);
        notifyDataSetChanged();
    }

    static class TeamViewHolder extends RecyclerView.ViewHolder {
        TextView tvTeamName, tvTeamCountry, tvTeamLeague, tvTeamStadium, tvTeamFounded;

        TeamViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTeamName = itemView.findViewById(R.id.tvTeamName);
            tvTeamCountry = itemView.findViewById(R.id.tvTeamCountry);
            tvTeamLeague = itemView.findViewById(R.id.tvTeamLeague);
            tvTeamStadium = itemView.findViewById(R.id.tvTeamStadium);
            tvTeamFounded = itemView.findViewById(R.id.tvTeamFounded);
        }
    }
}
