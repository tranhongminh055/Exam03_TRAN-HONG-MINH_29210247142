package com.example.exam02_hovaten_29210247142;

import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class PaymentActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        findViewById(R.id.btnAdd).setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Thong tin")
                    .setMessage("Dat hang thanh cong!")
                    .setPositiveButton("OK", (dialog, which) -> finish())
                    .show();
        });
    }
}