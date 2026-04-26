package com.example.aexpress.activities;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.aexpress.R;

public class Aboutus extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about_us);

        // Initialize views
        ImageView logoImage = findViewById(R.id.logo_image);
        TextView aboutTitle = findViewById(R.id.about_title);
        TextView aboutDescription = findViewById(R.id.about_description);
        TextView contactInfo = findViewById(R.id.contact_info);
        TextView emailAddress = findViewById(R.id.email_address);
        TextView phoneNumber = findViewById(R.id.phone_number);

        // Set your company logo image
        logoImage.setImageResource(R.drawable.techwatch);

        // Set about us information
        aboutTitle.setText("About Us");
        aboutDescription.setText("TechWatchCollection is a leading ecommerce platform specializing in high-quality watches. Our mission is to provide customers with the best selection of watches at affordable prices. We strive to offer exceptional customer service and ensure a seamless shopping experience for watch enthusiasts around the world.");

        // Set contact information
        contactInfo.setText("Contact Us");
        emailAddress.setText("Email: info@techwatchcollection.com");
        phoneNumber.setText("Phone: 8080811780");
    }
}
