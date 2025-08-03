package com.example.projectcoffe;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class FrappucinoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_frappucino);

    }
    public void onItemClickReturn(View view) {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }

    // Méthode pour gérer le clic sur les items (textView)
    public void onItemClick(View view) {
        Intent intent = new Intent(this, ProductDetailsActivity.class);
        startActivity(intent);
    }

    public void onAddToCartClick(View view) {
        String productName = "";
        String productDescription = "";
        int productPrice = 0;

        // Utilisation de if-else à la place de switch
        if (view.getId() == R.id.add_caramel_button) {
            productName = "Frappuccino Caramel";
            productDescription = "with steamed milk or Oat Milk";
            productPrice = 11;
        } else if (view.getId() == R.id.add_pistachio_button) {
            productName = "Frappuccino Pistachio";
            productDescription = "With Normal | Oat Milk";
            productPrice = 16;
        } else if (view.getId() == R.id.add_coffee_button) {
            productName = "Frappuccino Coffee";
            productDescription = "With Normal | Oat Milk";
            productPrice = 10;
        } else if (view.getId() == R.id.add_chocolate_button) {
            productName = "Frappuccino Chocolate";
            productDescription = "With Normal | Oat Milk";
            productPrice = 13;
        } else if (view.getId() == R.id.add_hazelnut_button) {
            productName = "Frappuccino Hazelnut";
            productDescription = "With Normal | Oat Milk";
            productPrice = 12;
        }

        // Envoyer les données du produit à PanierActivity
        Intent intent = new Intent(this, PanierActivity.class);
        intent.putExtra("productName", productName);
        intent.putExtra("productDescription", productDescription);
        intent.putExtra("productPrice", productPrice);
        startActivity(intent);

        // Afficher un Toast
        Toast.makeText(this, productName + " ajouté au panier", Toast.LENGTH_SHORT).show();
    }




}