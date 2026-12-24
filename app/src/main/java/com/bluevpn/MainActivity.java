package com.bluevpn;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public final class MainActivity extends Activity {
    private static final int BACKGROUND = Color.rgb(8, 17, 31);
    private static final int SURFACE = Color.rgb(17, 30, 48);
    private static final int MUTED = Color.rgb(151, 170, 191);
    private static final int WHITE = Color.rgb(239, 247, 250);
    private static final int MINT = Color.rgb(83, 224, 192);

    private TextView locationValue;
    private String selectedLocation = "Choose a location";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(BACKGROUND);
        getWindow().setNavigationBarColor(BACKGROUND);
        setContentView(createScreen());
    }

    private View createScreen() {
        ScrollView scrollView = new ScrollView(this);
        scrollView.setFillViewport(true);
        scrollView.setFitsSystemWindows(true);
        scrollView.setBackgroundColor(BACKGROUND);

        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(24), dp(22), dp(24), dp(28));
        scrollView.addView(page);

        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);
        TextView logo = text("BLUE", 22, WHITE, true);
        TextView logoTag = text("  VPN", 14, MINT, true);
        LinearLayout brand = new LinearLayout(this);
        brand.setGravity(Gravity.CENTER_VERTICAL);
        brand.addView(logo);
        brand.addView(logoTag);
        header.addView(brand, new LinearLayout.LayoutParams(0, dp(40), 1));
        TextView beta = text("PREVIEW", 11, MINT, true);
        beta.setPadding(dp(12), dp(8), dp(12), dp(8));
        beta.setBackground(rounded(SURFACE, 24));
        header.addView(beta);
        page.addView(header);

        TextView greeting = text("Your privacy,\nyour way.", 30, WHITE, true);
        greeting.setLineSpacing(dp(2), 1f);
        LinearLayout.LayoutParams greetingParams = params(-1, -2);
        greetingParams.topMargin = dp(38);
        page.addView(greeting, greetingParams);

        TextView subtitle = text("A calmer way to stay protected online.", 15, MUTED, false);
        LinearLayout.LayoutParams subtitleParams = params(-1, -2);
        subtitleParams.topMargin = dp(9);
        page.addView(subtitle, subtitleParams);

        LinearLayout statusCard = new LinearLayout(this);
        statusCard.setOrientation(LinearLayout.VERTICAL);
        statusCard.setGravity(Gravity.CENTER);
        statusCard.setPadding(dp(20), dp(24), dp(20), dp(24));
        statusCard.setBackground(rounded(SURFACE, 22));
        LinearLayout.LayoutParams statusParams = params(-1, -2);
        statusParams.topMargin = dp(30);
        page.addView(statusCard, statusParams);

        TextView statusDot = text("●  DISCONNECTED", 12, MUTED, true);
        statusCard.addView(statusDot);

        TextView shield = text("VPN", 29, MINT, true);
        shield.setGravity(Gravity.CENTER);
        shield.setBackground(rounded(Color.rgb(25, 55, 69), 80));
        LinearLayout.LayoutParams shieldParams = new LinearLayout.LayoutParams(dp(112), dp(112));
        shieldParams.topMargin = dp(22);
        statusCard.addView(shield, shieldParams);

        TextView statusTitle = text("You’re not connected", 20, WHITE, true);
        LinearLayout.LayoutParams statusTitleParams = params(-2, -2);
        statusTitleParams.topMargin = dp(18);
        statusCard.addView(statusTitle, statusTitleParams);

        TextView statusDescription = text(
                "Choose a server to get started. VPN connections will be available when the service is configured.",
                14, MUTED, false);
        statusDescription.setGravity(Gravity.CENTER);
        statusDescription.setLineSpacing(dp(3), 1f);
        LinearLayout.LayoutParams descriptionParams = params(-1, -2);
        descriptionParams.topMargin = dp(8);
        statusCard.addView(statusDescription, descriptionParams);

        Button connectButton = new Button(this);
        connectButton.setText("Connect");
        connectButton.setTextColor(BACKGROUND);
        connectButton.setTextSize(16);
        connectButton.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        connectButton.setAllCaps(false);
        connectButton.setBackground(rounded(MINT, 14));
        LinearLayout.LayoutParams connectParams = params(-1, 54);
        connectParams.topMargin = dp(20);
        statusCard.addView(connectButton, connectParams);
        connectButton.setOnClickListener(view -> showNotConfigured());

        TextView serverHeading = text("VPN LOCATION", 12, MUTED, true);
        LinearLayout.LayoutParams headingParams = params(-1, -2);
        headingParams.topMargin = dp(28);
        page.addView(serverHeading, headingParams);

        LinearLayout locationCard = new LinearLayout(this);
        locationCard.setGravity(Gravity.CENTER_VERTICAL);
        locationCard.setPadding(dp(16), dp(15), dp(16), dp(15));
        locationCard.setBackground(rounded(SURFACE, 18));
        LinearLayout.LayoutParams locationParams = params(-1, 78);
        locationParams.topMargin = dp(10);
        page.addView(locationCard, locationParams);

        TextView locationIcon = text("◎", 25, MINT, true);
        locationIcon.setGravity(Gravity.CENTER);
        locationCard.addView(locationIcon, new LinearLayout.LayoutParams(dp(42), -1));

        LinearLayout locationLabels = new LinearLayout(this);
        locationLabels.setOrientation(LinearLayout.VERTICAL);
        locationLabels.setPadding(dp(10), 0, 0, 0);
        locationLabels.addView(text("Server location", 12, MUTED, false));
        locationValue = text(selectedLocation, 16, WHITE, true);
        LinearLayout.LayoutParams valueParams = params(-1, -2);
        valueParams.topMargin = dp(4);
        locationLabels.addView(locationValue, valueParams);
        locationCard.addView(locationLabels, new LinearLayout.LayoutParams(0, -2, 1));

        TextView arrow = text("›", 28, MUTED, false);
        locationCard.addView(arrow);
        locationCard.setClickable(true);
        locationCard.setFocusable(true);
        locationCard.setOnClickListener(view -> showLocations());

        TextView settingsCard = text("Settings and app info     >", 15, WHITE, true);
        settingsCard.setPadding(dp(18), dp(18), dp(18), dp(18));
        settingsCard.setBackground(rounded(SURFACE, 18));
        settingsCard.setClickable(true);
        settingsCard.setFocusable(true);
        LinearLayout.LayoutParams settingsParams = params(-1, -2);
        settingsParams.topMargin = dp(12);
        page.addView(settingsCard, settingsParams);
        settingsCard.setOnClickListener(view -> showSettings());

        TextView notice = text(
                "Preview build - Server endpoints and the secure VPN tunnel are not configured.",
                12, MUTED, false);
        notice.setGravity(Gravity.CENTER);
        notice.setLineSpacing(dp(2), 1f);
        LinearLayout.LayoutParams noticeParams = params(-1, -2);
        noticeParams.topMargin = dp(18);
        page.addView(notice, noticeParams);

        return scrollView;
    }

    private void showLocations() {
        String[] locations = {"Amsterdam", "Frankfurt", "London", "New York", "Singapore"};
        new AlertDialog.Builder(this)
                .setTitle("Choose a location")
                .setItems(locations, (dialog, index) -> {
                    selectedLocation = locations[index];
                    locationValue.setText(selectedLocation);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showNotConfigured() {
        new AlertDialog.Builder(this)
                .setTitle("VPN not configured")
                .setMessage("This preview does not have a VPN tunnel or server endpoints yet. No connection was started.")
                .setPositiveButton("Got it", null)
                .show();
    }

    private void showSettings() {
        new AlertDialog.Builder(this)
                .setTitle("Settings and app info")
                .setMessage("VPN service: Not configured\nAuto-connect: Unavailable in preview\nApp version: 1.0.0")
                .setPositiveButton("Close", null)
                .show();
    }

    private TextView text(String value, int sizeSp, int color, boolean bold) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(sizeSp);
        view.setTextColor(color);
        if (bold) {
            view.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        }
        return view;
    }

    private GradientDrawable rounded(int color, int radiusDp) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(dp(radiusDp));
        return drawable;
    }

    private LinearLayout.LayoutParams params(int width, int height) {
        return new LinearLayout.LayoutParams(width < 0 ? width : dp(width), height < 0 ? height : dp(height));
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
