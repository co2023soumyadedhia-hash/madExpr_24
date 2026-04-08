package com.example.mad_24;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnEmail = findViewById(R.id.btnEmail);

        btnEmail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(Intent.ACTION_SEND);
                intent.setType("message/rfc822"); // email apps only

                intent.putExtra(Intent.EXTRA_EMAIL, new String[]{"example@gmail.com"});
                intent.putExtra(Intent.EXTRA_SUBJECT, "Test Subject");
                intent.putExtra(Intent.EXTRA_TEXT, "Hello, this is a test email.");

                startActivity(Intent.createChooser(intent, "Choose Email App"));
            }
        });
    }
}