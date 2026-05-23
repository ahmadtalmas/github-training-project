package com.example.test_project.ui.theme;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.test_project.R;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity{
    private ActivityResultLauncher<Intent> launcher;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        launcher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),result->{
            if(result.getResultCode() == RESULT_OK){
                Intent data = result.getData();
                if(data != null){
                    Toast.makeText(this, "data successfully reached", Toast.LENGTH_SHORT).show();
                }
            }
        });
        RecyclerView recyclerView = findViewById(R.id.recyclerView);

        List<product> products = new ArrayList<>();
        products.add(new product("Phone", 500.0, R.drawable.phone));
        products.add(new product("Headphone", 120.0, R.drawable.headphones));
        products.add(new product("laptop", 900.0, R.drawable.laptop));
        products.add(new product("SmartPhone", 250.0, R.drawable.watch));

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new productadapter(this,products,launcher));
    }
}
