package com.zeeedit.ai;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 30, 30, 30);
        layout.setBackgroundColor(Color.rgb(15, 18, 35));

        TextView title = new TextView(this);
        title.setText("ZeeEdit AI");
        title.setTextSize(34);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("Your AI Video Editing Studio");
        subtitle.setTextSize(16);
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setGravity(Gravity.CENTER);

        Button editButton = new Button(this);
        editButton.setText("START AI VIDEO EDITING");

        editButton.setOnClickListener(v -> {
            new android.app.AlertDialog.Builder(this)
                .setTitle("ZeeEdit AI")
                .setMessage("Your editing studio is coming soon!")
                .setPositiveButton("OK", null)
                .show();
        });

        layout.addView(title);
        layout.addView(subtitle);
        layout.addView(editButton);

        setContentView(layout);
    }
}
