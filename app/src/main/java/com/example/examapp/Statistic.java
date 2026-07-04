package com.example.examapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Statistic extends AppCompatActivity {

    private RadioButton rbDeparture;
    private RadioButton rbArrival;
    private RadioButton rbDuration;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_statistic);

        View rootView = findViewById(R.id.root_view);
        ViewCompat.setOnApplyWindowInsetsListener(rootView, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(v.getPaddingLeft(), bars.top, v.getPaddingRight(), v.getPaddingBottom());
            return insets;
        });

        ImageView ivBack = findViewById(R.id.ivBack);
        ImageView ivExit = findViewById(R.id.ivExit);

        ivBack.setOnClickListener(v -> finish());
        ivExit.setOnClickListener(v -> finish());

        rbDeparture = findViewById(R.id.rbDeparture);
        rbArrival = findViewById(R.id.rbArrival);
        rbDuration = findViewById(R.id.rbDuration);
        Button btnReset = findViewById(R.id.btnReset);

        rbDeparture.setOnClickListener(v -> selectOnly(rbDeparture));
        rbArrival.setOnClickListener(v -> selectOnly(rbArrival));
        rbDuration.setOnClickListener(v -> selectOnly(rbDuration));

        btnReset.setOnClickListener(v -> selectOnly(rbDuration));
    }

    private void selectOnly(RadioButton selected) {
        rbDeparture.setChecked(selected == rbDeparture);
        rbArrival.setChecked(selected == rbArrival);
        rbDuration.setChecked(selected == rbDuration);
    }
}
