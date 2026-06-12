package com.example.loantracker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText user, pass;
    Button login;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        user = findViewById(R.id.etUser);
        pass = findViewById(R.id.etPass);
        login = findViewById(R.id.btnLogin);

        login.setOnClickListener(v -> {

            String u = user.getText().toString();
            String p = pass.getText().toString();

            if (u.equals("admin") && p.equals("123")) {

                Intent intent =
                        new Intent(MainActivity.this,
                                LoanActivity.class);

                startActivity(intent);

            } else {

                Toast.makeText(this,
                        "Invalid Login",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}