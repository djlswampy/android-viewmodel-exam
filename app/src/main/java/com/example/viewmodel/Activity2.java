package com.example.viewmodel;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class Activity2 extends AppCompatActivity {
    private MyViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_2);
        TextView tv2 = findViewById(R.id.tv2);
        Button btn3 = findViewById(R.id.btn3);

        viewModel = new ViewModelProvider(this).get(MyViewModel.class);



        tv2.setText(String.valueOf(viewModel.getCounter()));
    }
}