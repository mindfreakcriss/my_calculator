package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.HashMap;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{

    private TextView tv_content;

    private TextView tv_result;

    private HashMap<String, Button> btnMap = new HashMap<>();;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        tv_content = findViewById(R.id.tv_content);
        tv_result = findViewById(R.id.tv_result);

        btnMap.put("btn"+R.id.zero, findViewById(R.id.zero));
        btnMap.put("btn"+R.id.one, findViewById(R.id.one));
        btnMap.put("btn"+R.id.two, findViewById(R.id.two));
        btnMap.put("btn"+R.id.three, findViewById(R.id.three));
        btnMap.put("btn"+R.id.four, findViewById(R.id.four));
        btnMap.put("btn"+R.id.five, findViewById(R.id.five));
        btnMap.put("btn"+R.id.six, findViewById(R.id.six));
        btnMap.put("btn"+R.id.seven, findViewById(R.id.seven));
        btnMap.put("btn"+R.id.eight, findViewById(R.id.eight));
        btnMap.put("btn"+R.id.nine, findViewById(R.id.nine));
        btnMap.put("btn"+R.id.plus, findViewById(R.id.plus));
        btnMap.put("btn"+R.id.divide, findViewById(R.id.divide));
        btnMap.put("btn"+R.id.times, findViewById(R.id.times));
        btnMap.put("btn"+R.id.minus, findViewById(R.id.minus));
        btnMap.put("btn"+R.id.clear, findViewById(R.id.clear));
        btnMap.put("btn"+R.id.equals,findViewById(R.id.equals));

        for (Button btn : btnMap.values()) {
            btn.setOnClickListener(this);
        }
    }

    @Override
    public void onClick(View v) {

        int id = v.getId();
        String key = "btn" + id;
        String value = btnMap.get(key).getText().toString();
        String temp = tv_content.getText().toString();
        tv_content.setText(value);

        //编写栈的算法处理
        if (id == R.id.one) {

        } else if (id == R.id.two) {
            
        } else if (id == R.id.three) {

        } else if (id == R.id.four) {

        } else if (id == R.id.five) {

        } else if (id == R.id.six) {

        } else if (id == R.id.seven) {

        } else if (id == R.id.eight) {

        } else if (id == R.id.nine) {

        } else if (id == R.id.zero) {

        } else if (id == R.id.plus) {

        } else if (id == R.id.minus) {

        } else if (id == R.id.times) {

        } else if (id == R.id.divide) {

        } else if (id == R.id.equals) {
            tv_result.setText(temp);
        }
    }
}