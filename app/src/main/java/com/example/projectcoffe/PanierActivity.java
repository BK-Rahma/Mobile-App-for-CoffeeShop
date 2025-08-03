package com.example.projectcoffe;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class PanierActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_panier);

        String productName = getIntent().getStringExtra("productName");
        String productDescription = getIntent().getStringExtra("productDescription");
        int productPrice = getIntent().getIntExtra("productPrice", 0);

        TextView productDetails = findViewById(R.id.product_details);
        productDetails.setText(
                "Produit : " + productName +
                        "\nDescription : " + productDescription +
                        "\nPrix : " + productPrice + " dt"
        );
    }
}
