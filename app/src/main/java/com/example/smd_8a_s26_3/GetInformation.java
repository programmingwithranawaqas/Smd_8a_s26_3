package com.example.smd_8a_s26_3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class GetInformation extends AppCompatActivity {

    EditText etSecondName, etCall, etAddress, etUrl;
    Button btnCancel, btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_get_information);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        init();

        btnCancel.setOnClickListener((v)->{
            setResult(RESULT_CANCELED);
            finish();
        });

        btnSubmit.setOnClickListener((v)->{
            String secondName = etSecondName.getText().toString().trim();
            String url = etUrl.getText().toString().trim();
            String address = etAddress.getText().toString().trim();
            String phone = etCall.getText().toString().trim();

            Intent data = new Intent();
            data.putExtra(KeyUtils.KEY_SECONDNAME,secondName);
            data.putExtra(KeyUtils.KEY_ADDRESS,address);
            data.putExtra(KeyUtils.KEY_PHONE,phone);
            data.putExtra(KeyUtils.KEY_URL,url);

            setResult(RESULT_OK, data);
            finish();
        });
    }

    private void init()
    {
        etAddress = findViewById(R.id.etAddress);
        etCall = findViewById(R.id.etPhone);
        etSecondName = findViewById(R.id.etSecondName);
        etUrl = findViewById(R.id.etUrl);
        btnCancel = findViewById(R.id.btnCancel);
        btnSubmit = findViewById(R.id.btnSubmit);
    }
}