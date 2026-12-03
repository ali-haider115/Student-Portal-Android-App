package com.example.studentportal.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.studentportal.fragment.AssignmentsFragment;
import com.example.studentportal.fragment.CoursesFragment;
import com.example.studentportal.fragment.TimetableFragment;

public class AcademicsPagerAdapter extends FragmentStateAdapter {

    public AcademicsPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new CoursesFragment();
            case 1:
                return new AssignmentsFragment();
            case 2:
            default:
                return new TimetableFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}
