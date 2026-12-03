package com.example.studentportal.fragment;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.example.studentportal.AcademicsActivity;
import com.example.studentportal.LoginActivity;
import com.example.studentportal.ProfileActivity;
import com.example.studentportal.R;

import java.util.Locale;

public class HomeFragment extends Fragment {

    private static final String PREF_NAME = "StudentPortalPrefs";

    private TextView tvWelcome;
    private Button btnLogout;
    private LinearLayout cardCourses, cardAttendance, cardAssignments, cardResults, cardTimetable, cardProfile;
    private String userEmail;

    public interface OnTabSwitchListener {
        void onSwitchToTab(int tabIndex);
    }

    private OnTabSwitchListener tabSwitchListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnTabSwitchListener) {
            tabSwitchListener = (OnTabSwitchListener) context;
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        initViews(view);
        setupWelcomeMessage();
        setupListeners();
        return view;
    }

    private void initViews(View view) {
        tvWelcome = view.findViewById(R.id.tvWelcome);
        btnLogout = view.findViewById(R.id.btnLogout);
        cardCourses = view.findViewById(R.id.cardCourses);
        cardAttendance = view.findViewById(R.id.cardAttendance);
        cardAssignments = view.findViewById(R.id.cardAssignments);
        cardResults = view.findViewById(R.id.cardResults);
        cardTimetable = view.findViewById(R.id.cardTimetable);
        cardProfile = view.findViewById(R.id.cardProfile);

        if (getActivity() != null && getActivity().getIntent() != null) {
            userEmail = getActivity().getIntent().getStringExtra("USER_EMAIL");
        }
    }

    private void setupWelcomeMessage() {
        String userName = getUserDisplayName();
        tvWelcome.setText(getString(R.string.dashboard_welcome, userName));
    }

    private String getUserDisplayName() {
        if (userEmail == null || userEmail.isEmpty()) {
            return "Student";
        }
        if (getContext() != null) {
            SharedPreferences prefs = getContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
            String normalizedEmail = userEmail.toLowerCase(Locale.ROOT);
            String savedName = prefs.getString("name_" + normalizedEmail, null);
            if (savedName != null && !savedName.isEmpty()) {
                return savedName;
            }
        }
        if (userEmail.contains("@")) {
            String prefix = userEmail.substring(0, userEmail.indexOf("@"));
            if (!prefix.isEmpty()) {
                return Character.toUpperCase(prefix.charAt(0)) + prefix.substring(1);
            }
        }
        return "Student";
    }

    private void setupListeners() {
        btnLogout.setOnClickListener(v -> performLogout());

        cardCourses.setOnClickListener(v -> {
            if (tabSwitchListener != null) {
                tabSwitchListener.onSwitchToTab(1); // Switch to Courses Tab
            } else {
                openAcademicsActivity(0);
            }
        });

        cardAttendance.setOnClickListener(v -> showModuleDialog("Attendance", "Attendance Summary:\n• Overall Attendance: 92%\n• Status: Good Standing\n• Total Classes Attended: 46 / 50"));

        cardAssignments.setOnClickListener(v -> openAcademicsActivity(1));

        cardResults.setOnClickListener(v -> showModuleDialog("Results", "Academic Results (GPA):\n• Current Semester GPA: 3.82\n• Cumulative GPA: 3.75\n• Status: Dean's Honor List"));

        cardTimetable.setOnClickListener(v -> openAcademicsActivity(2));

        cardProfile.setOnClickListener(v -> {
            if (tabSwitchListener != null) {
                tabSwitchListener.onSwitchToTab(2); // Switch to Profile Tab
            } else {
                Intent intent = new Intent(getContext(), ProfileActivity.class);
                intent.putExtra("USER_EMAIL", userEmail);
                startActivity(intent);
            }
        });
    }

    private void openAcademicsActivity(int tabIndex) {
        if (getContext() != null) {
            Intent intent = new Intent(getContext(), AcademicsActivity.class);
            intent.putExtra("INITIAL_TAB", tabIndex);
            intent.putExtra("USER_EMAIL", userEmail);
            startActivity(intent);
        }
    }

    private void showModuleDialog(String moduleName, String details) {
        if (getContext() != null) {
            new AlertDialog.Builder(getContext())
                    .setTitle(moduleName + " Module")
                    .setMessage(details)
                    .setPositiveButton(R.string.dialog_btn_ok, (dialog, which) -> dialog.dismiss())
                    .show();
        }
    }

    private void performLogout() {
        if (getActivity() != null) {
            Intent intent = new Intent(getActivity(), LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            getActivity().finish();
        }
    }
}
