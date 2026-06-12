package com.example.loantracker;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

public class LoanActivity extends AppCompatActivity {

    Button btnLocation, btnSave;
    TextView txtLocation;

    FusedLocationProviderClient client;

    String latitude = "";
    String longitude = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loan);

        btnLocation = findViewById(R.id.btnLocation);
        btnSave = findViewById(R.id.btnSave);
        txtLocation = findViewById(R.id.txtLocation);

        client = LocationServices
                .getFusedLocationProviderClient(this);

        btnLocation.setOnClickListener(v -> getLocation());

        btnSave.setOnClickListener(v -> {

            Toast.makeText(this,
                    "Loan Data Saved Successfully",
                    Toast.LENGTH_LONG).show();
        });
    }

    private void getLocation() {

        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{
                            Manifest.permission.ACCESS_FINE_LOCATION
                    },
                    100);

            return;
        }

        client.getLastLocation()
                .addOnSuccessListener(location -> {

                    if (location != null) {

                        latitude =
                                String.valueOf(
                                        location.getLatitude());

                        longitude =
                                String.valueOf(
                                        location.getLongitude());

                        txtLocation.setText(
                                "Latitude : " + latitude +
                                        "\nLongitude : " + longitude);
                    }
                });
    }
}