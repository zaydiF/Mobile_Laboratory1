package com.example.first_project;

import static androidx.core.content.ContextCompat.startActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Toast;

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
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


//toast при заходе в приложение
        Toast.makeText(this, "Hello user!",Toast.LENGTH_SHORT).show();
    }
    //Переход на новую активити и отображение toast
    public void nextActivity(View view){
        Intent intent=new Intent(MainActivity.this, MainActivity2.class);
        startActivity(intent);
        Toast.makeText(this, "Next page", Toast.LENGTH_SHORT).show();
    }
    //отображение toast при нажатии на кнопки
    public void onClickButton1(View view){
        Toast toast = Toast.makeText(this, "Message", Toast.LENGTH_SHORT);
        toast.setGravity(Gravity.TOP,0,160);      //setGravity() не  работает
        toast.show();
    }
    public void onClickButton2(View view){
        Toast toast =Toast.makeText(this, "Save Settings", Toast.LENGTH_LONG);
        toast.setGravity(Gravity.BOTTOM,0,160);
        toast.show();
    }
    public void onClickButton3(View view){
        Toast toast = Toast.makeText(this, "Delete a file", Toast.LENGTH_SHORT);
        toast.setGravity(Gravity.CENTER,0,160);
        toast.show();
    }

    public void onClickButton4(View view){
        Toast.makeText(this, "Click", Toast.LENGTH_SHORT).show();
    }

}

