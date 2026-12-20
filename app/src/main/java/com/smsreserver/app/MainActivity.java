package com.smsreserver.app;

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
        layout.setBackgroundColor(Color.BLACK);
        layout.setPadding(25, 25, 25, 25);

        TextView title = new TextView(this);
        title.setText("SMS RESERVER");
        title.setTextColor(Color.CYAN);
        title.setTextSize(28);
        title.setGravity(Gravity.CENTER);

        TextView status = new TextView(this);
        status.setText("Sharing is OFF");
        status.setTextColor(Color.WHITE);
        status.setTextSize(17);
        status.setGravity(Gravity.CENTER);

        Button impact = new Button(this);
        impact.setText("IMPACT");

        Button off = new Button(this);
        off.setText("OFF");

        layout.addView(title);
        layout.addView(status);
        layout.addView(impact);
        layout.addView(off);

        setContentView(layout);

        impact.setOnClickListener(v ->
            status.setText("Sharing is ready")
        );

        off.setOnClickListener(v ->
            status.setText("Sharing is OFF")
        );
    }
}
