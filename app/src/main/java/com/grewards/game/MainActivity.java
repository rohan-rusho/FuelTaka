package com.grewards.game;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextTaka, editTextMileage;
    private AppCompatButton btnCalc, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textFuelTakaResult;
    private String resultText = "";

    DecimalFormat format = new DecimalFormat("#,##0.00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextTaka = findViewById(R.id.editTextTaka);
        editTextMileage = findViewById(R.id.editTextMileage);
        btnCalc = findViewById(R.id.btnCalculateFuelTaka);
        btnCopy = findViewById(R.id.btnCopyFuelTaka);
        btnShare = findViewById(R.id.btnShareFuelTaka);
        btnReset = findViewById(R.id.btnResetFuelTaka);
        resultCard = findViewById(R.id.resultCardFuelTaka);
        textFuelTakaResult = findViewById(R.id.textFuelTakaResult);

        resultCard.setVisibility(View.VISIBLE);
        textFuelTakaResult.setText("Distance will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateDistance();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculateDistance() {
        String takaStr = editTextTaka.getText().toString().trim();
        String mileageStr = editTextMileage.getText().toString().trim();

        if (takaStr.isEmpty() || mileageStr.isEmpty()) {
            Toast.makeText(this, "Enter both taka and mileage.", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            double taka = Double.parseDouble(takaStr);
            double mileage = Double.parseDouble(mileageStr);

            if (taka <= 0 || mileage <= 0) {
                Toast.makeText(this, "Values must be positive.", Toast.LENGTH_SHORT).show();
                return;
            }

            double distance = taka * mileage;
            resultText = "You can drive: " + format.format(distance) + " km";

            textFuelTakaResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
            // Do not clear input on calculate
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("FuelTaka Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextTaka.setText("");
        editTextMileage.setText("");
        resultText = "";
        textFuelTakaResult.setText("Distance will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}