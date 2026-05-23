package com.example.test_project.ui.theme;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.test_project.R;

public class productdetails extends AppCompatActivity {
    Button buy;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);
        buy = findViewById(R.id.buyButton);

        String name = getIntent().getStringExtra("productName");
        double price = getIntent().getDoubleExtra("productPrice",0);
        int image = getIntent().getIntExtra("productImage",R.drawable.ic_launcher_foreground);

        TextView nameV = findViewById(R.id.detailName);
        TextView priceV = findViewById(R.id.detailPrice);
        ImageView imageV = findViewById(R.id.detailImage);

        nameV.setText(name);
        priceV.setText(price + " $");
        imageV.setImageResource(image);

        buy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(getApplicationContext(),"Bought successfully",Toast.LENGTH_SHORT).show();
            }
        });
    }
}
