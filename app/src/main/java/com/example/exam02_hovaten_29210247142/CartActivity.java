package com.example.exam02_hovaten_29210247142;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class CartActivity extends AppCompatActivity {
    int q1 = 1, q2 = 1, q3 = 1;
    double price = 15.99;

    TextView t1, t2, t3, sub, ship, total;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        t1 = findViewById(R.id.qty1);
        t2 = findViewById(R.id.qty2);
        t3 = findViewById(R.id.qty3);

        sub = findViewById(R.id.txtSubtotal);
        ship = findViewById(R.id.txtShip);
        total = findViewById(R.id.txtTotal);

        findViewById(R.id.plus1).setOnClickListener(v -> { q1++; update(); });
        findViewById(R.id.minus1).setOnClickListener(v -> { if (q1 > 1) q1--; update(); });

        findViewById(R.id.plus2).setOnClickListener(v -> { q2++; update(); });
        findViewById(R.id.minus2).setOnClickListener(v -> { if (q2 > 1) q2--; update(); });

        findViewById(R.id.plus3).setOnClickListener(v -> { q3++; update(); });
        findViewById(R.id.minus3).setOnClickListener(v -> { if (q3 > 1) q3--; update(); });

        findViewById(R.id.btnOrder).setOnClickListener(v ->
                startActivity(new Intent(this, PaymentActivity.class)));

        update();
    }

    void update() {
        t1.setText(String.valueOf(q1));
        t2.setText(String.valueOf(q2));
        t3.setText(String.valueOf(q3));

        double subtotal = (q1 + q2 + q3) * price;
        double s = subtotal > 100 ? 0 : 20;
        double t = subtotal + s;

        sub.setText("Subtotal: $" + String.format("%.2f", subtotal));
        ship.setText("Shipping: $" + String.format("%.2f", s));
        total.setText("Total: $" + String.format("%.2f", t));
    }
}

