/*
 * @Author: {lipeiyu}
 * @Date: 2026-05-15 11:05:25
 * @LastEditTime: 2026-05-15 15:03:16
 * @LastEditors: {lipeiyu}
 * @Description: 
 */
package com.example.demo;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView textView;
    private Button button1;
    private Button button2;
    private Button button3;
    private int clickCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 初始化 UI 控件
        textView = findViewById(R.id.textView);
        button1 = findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);

        // 按钮 1：点击计数
        button1.setOnClickListener(v -> {
            clickCount++;
            textView.setText("你点击了 " + clickCount + " 次！");
        });

        // 按钮 2：弹窗提示
        button2.setOnClickListener(v -> {
            Toast.makeText(MainActivity.this, "你好！这是一个 Demo 应用", Toast.LENGTH_SHORT).show();
        });

        // 按钮 3：重置
        button3.setOnClickListener(v -> {
            clickCount = 0;
            textView.setText("欢迎使用 Android Demo！");
            Toast.makeText(MainActivity.this, "已重置", Toast.LENGTH_SHORT).show();
        });
    }
}