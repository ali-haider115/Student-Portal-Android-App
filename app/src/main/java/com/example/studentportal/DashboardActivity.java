package com.example.studentportal;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager2.widget.ViewPager2;

import com.example.studentportal.adapter.DashboardPagerAdapter;
import com.example.studentportal.fragment.HomeFragment;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.Locale;

public class DashboardActivity extends AppCompatActivity implements
        NavigationView.OnNavigationItemSelectedListener,
        HomeFragment.OnTabSwitchListener {

    private static final String PREF_NAME = "StudentPortalPrefs";
    private static final String[] TAB_TITLES = new String[]{"Home", "Courses", "Profile"};

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private MaterialToolbar toolbarDashboard;
    private TabLayout tabLayoutDashboard;
    private ViewPager2 viewPagerDashboard;

    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);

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

        // Prevent dashboard access without a valid simulated login session
        if (!validateSession()) {
            return;
        }

        setupToolbarAndDrawer();
        setupTabs();
        setupBackPressHandler();
    }

    private void initViews() {
        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigationView);
        toolbarDashboard = findViewById(R.id.toolbarDashboard);
        tabLayoutDashboard = findViewById(R.id.tabLayoutDashboard);
        viewPagerDashboard = findViewById(R.id.viewPagerDashboard);
    }

    private void setupToolbarAndDrawer() {
        setSupportActionBar(toolbarDashboard);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbarDashboard,
                R.string.app_name, R.string.app_name);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        navigationView.setNavigationItemSelectedListener(this);
        navigationView.setCheckedItem(R.id.nav_dashboard);

        // Update drawer header details with current user name and email
        View headerView = navigationView.getHeaderView(0);
        if (headerView != null) {
            TextView tvNavHeaderName = headerView.findViewById(R.id.tvNavHeaderName);
            TextView tvNavHeaderEmail = headerView.findViewById(R.id.tvNavHeaderEmail);

            String name = getUserDisplayName();
            tvNavHeaderName.setText(name);
            tvNavHeaderEmail.setText(userEmail != null ? userEmail : "student@portal.edu");
        }
    }

    private void setupTabs() {
        DashboardPagerAdapter adapter = new DashboardPagerAdapter(this);
        viewPagerDashboard.setAdapter(adapter);

        new TabLayoutMediator(tabLayoutDashboard, viewPagerDashboard, (tab, position) -> {
            tab.setText(TAB_TITLES[position]);
        }).attach();

        viewPagerDashboard.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                if (navigationView != null) {
                    if (position == 0) {
                        navigationView.setCheckedItem(R.id.nav_dashboard);
                    } else if (position == 1) {
                        navigationView.setCheckedItem(R.id.nav_courses);
                    } else if (position == 2) {
                        navigationView.setCheckedItem(R.id.nav_profile);
                    }
                }
            }
        });
    }

    @Override
    public void onSwitchToTab(int tabIndex) {
        if (viewPagerDashboard != null && tabIndex >= 0 && tabIndex < TAB_TITLES.length) {
            viewPagerDashboard.setCurrentItem(tabIndex, true);
        }
    }

    private String getUserDisplayName() {
        if (userEmail == null || userEmail.isEmpty()) {
            return "Student";
        }
        SharedPreferences prefs = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        String normalizedEmail = userEmail.toLowerCase(Locale.ROOT);
        String savedName = prefs.getString("name_" + normalizedEmail, null);
        if (savedName != null && !savedName.isEmpty()) {
            return savedName;
        }
        if (userEmail.contains("@")) {
            String prefix = userEmail.substring(0, userEmail.indexOf("@"));
            if (!prefix.isEmpty()) {
                return Character.toUpperCase(prefix.charAt(0)) + prefix.substring(1);
            }
        }
        return "Student";
    }

    private boolean validateSession() {
        userEmail = getIntent().getStringExtra("USER_EMAIL");
        if (userEmail == null || userEmail.trim().isEmpty()) {
            Toast.makeText(this, "Unauthorized access. Please login first.", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
            return false;
        }
        return true;
    }

    private void setupBackPressHandler() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawerLayout != null && drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else if (viewPagerDashboard != null && viewPagerDashboard.getCurrentItem() != 0) {
                    viewPagerDashboard.setCurrentItem(0, true);
                } else {
                    finish();
                }
            }
        });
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
            viewPagerDashboard.setCurrentItem(0, true);
            return true;
        } else if (id == R.id.action_profile) {
            viewPagerDashboard.setCurrentItem(2, true);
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
                .setMessage("Student Portal v1.0\n\nDeveloped for academic management, course registration, attendance monitoring, and grade tracking.")
                .setPositiveButton(R.string.dialog_btn_ok, (dialog, which) -> dialog.dismiss())
                .show();
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.nav_dashboard) {
            viewPagerDashboard.setCurrentItem(0, true);
            navigationView.setCheckedItem(R.id.nav_dashboard);
        } else if (id == R.id.nav_courses) {
            viewPagerDashboard.setCurrentItem(1, true);
            navigationView.setCheckedItem(R.id.nav_courses);
        } else if (id == R.id.nav_attendance) {
            showModuleDialog("Attendance", "Attendance Summary:\n• Overall Attendance: 92%\n• Status: Good Standing\n• Total Classes Attended: 46 / 50");
            navigationView.setCheckedItem(R.id.nav_attendance);
        } else if (id == R.id.nav_assignments) {
            openAcademicsTab(1);
            navigationView.setCheckedItem(R.id.nav_assignments);
        } else if (id == R.id.nav_results) {
            showModuleDialog("Results", "Academic Results (GPA):\n• Current Semester GPA: 3.82\n• Cumulative GPA: 3.75\n• Status: Dean's Honor List");
            navigationView.setCheckedItem(R.id.nav_results);
        } else if (id == R.id.nav_timetable) {
            openAcademicsTab(2);
            navigationView.setCheckedItem(R.id.nav_timetable);
        } else if (id == R.id.nav_profile) {
            viewPagerDashboard.setCurrentItem(2, true);
            navigationView.setCheckedItem(R.id.nav_profile);
        } else if (id == R.id.nav_logout) {
            performLogout();
        }

        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    private void openAcademicsTab(int tabIndex) {
        Intent intent = new Intent(DashboardActivity.this, AcademicsActivity.class);
        intent.putExtra("INITIAL_TAB", tabIndex);
        intent.putExtra("USER_EMAIL", userEmail);
        startActivity(intent);
    }

    private void showModuleDialog(String moduleName, String details) {
        new AlertDialog.Builder(this)
                .setTitle(moduleName + " Module")
                .setMessage(details)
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
        Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
