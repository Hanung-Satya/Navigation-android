package com.hann.navigation;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawer_layout);
        NavigationView navigationView = findViewById(R.id.nav_view);

        // Menghubungkan Hamburger Icon ke Toolbar
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // Fitur: Klik menu di sidebar muncul Toast
        navigationView.setNavigationItemSelectedListener(item -> {
            Toast.makeText(this, "Klik: " + item.getTitle(), Toast.LENGTH_SHORT).show();
            drawerLayout.closeDrawers();
            return true;
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_calendar) {
            tampilkanKalender();
            return true;
        } else if (item.getItemId() == R.id.action_delete) {
            tampilkanKonfirmasiHapus();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // Poin 3: Pop up Kalender
    private void tampilkanKalender() {
        Calendar c = Calendar.getInstance();
        new DatePickerDialog(this, (view, year, month, day) -> {
            // Aksi setelah pilih tanggal
        }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
    }

    // Poin 4: Pop up Alert Konfirmasi
    private void tampilkanKonfirmasiHapus() {
        new AlertDialog.Builder(this)
                .setTitle("Pemberitahuan")
                .setMessage("Apakah Anda yakin ingin menghapus?")
                .setPositiveButton("Hapus", (dialog, which) -> {
                    Toast.makeText(this, "Berhasil dihapus", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Batal", null)
                .show();
    }
}