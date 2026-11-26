package com.tvsraider.xconnect;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

public final class MainActivity extends Activity {
    private static final int BG = Color.rgb(10, 13, 18);
    private static final int PANEL = Color.rgb(22, 28, 37);
    private static final int MUTED = Color.rgb(145, 157, 173);
    private static final int ACCENT = Color.rgb(0, 220, 170);
    private static final int WHITE = Color.rgb(242, 246, 250);

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);
        getWindow().getDecorView().setSystemUiVisibility(0);
        setContentView(buildDashboard());
        android.view.View root = findViewById(android.R.id.content);
        root.setOnApplyWindowInsetsListener((view, insets) -> {
            int top = insets.getSystemWindowInsetTop();
            int bottom = insets.getSystemWindowInsetBottom();
            view.setPadding(0, top, 0, bottom);
            return insets;
        });
    }

    private View buildDashboard() {
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(20), dp(26), dp(20), dp(18));
        page.setBackgroundColor(BG);

        TextView brand = text("TVSRAIDER  /  XCONNECT", 13, ACCENT, true);
        page.addView(brand);

        TextView title = text("RIDE CONTROL", 27, WHITE, true);
        LinearLayout.LayoutParams titleLp = params(-2, -2);
        titleLp.topMargin = dp(7);
        page.addView(title, titleLp);

        TextView status = text("●  BIKE DISCONNECTED", 11, MUTED, true);
        LinearLayout.LayoutParams statusLp = params(-2, -2);
        statusLp.topMargin = dp(8);
        page.addView(status, statusLp);

        LinearLayout speedPanel = panel();
        LinearLayout.LayoutParams speedLp = params(-1, dp(220));
        speedLp.topMargin = dp(24);
        page.addView(speedPanel, speedLp);

        TextView speedLabel = text("CURRENT SPEED", 11, MUTED, true);
        speedLabel.setGravity(Gravity.CENTER);
        speedPanel.addView(speedLabel);

        TextView speed = text("--", 76, WHITE, true);
        speed.setGravity(Gravity.CENTER);
        speedPanel.addView(speed, params(-1, -2));

        TextView unit = text("KM/H", 12, ACCENT, true);
        unit.setGravity(Gravity.CENTER);
        speedPanel.addView(unit);

        LinearLayout metrics = new LinearLayout(this);
        metrics.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout.LayoutParams metricsLp = params(-1, dp(112));
        metricsLp.topMargin = dp(14);
        page.addView(metrics, metricsLp);
        metrics.addView(metric("ENGINE RPM", "----", "RPM"), new LinearLayout.LayoutParams(0, -1, 1));
        View gap = new View(this);
        metrics.addView(gap, new LinearLayout.LayoutParams(dp(10), 1));
        metrics.addView(metric("GEAR", "--", "GEAR"), new LinearLayout.LayoutParams(0, -1, 1));
        metrics.addView(gap = new View(this), new LinearLayout.LayoutParams(dp(10), 1));
        metrics.addView(metric("FUEL", "--", "BARS"), new LinearLayout.LayoutParams(0, -1, 1));

        LinearLayout bottom = panel();
        LinearLayout.LayoutParams bottomLp = params(-1, -2);
        bottomLp.topMargin = dp(14);
        page.addView(bottom, bottomLp);
        TextView ride = text("READY FOR YOUR NEXT RIDE", 13, WHITE, true);
        bottom.addView(ride);
        TextView hint = text("Switch on the ignition, then connect your Raider.", 12, MUTED, false);
        LinearLayout.LayoutParams hintLp = params(-1, -2);
        hintLp.topMargin = dp(7);
        bottom.addView(hint, hintLp);

        TextView connect = text("  CONNECT BIKE  ", 13, BG, true);
        connect.setGravity(Gravity.CENTER);
        connect.setBackgroundColor(ACCENT);
        LinearLayout.LayoutParams connectLp = params(-1, dp(48));
        connectLp.topMargin = dp(14);
        bottom.addView(connect, connectLp);
        connect.setOnClickListener(v -> {
            status.setText("●  BLUETOOTH MODULE NOT YET CONFIGURED");
            status.setTextColor(0xFFFFB454);
        });
        return page;
    }

    private LinearLayout metric(String label, String value, String unit) {
        LinearLayout box = panel();
        box.setGravity(Gravity.CENTER);
        box.addView(text(label, 10, MUTED, true));
        TextView v = text(value, 27, WHITE, true);
        LinearLayout.LayoutParams lp = params(-2, -2);
        lp.topMargin = dp(8);
        box.addView(v, lp);
        TextView u = text(unit, 9, ACCENT, true);
        box.addView(u);
        return box;
    }

    private LinearLayout panel() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(dp(16), dp(16), dp(16), dp(16));
        l.setBackgroundColor(PANEL);
        return l;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setTypeface(Typeface.create("sans-serif-condensed", bold ? Typeface.BOLD : Typeface.NORMAL));
        return t;
    }

    private LinearLayout.LayoutParams params(int w, int h) {
        return new LinearLayout.LayoutParams(w, h);
    }
    private int dp(int n) { return (int) (n * getResources().getDisplayMetrics().density + 0.5f); }
}
