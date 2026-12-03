package com.example.studentportal;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.appbar.MaterialToolbar;

import java.util.Locale;

public class ProfileActivity extends AppCompatActivity {

    private static final String PREF_NAME = "StudentPortalPrefs";

    private MaterialToolbar toolbarProfile;
    private TextView tvProfileName, tvProfileEmail, tvProfileId, tvProfileDepartment, tvProfileSemester;
    private Button btnLogout;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(
                    systemBars.left,
                    systemBars.top,
                    systemBars.right,
                    systemBars.bottom
            );
            return insets;
        });

        initViews();
        setupToolbar();
        loadUserData();
        setupListeners();
    }

    private void initViews() {
        toolbarProfile = findViewById(R.id.toolbarProfile);
        tvProfileName = findViewById(R.id.tvProfileName);
        tvProfileEmail = findViewById(R.id.tvProfileEmail);
        tvProfileId = findViewById(R.id.tvProfileId);
        tvProfileDepartment = findViewById(R.id.tvProfileDepartment);
        tvProfileSemester = findViewById(R.id.tvProfileSemester);
        btnLogout = findViewById(R.id.btnLogout);
    }

    private void setupToolbar() {
        setSupportActionBar(toolbarProfile);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
        toolbarProfile.setNavigationOnClickListener(v -> finish());
    }

    private void loadUserData() {
        userEmail = getIntent().getStringExtra("USER_EMAIL");
        if (userEmail == null || userEmail.isEmpty()) {
            userEmail = "student@portal.edu";
        }

        SharedPreferences prefs = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        String normalizedEmail = userEmail.toLowerCase(Locale.ROOT);
        String savedName = prefs.getString("name_" + normalizedEmail, null);

        String name = "Alex Johnson";
        if (savedName != null && !savedName.isEmpty()) {
            name = savedName;
        } else if (userEmail.contains("@")) {
            String prefix = userEmail.substring(0, userEmail.indexOf("@"));
            if (!prefix.isEmpty()) {
                name = Character.toUpperCase(prefix.charAt(0)) + prefix.substring(1).replace('.', ' ');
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

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.options_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_home) {
            Intent intent = new Intent(this, DashboardActivity.class);
            intent.putExtra("USER_EMAIL", userEmail);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
            return true;
        } else if (id == R.id.action_profile) {
            Toast.makeText(this, "Already viewing Student Profile", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_settings) {
            showSettingsDialog();
            return true;
        } else if (id == R.id.action_about) {
            showAboutDialog();
            return true;
        } else if (id == R.id.action_logout) {
            performLogout();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void showSettingsDialog() {
        String[] options = {"Toggle Light/Dark Theme", "Notification Preferences"};
        new AlertDialog.Builder(this)
                .setTitle("Settings")
                .setItems(options, (dialog, which) -> {
                    if (which == 0) {
                        toggleTheme();
                    } else {
                        Toast.makeText(this, "Notifications enabled", Toast.LENGTH_SHORT).show();
                    }
                })
                .setPositiveButton(R.string.dialog_btn_ok, (dialog, which) -> dialog.dismiss())
                .show();
    }

    private void showAboutDialog() {
        new AlertDialog.Builder(this)
                .setTitle("About Student Portal")
                .setMessage("Student Portal v1.0\n\nDeveloped for academic navigation, course registration, attendance monitoring, and grade tracking.")
                .setPositiveButton(R.string.dialog_btn_ok, (dialog, which) -> dialog.dismiss())
                .show();
    }

    private void toggleTheme() {
        int currentMode = AppCompatDelegate.getDefaultNightMode();
        if (currentMode == AppCompatDelegate.MODE_NIGHT_YES) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            Toast.makeText(this, "Switched to Light Mode", Toast.LENGTH_SHORT).show();
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            Toast.makeText(this, "Switched to Dark Mode", Toast.LENGTH_SHORT).show();
        }
    }

    private void performLogout() {
        Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
