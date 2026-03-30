package com.example.myapplication.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.myapplication.fragment.MatchesFragment;
import com.example.myapplication.fragment.PlayersFragment;
import com.example.myapplication.fragment.TeamsFragment;

public class ViewPagerAdapter extends FragmentStateAdapter {

    private static final int NUM_TABS = 3;

    public ViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 1:
                return new PlayersFragment();
            case 2:
                return new MatchesFragment();
            default:
                return new TeamsFragment();
        }
    }

    @Override
    public int getItemCount() {
        return NUM_TABS;
    }
}
