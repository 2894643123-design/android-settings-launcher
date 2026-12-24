package dev.bobotea.os6settings;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.provider.Settings;
import android.widget.TextView;
public final class MainActivity extends Activity {
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        if (SettingsLaunch.tryOpen(() -> startActivity(new Intent(Settings.ACTION_SETTINGS)))) {
            finish();
        } else {
            TextView text = new TextView(this);
            text.setText("无法打开 Android 原生系统设置。当前系统未提供或禁止该标准设置入口。");
            text.setTextSize(18);
            text.setPadding(24,24,24,24);
            setContentView(text);
        }
    }
}