package com.example.c11dashboard;

import android.app.Presentation;
import android.content.Context;
import android.os.Bundle;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.graphics.Color;
import android.graphics.Typeface;

public class DashboardPresentation extends Presentation {
    public DashboardPresentation(Context context, Display display) {
        super(context, display);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setType(android.view.WindowManager.LayoutParams.TYPE_PRESENTATION);
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN |
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        );

        LinearLayout root = new LinearLayout(getContext());
        root.setOrientation(LinearLayout.HORIZONTAL);
        root.setGravity(Gravity.CENTER);
        root.setBackgroundColor(Color.rgb(5, 8, 14));
        root.setPadding(30, 20, 30, 20);

        TextView speed = new TextView(getContext());
        speed.setText("  00  ");
        speed.setTextSize(110);
        speed.setTextColor(Color.WHITE);
        speed.setTypeface(null, Typeface.BOLD);

        TextView unit = new TextView(getContext());
        unit.setText("km/h\n\nC11 PRO");
        unit.setTextSize(24);
        unit.setTextColor(Color.rgb(0, 220, 255));
        unit.setGravity(Gravity.CENTER);

        TextView right = new TextView(getContext());
        right.setText("READY\n\n续航  -- km\n电量  -- %");
        right.setTextSize(24);
        right.setTextColor(Color.WHITE);
        right.setGravity(Gravity.CENTER);

        root.addView(speed);
        root.addView(unit);
        root.addView(right);
        setContentView(root);
    }
}
