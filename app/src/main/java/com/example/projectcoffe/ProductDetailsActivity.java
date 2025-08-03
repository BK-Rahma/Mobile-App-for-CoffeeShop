package com.example.projectcoffe;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProductDetailsActivity extends AppCompatActivity {

    private int quantity = 1; // Quantité initiale
    private TextView quantityTextView;
    private TextView priceTextView;
    private final int unitPrice = 9; // Prix unitaire en DT

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_details);

        // Initialisation des vues
        quantityTextView = findViewById(R.id.quantity);
        priceTextView = findViewById(R.id.price);

        ImageButton decreaseButton = findViewById(R.id.decreaseButton);
        ImageButton increaseButton = findViewById(R.id.increaseButton);

        // Gestion des clics pour diminuer la quantité
        decreaseButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (quantity > 1) {
                    quantity--;
                    updateQuantityAndPrice();
                } else {
                    Toast.makeText(ProductDetailsActivity.this, "Quantité minimale atteinte", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Gestion des clics pour augmenter la quantité
        increaseButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                quantity++;
                updateQuantityAndPrice();
            }
        });

        // Initialisation des valeurs affichées
        updateQuantityAndPrice();
    }

    // Méthode appelée pour mettre à jour la quantité et le prix total
    private void updateQuantityAndPrice() {
        quantityTextView.setText(String.valueOf(quantity));
        int totalPrice = quantity * unitPrice;
        priceTextView.setText(totalPrice + " dt");
    }

    // Gestion du clic sur le bouton "Retour"
    public void onItemClickReturn(View view) {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }
}
