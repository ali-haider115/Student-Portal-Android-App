package com.example.studentportal.fragment;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.studentportal.LoginActivity;
import com.example.studentportal.R;

import java.util.Locale;

public class ProfileFragment extends Fragment {

    private static final String PREF_NAME = "StudentPortalPrefs";

    private TextView tvProfileName, tvProfileEmail, tvProfileId, tvProfileDepartment, tvProfileSemester;
    private Button btnLogout;
    private String userEmail;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);
        initViews(view);
        loadUserData();
        setupListeners();
        return view;
    }

    private void initViews(View view) {
        tvProfileName = view.findViewById(R.id.tvProfileName);
        tvProfileEmail = view.findViewById(R.id.tvProfileEmail);
        tvProfileId = view.findViewById(R.id.tvProfileId);
        tvProfileDepartment = view.findViewById(R.id.tvProfileDepartment);
        tvProfileSemester = view.findViewById(R.id.tvProfileSemester);
        btnLogout = view.findViewById(R.id.btnLogout);

        if (getActivity() != null && getActivity().getIntent() != null) {
            userEmail = getActivity().getIntent().getStringExtra("USER_EMAIL");
        }
    }

    private void loadUserData() {
        if (userEmail == null || userEmail.isEmpty()) {
            userEmail = "student@portal.edu";
        }

        String name = "Alex Johnson";
        if (getContext() != null) {
            SharedPreferences prefs = getContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
            String normalizedEmail = userEmail.toLowerCase(Locale.ROOT);
            String savedName = prefs.getString("name_" + normalizedEmail, null);
            if (savedName != null && !savedName.isEmpty()) {
                name = savedName;
            } else if (userEmail.contains("@")) {
                String prefix = userEmail.substring(0, userEmail.indexOf("@"));
                if (!prefix.isEmpty()) {
                    name = Character.toUpperCase(prefix.charAt(0)) + prefix.substring(1).replace('.', ' ');
                }
            }
        }

        tvProfileName.setText(name);
        tvProfileEmail.setText(getString(R.string.label_email, userEmail));
        tvProfileId.setText("Student ID: ST–2023–1042");
        tvProfileDepartment.setText("Department: Computer Science");
        tvProfileSemester.setText("Semester: 5th Semester");
    }

    private void setupListeners() {
        btnLogout.setOnClickListener(v -> performLogout());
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
