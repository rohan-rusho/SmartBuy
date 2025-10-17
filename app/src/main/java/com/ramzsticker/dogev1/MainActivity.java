package com.ramzsticker.dogev1;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class MainActivity extends AppCompatActivity {

    private EditText inputPrice, inputQuantity;
    private TextView textResult;
    private AppCompatButton btnCalculate, btnReset, btnShare, btnCopy;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputPrice = findViewById(R.id.inputPrice);
        inputQuantity = findViewById(R.id.inputQuantity);
        textResult = findViewById(R.id.textResult);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnReset = findViewById(R.id.btnReset);
        btnShare = findViewById(R.id.btnShare);
        btnCopy = findViewById(R.id.btnCopy);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String priceStr = inputPrice.getText().toString().trim();
                String quantityStr = inputQuantity.getText().toString().trim();

                if (TextUtils.isEmpty(priceStr) || TextUtils.isEmpty(quantityStr)) {
                    Toast.makeText(MainActivity.this, "Please enter both price and quantity", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    double price = Double.parseDouble(priceStr);
                    double quantity = Double.parseDouble(quantityStr);

                    if (quantity == 0) {
                        textResult.setText("Quantity cannot be zero");
                        return;
                    }

                    double unitPrice = price / quantity;
                    textResult.setText(String.format("৳ %.2f per unit", unitPrice));
                } catch (NumberFormatException e) {
                    textResult.setText("Invalid input");
                }
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                inputPrice.setText("");
                inputQuantity.setText("");
                textResult.setText("Result will appear here");
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String result = textResult.getText().toString();
                if (!result.equals("Result will appear here") && !result.isEmpty()) {
                    ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
                    ClipData clip = ClipData.newPlainText("Unit Price", result);
                    clipboard.setPrimaryClip(clip);
                    Toast.makeText(MainActivity.this, "Copied to clipboard!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String result = textResult.getText().toString();
                if (!result.equals("Result will appear here") && !result.isEmpty()) {
                    Intent shareIntent = new Intent(Intent.ACTION_SEND);
                    shareIntent.setType("text/plain");
                    shareIntent.putExtra(Intent.EXTRA_TEXT, result);
                    startActivity(Intent.createChooser(shareIntent, "Share Unit Price"));
                }
            }
        });
    }
}