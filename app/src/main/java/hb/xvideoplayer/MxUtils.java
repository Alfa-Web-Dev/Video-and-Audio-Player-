package hb.xvideoplayer;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.provider.Settings;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.ContextThemeWrapper;
import java.util.Formatter;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
class MxUtils {
    MxUtils() {
    }

    static AppCompatActivity getAppComptActivity(Context r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if ((r3 instanceof AppCompatActivity) == false) goto L10;
        return (AppCompatActivity) r3;
    L10:
        if ((r3 instanceof ContextThemeWrapper) == true) goto L12;
        return null;
    L12:
        return getAppComptActivity(((ContextThemeWrapper) r3).getBaseContext());
    }

    static float getScreenBrightness(Activity r3) {
        return r3.getWindow().getAttributes().screenBrightness;
    }

    static boolean isNetworkConnected(Context r5) {
        ConnectivityManager r6 = (ConnectivityManager) r5.getSystemService("connectivity");
        if (r6 != null) goto L5;
        return false;
    L5:
        NetworkInfo[] r7 = r6.getAllNetworkInfo();
        if (r7 != null) goto L8;
    L16:
        return false;
    L8:
        if (r7.length <= 0) goto L16;
        int r3 = r7.length;
        int r4 = 0;
    L10:
        if (r4 >= r3) goto L16;
        if (r7[r4].getState() == NetworkInfo.State.CONNECTED) goto L13;
        r4 = r4 + 1;
        goto L10
    L13:
        return true;
    }

    static boolean isWifiConnected(Context r3) {
        NetworkInfo r4 = ((ConnectivityManager) r3.getSystemService("connectivity")).getActiveNetworkInfo();
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.getType() != 1) goto L9;
        return true;
    L9:
        return false;
    }

    static Activity scanForActivity(Context r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if ((r3 instanceof Activity) == false) goto L10;
        return (Activity) r3;
    L10:
        if ((r3 instanceof ContextWrapper) == true) goto L12;
        return null;
    L12:
        return scanForActivity(((ContextWrapper) r3).getBaseContext());
    }

    static void setScreenManualMode(Context r3) {
        ContentResolver r4 = r3.getContentResolver();
    L7:
        e = move-exception;
        e.printStackTrace();
        return;
    L4:
        if (Settings.System.getInt(r4, "screen_brightness_mode") != 1) goto L13;
        Settings.System.putInt(r4, "screen_brightness_mode", 0);     // Catch: Settings.SettingNotFoundException -> L7 Exception -> L10
        return;
        goto L14
    L13:
        return;
    }

    static void setWindowBrightness(Activity r5, float r6) {
        WindowManager.LayoutParams r3 = r5.getWindow().getAttributes();
        float r7 = r6 / 255.0f;
        r3.screenBrightness = r7;
        if (r7 <= 1.0f) goto L6;
        r3.screenBrightness = 1.0f;
    L8:
        r5.getWindow().setAttributes(r3);
        return;
    L6:
        if (r7 >= 0.1d) goto L8;
        r3.screenBrightness = 0.1f;
        goto L8
    }

    static String stringForTime(long r4) {
        if (r4 >= 0) goto L5;
        return "00:00";
    L5:
        if (r4 >= 86400000) goto L15;
        long r5 = r4 / 1000;
        int r3 = (int) (r5 / 60);
        int r6 = r3 / 60;
        int r7 = (int) (r5 % 60);
        int r8 = r3 % 60;
        Formatter r9 = new Formatter(new StringBuilder(), Locale.getDefault());
        if (r6 <= 0) goto L12;
        return r9.format("%02d:%02d:%02d", new Object[]{Integer.valueOf(r6), Integer.valueOf(r8), Integer.valueOf(r7)}).toString();
    L12:
        return r9.format("%02d:%02d", new Object[]{Integer.valueOf(r8), Integer.valueOf(r7)}).toString();
    L15:
        return "00:00";
    }
}
