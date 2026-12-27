package com.example.mynotes;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class WorkerAICrashActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String raw = getIntent().getStringExtra("stack");
        final String stack = (raw != null && !raw.isEmpty()) ? raw : "Unknown runtime error";
        final String pkg = getIntent().getStringExtra("pkg");
        String firstLine = stack.split("\n")[0];

        int pad = (int) (16 * getResources().getDisplayMetrics().density);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.parseColor("#131314"));
        root.setPadding(pad, pad * 2, pad, pad);

        TextView title = new TextView(this);
        title.setText("توقف التطبيق عن العمل (تقرير الخطأ)");
        title.setTextColor(Color.parseColor("#F28B82"));
        title.setTextSize(18f);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        root.addView(title);

        TextView summary = new TextView(this);
        summary.setText(firstLine);
        summary.setTextColor(Color.parseColor("#FAD2CF"));
        summary.setBackgroundColor(Color.parseColor("#3B1F1E"));
        summary.setTextSize(13f);
        summary.setTypeface(Typeface.MONOSPACE);
        summary.setPadding(pad, pad / 2, pad, pad / 2);
        summary.setTextIsSelectable(true);
        LinearLayout.LayoutParams sumLp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        sumLp.topMargin = pad / 2;
        sumLp.bottomMargin = pad / 2;
        root.addView(summary, sumLp);

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(Color.parseColor("#1E1F22"));
        TextView details = new TextView(this);
        details.setText(stack);
        details.setTextColor(Color.parseColor("#E3E3E3"));
        details.setTextSize(11f);
        details.setTypeface(Typeface.MONOSPACE);
        details.setPadding(pad / 2, pad / 2, pad / 2, pad / 2);
        details.setTextIsSelectable(true);
        scroll.addView(details);
        LinearLayout.LayoutParams scrollLp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f
        );
        root.addView(scroll, scrollLp);

        LinearLayout buttons = new LinearLayout(this);
        buttons.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout.LayoutParams rowLp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        rowLp.topMargin = pad / 2;

        Button copyBtn = new Button(this);
        copyBtn.setText("نسخ الخطأ");
        copyBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ClipboardManager cm = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
                if (cm != null) {
                    cm.setPrimaryClip(ClipData.newPlainText("crash", stack));
                    Toast.makeText(WorkerAICrashActivity.this, "تم نسخ تقرير الخطأ", Toast.LENGTH_SHORT).show();
                }
            }
        });
        LinearLayout.LayoutParams bLp = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        buttons.addView(copyBtn, bLp);

        Button restartBtn = new Button(this);
        restartBtn.setText("إعادة التشغيل");
        restartBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (pkg != null) {
                    Intent launch = getPackageManager().getLaunchIntentForPackage(pkg);
                    if (launch != null) {
                        launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(launch);
                    }
                }
                finish();
            }
        });
        buttons.addView(restartBtn, bLp);

        root.addView(buttons, rowLp);
        setContentView(root);
    }
}