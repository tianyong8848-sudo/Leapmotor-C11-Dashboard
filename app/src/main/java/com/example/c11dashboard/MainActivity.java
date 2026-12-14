package com.example.c11dashboard;

import android.app.Activity;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Bundle;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.graphics.Color;
import android.graphics.Typeface;

public class MainActivity extends Activity {
    private TextView status;
    private DisplayManager displayManager;
    private DashboardPresentation presentation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(1024, 1024);
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN |
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        );

        displayManager = (DisplayManager) getSystemService(Context.DISPLAY_SERVICE);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(32, 32, 32, 32);
        root.setBackgroundColor(Color.rgb(12, 18, 28));

        TextView title = new TextView(this);
        title.setText("C11 独立仪表盘 PRO");
        title.setTextColor(Color.WHITE);
        title.setTextSize(28);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);

        status = new TextView(this);
        status.setTextColor(Color.GREEN);
        status.setTextSize(18);
        status.setGravity(Gravity.CENTER);
        status.setPadding(0, 24, 0, 24);

        Button refresh = new Button(this);
        refresh.setText("检测仪表副屏");
        refresh.setOnClickListener(v -> detectDisplays());

        Button show = new Button(this);
        show.setText("显示仪表测试画面");
        show.setOnClickListener(v -> showDashboard());

        root.addView(title);
        root.addView(status);
        root.addView(refresh);
        root.addView(show);
        setContentView(root);

        detectDisplays();
    }

    private void detectDisplays() {
        Display[] displays = displayManager.getDisplays(DisplayManager.DISPLAY_CATEGORY_PRESENTATION);
        status.setText("检测到副屏数量：" + displays.length);
        if (displays.length > 0) {
            Display d = displays[0];
            status.append("\n副屏：" + d.getName());
            status.append("\n分辨率：" + d.getMode().getPhysicalWidth()
                + " × " + d.getMode().getPhysicalHeight());
        }
    }

    private void showDashboard() {
        Display[] displays = displayManager.getDisplays(DisplayManager.DISPLAY_CATEGORY_PRESENTATION);
        if (displays.length == 0) {
            status.setText("未发现可用副屏，请检查车机连接。");
            return;
        }
        if (presentation != null) presentation.dismiss();
        presentation = new DashboardPresentation(this, displays[0]);
        presentation.show();
        status.setText("仪表测试画面已发送到：" + displays[0].getName());
    }
}
