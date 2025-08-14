package com.example.viewmodel;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    private MyViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        TextView tv = findViewById(R.id.tv);
        Button btn = findViewById(R.id.btn);
        Button btn2 = findViewById(R.id.btn2);

        // ViewModelProvider를 통해 ViewModel의 인스턴스를 가져옴
        // ViewModelProvider를 사용하면 ViewModel의 생명주기를 액티비티나 프래그먼트의 생명주기와 연결할 수 있어,
        // 구성 변경(예: 화면 회전)이 발생해도 UI 관련 데이터를 유지할 수 있습니다.
        // ViewModel 인스턴스 생성 및 반환: 요청된 ViewModel 클래스의 인스턴스가 이미 존재하면 이를 반환하고,
        // 존재하지 않으면 새로운 인스턴스를 생성합니다.
        viewModel = new ViewModelProvider(this).get(MyViewModel.class);

        btn.setOnClickListener(v -> {
            viewModel.incrementCounter(); // 값 증가 메소드
            tv.setText(String.valueOf(viewModel.getCounter()));
        });

        // 초기 카운터 값으로 UI 업데이트
        tv.setText(String.valueOf(viewModel.getCounter()));

        btn2.setOnClickListener(v -> {
            Intent intent = new Intent(this, Activity2.class);
            startActivity(intent);
        });
    }
}