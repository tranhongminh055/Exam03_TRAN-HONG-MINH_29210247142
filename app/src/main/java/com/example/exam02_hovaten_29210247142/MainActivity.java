package com.example.exam02_hovaten_29210247142;

import android.os.Bundle;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // show the login screen
        setContentView(R.layout.activity_main);

        // when user signs in, go to CartActivity
        findViewById(R.id.btnSignIn).setOnClickListener(v ->
                startActivity(new Intent(this, CartActivity.class)));
    }

}
