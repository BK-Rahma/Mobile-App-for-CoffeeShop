package com.example.projectcoffe;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

    }
    public void frapp(android.view.View view) {
        Intent intent = new Intent(this, FrappucinoActivity.class);
        startActivity(intent);
    }
    public void LatteJus(android.view.View view) {
        Intent intent = new Intent(this, LatteJusActivity.class);
        startActivity(intent);
    }
    public void onItemClick(android.view.View view) {
        Intent intent = new Intent(this, ProductDetailsActivity.class);
        startActivity(intent);
    }
}