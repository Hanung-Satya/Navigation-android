package com.hann.navigation;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

public class PagerAdapter extends FragmentPagerAdapter {

    private int jumlahTab;

    public PagerAdapter(@NonNull FragmentManager fm, int jumlahTab) {
        super(fm);
        this.jumlahTab = jumlahTab;
    }

    @NonNull
    @Override
    public Fragment getItem(int position) {
        switch (position) {
            case 0:
                return new MainFragment();

            case 1:
                return new SecondFragment();

            default:
                return new MainFragment();
        }
    }

    @Override
    public int getCount() {
        return jumlahTab;
    }
}