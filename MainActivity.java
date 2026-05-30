package com.example.quickpaylauncher;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private static final String WECHAT_PACKAGE = "com.tencent.mm";
    private static final String ALIPAY_PACKAGE = "com.eg.android.AlipayGphone";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.parseColor("#F6F8FB"));
        getWindow().setNavigationBarColor(Color.parseColor("#F6F8FB"));

        ScrollView scrollView = new ScrollView(this);
        scrollView.setFillViewport(true);
        scrollView.setBackgroundColor(Color.parseColor("#F6F8FB"));

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setPadding(dp(22), dp(44), dp(22), dp(28));
        root.setBackgroundColor(Color.parseColor("#F6F8FB"));

        TextView title = new TextView(this);
        title.setText("\u5FEB\u6377\u626B\u7801\u4ED8\u6B3E");
        title.setTextColor(Color.parseColor("#192033"));
        title.setTextSize(28);
        title.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        root.addView(title, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        ));

        TextView subtitle = new TextView(this);
        subtitle.setText("\u9009\u62E9\u8981\u6253\u5F00\u7684\u529F\u80FD");
        subtitle.setTextColor(Color.parseColor("#697386"));
        subtitle.setTextSize(16);
        subtitle.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams subtitleParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        subtitleParams.setMargins(0, dp(8), 0, dp(34));
        root.addView(subtitle, subtitleParams);

        root.addView(actionButton("\u5FAE\u4FE1\u626B\u4E00\u626B", "#14B86A", new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openExternalFeature(
                        "\u5FAE\u4FE1\u626B\u4E00\u626B",
                        OpenTarget.url("weixin://dl/scan", WECHAT_PACKAGE),
                        OpenTarget.url("weixin://scanqrcode", WECHAT_PACKAGE),
                        OpenTarget.url("weixin://dl/scan", null),
                        OpenTarget.url("weixin://scanqrcode", null)
                );
            }
        }));

        root.addView(actionButton("\u652F\u4ED8\u5B9D\u626B\u4E00\u626B", "#1677FF", new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openExternalFeature(
                        "\u652F\u4ED8\u5B9D\u626B\u4E00\u626B",
                        OpenTarget.url("alipayqr://platformapi/startapp?saId=10000007", ALIPAY_PACKAGE),
                        OpenTarget.url("alipays://platformapi/startapp?saId=10000007", ALIPAY_PACKAGE),
                        OpenTarget.url("alipayqr://platformapi/startapp?saId=10000007", null),
                        OpenTarget.url("alipays://platformapi/startapp?saId=10000007", null)
                );
            }
        }));

        root.addView(actionButton("\u652F\u4ED8\u5B9D\u4ED8\u6B3E\u7801", "#1677FF", new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openExternalFeature(
                        "\u652F\u4ED8\u5B9D\u4ED8\u6B3E\u7801",
                        OpenTarget.url("alipays://platformapi/startapp?appId=20000056", ALIPAY_PACKAGE),
                        OpenTarget.url("alipayqr://platformapi/startapp?saId=20000056", ALIPAY_PACKAGE),
                        OpenTarget.url("alipay://platformapi/startapp?appId=20000056", ALIPAY_PACKAGE),
                        OpenTarget.url("alipays://platformapi/startapp?appId=20000056", null),
                        OpenTarget.url("alipayqr://platformapi/startapp?saId=20000056", null),
                        OpenTarget.url("alipay://platformapi/startapp?appId=20000056", null)
                );
            }
        }));

        root.addView(actionButton("\u5FAE\u4FE1\u4ED8\u6B3E\u7801", "#FF8A00", new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openExternalFeatureWithSuccessNote(
                        "\u5FAE\u4FE1\u4ED8\u6B3E\u7801",
                        "\u5982\u679C\u5FAE\u4FE1\u672A\u8FDB\u5165\u4ED8\u6B3E\u7801\uFF0C\u8BF4\u660E\u5F53\u524D\u5FAE\u4FE1\u7248\u672C\u5DF2\u9650\u5236\u5916\u90E8\u76F4\u8FBE\u3002",
                        OpenTarget.url("weixin://widget/pay", WECHAT_PACKAGE),
                        OpenTarget.url("weixin://widget/pay", null)
                );
            }
        }));

        TextView note = new TextView(this);
        note.setText("\u9700\u8981\u624B\u673A\u5DF2\u5B89\u88C5\u5E76\u767B\u5F55\u5FAE\u4FE1\u6216\u652F\u4ED8\u5B9D");
        note.setTextColor(Color.parseColor("#8A94A6"));
        note.setTextSize(13);
        note.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams noteParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        noteParams.setMargins(0, dp(20), 0, 0);
        root.addView(note, noteParams);

        scrollView.addView(root, new ScrollView.LayoutParams(
                ScrollView.LayoutParams.MATCH_PARENT,
                ScrollView.LayoutParams.WRAP_CONTENT
        ));
        setContentView(scrollView);
    }

    private TextView actionButton(String text, String color, View.OnClickListener listener) {
        TextView button = new TextView(this);
        button.setText(text);
        button.setTextColor(Color.parseColor(color));
        button.setTextSize(22);
        button.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        button.setGravity(Gravity.CENTER);
        button.setOnClickListener(listener);
        button.setAllCaps(false);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                dp(88)
        );
        params.setMargins(0, 0, 0, dp(16));
        button.setLayoutParams(params);

        GradientDrawable outline = new GradientDrawable();
        outline.setColor(Color.WHITE);
        outline.setCornerRadius(dp(14));
        outline.setStroke(dp(1), Color.parseColor("#DFE7F2"));
        button.setBackground(outline);

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
            button.setElevation(dp(2));
        }

        return button;
    }

    private void openExternalFeature(String featureName, OpenTarget... targets) {
        for (OpenTarget target : targets) {
            if (tryOpen(target)) {
                return;
            }
        }

        new AlertDialog.Builder(this)
                .setTitle("\u65E0\u6CD5\u6253\u5F00")
                .setMessage("\u8BF7\u786E\u8BA4\u624B\u673A\u5DF2\u5B89\u88C5\u5E76\u767B\u5F55\u5BF9\u5E94 App\u3002\u5982\u679C\u5DF2\u5B89\u88C5\uFF0C\u53EF\u80FD\u662F\u5F53\u524D\u7248\u672C\u5DF2\u9650\u5236\u5916\u90E8\u6253\u5F00\u300C" + featureName + "\u300D\u3002")
                .setPositiveButton("\u77E5\u9053\u4E86", null)
                .show();
    }

    private void openExternalFeatureWithSuccessNote(String featureName, String successNote, OpenTarget... targets) {
        for (OpenTarget target : targets) {
            if (tryOpen(target)) {
                Toast.makeText(this, successNote, Toast.LENGTH_LONG).show();
                return;
            }
        }

        new AlertDialog.Builder(this)
                .setTitle("\u65E0\u6CD5\u6253\u5F00")
                .setMessage("\u8BF7\u786E\u8BA4\u624B\u673A\u5DF2\u5B89\u88C5\u5E76\u767B\u5F55\u5BF9\u5E94 App\u3002\u5982\u679C\u5DF2\u5B89\u88C5\uFF0C\u53EF\u80FD\u662F\u5F53\u524D\u7248\u672C\u5DF2\u9650\u5236\u5916\u90E8\u6253\u5F00\u300C" + featureName + "\u300D\u3002")
                .setPositiveButton("\u77E5\u9053\u4E86", null)
                .show();
    }

    private boolean tryOpen(OpenTarget target) {
        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        intent.setData(Uri.parse(target.url));
        if (target.packageName != null) {
            intent.setPackage(target.packageName);
        }

        if (intent.resolveActivity(getPackageManager()) == null) {
            return false;
        }

        try {
            startActivity(intent);
            return true;
        } catch (ActivityNotFoundException | SecurityException | IllegalArgumentException ignored) {
            return false;
        }
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private static class OpenTarget {
        final String url;
        final String packageName;

        private OpenTarget(String url, String packageName) {
            this.url = url;
            this.packageName = packageName;
        }

        static OpenTarget url(String url, String packageName) {
            return new OpenTarget(url, packageName);
        }
    }
}
