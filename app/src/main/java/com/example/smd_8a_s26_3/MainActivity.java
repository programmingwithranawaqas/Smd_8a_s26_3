package com.example.smd_8a_s26_3;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btnWelcome, btnGetInformation;
    EditText etFirstName;
    TextView tvSecondName;
    ImageView ivCall, ivAddress, ivUrl;

    ActivityResultLauncher<Intent> getInformationLauncher;
    String secondname, url, phone, address;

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
        init();
//        btnWelcome.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//            }
//        });



        btnWelcome.setOnClickListener((v)->{
            String firstname = etFirstName.getText().toString().trim();

            if(TextUtils.isEmpty(firstname))
            {
                etFirstName.setError("Name can't be empty.");
                return;
            }

            Intent intent = new Intent(MainActivity.this, WelcomeActivity.class);
            intent.putExtra(KeyUtils.KEY_FIRSTNAME, firstname);
            startActivity(intent);
            finish();
        });
        btnGetInformation.setOnClickListener((v)->{
            Intent i = new Intent(MainActivity.this, GetInformation.class);
            getInformationLauncher.launch(i);

        });
        ivCall.setOnClickListener((v)->{
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:"+phone));
            startActivity(intent);
        });
        ivUrl.setOnClickListener((v)->{
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse(url));
            startActivity(intent);
        });
        ivAddress.setOnClickListener((v)->{
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse("google.navigation:q="+address));
            intent.setPackage("com.google.android.apps.maps");
            startActivity(intent);
        });

    }

    private void init()
    {
        btnWelcome = findViewById(R.id.btnWelcome);
        btnGetInformation = findViewById(R.id.btnGetInformation);
        etFirstName = findViewById(R.id.etFirstName);
        tvSecondName = findViewById(R.id.tvSecondName);
        ivAddress = findViewById(R.id.ivAddress);
        ivCall = findViewById(R.id.ivCall);
        ivUrl = findViewById(R.id.ivUrl);

        tvSecondName.setVisibility(GONE);
        ivUrl.setVisibility(GONE);
        ivCall.setVisibility(GONE);
        ivAddress.setVisibility(GONE);



        getInformationLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                (result)->{
                    if(result.getResultCode() == RESULT_CANCELED)
                    {
                        Toast.makeText(this, "Give information to proceed", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    if(result.getResultCode()==RESULT_OK && result.getData()!=null)
                    {
                        Intent data = result.getData();
                        url = data.getStringExtra(KeyUtils.KEY_URL);
                        phone = data.getStringExtra(KeyUtils.KEY_PHONE);
                        secondname = data.getStringExtra(KeyUtils.KEY_SECONDNAME);
                        address = data.getStringExtra(KeyUtils.KEY_ADDRESS);

                        toggleVisibility();

                    }

                }
        );

    }

    private void toggleVisibility() {
        tvSecondName.setVisibility(VISIBLE);
        ivUrl.setVisibility(VISIBLE);
        ivCall.setVisibility(VISIBLE);
        ivAddress.setVisibility(VISIBLE);
    }


}