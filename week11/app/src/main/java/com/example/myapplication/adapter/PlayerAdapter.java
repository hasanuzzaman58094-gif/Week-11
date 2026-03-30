package com.example.myapplication.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.model.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class PlayerAdapter extends RecyclerView.Adapter<PlayerAdapter.PlayerViewHolder> {

    private List<Player> players;
    private Consumer<Player> onItemClick;

    public PlayerAdapter(List<Player> players, Consumer<Player> onItemClick) {
        this.players = new ArrayList<>(players);
        this.onItemClick = onItemClick;
    }

    @NonNull
    @Override
    public PlayerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_player, parent, false);
        return new PlayerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlayerViewHolder holder, int position) {
        Player player = players.get(position);
        holder.tvPlayerName.setText(player.getName());
        holder.tvJerseyNumber.setText(String.valueOf(player.getJerseyNumber()));
        holder.tvPlayerPosition.setText(player.getPosition());
        holder.tvPlayerTeam.setText(player.getTeam());
        holder.tvPlayerCountry.setText(player.getCountry());
        holder.tvPlayerAge.setText("Age: " + player.getAge());

        holder.itemView.setOnClickListener(v -> onItemClick.accept(player));
    }

    @Override
    public int getItemCount() {
        return players.size();
    }

    public void updateData(List<Player> newPlayers) {
        this.players = new ArrayList<>(newPlayers);
        notifyDataSetChanged();
    }

    static class PlayerViewHolder extends RecyclerView.ViewHolder {
        TextView tvPlayerName, tvJerseyNumber, tvPlayerPosition, tvPlayerTeam,
                tvPlayerCountry, tvPlayerAge;

        PlayerViewHolder(@NonNull View itemView) {
            super(itemView);
            tvPlayerName = itemView.findViewById(R.id.tvPlayerName);
            tvJerseyNumber = itemView.findViewById(R.id.tvJerseyNumber);
            tvPlayerPosition = itemView.findViewById(R.id.tvPlayerPosition);
            tvPlayerTeam = itemView.findViewById(R.id.tvPlayerTeam);
            tvPlayerCountry = itemView.findViewById(R.id.tvPlayerCountry);
            tvPlayerAge = itemView.findViewById(R.id.tvPlayerAge);
        }
    }
}
