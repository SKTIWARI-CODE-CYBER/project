package com.example.menuapp;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.options_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menuProfile) {
            Toast.makeText(this, "Profile selected", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.menuSettings) {
            Toast.makeText(this, "Settings selected", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.menuMore) {
            Toast.makeText(this, "More Options selected", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.menuDevices) {
            Toast.makeText(this, "Devices selected", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.menulogout) {
            Toast.makeText(this, "Logged out", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.menuExit) {
            Toast.makeText(this, "Exiting app...", Toast.LENGTH_SHORT).show();
            finish(); // Closes the activity
            return true;
        } else {
            return super.onOptionsItemSelected(item);
        }
    }

}
