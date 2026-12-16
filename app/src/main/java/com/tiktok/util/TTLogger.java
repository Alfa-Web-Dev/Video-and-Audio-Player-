package com.tiktok.util;

import android.util.Log;
import com.tiktok.TikTokBusinessSdk;

/* JADX INFO: loaded from: classes6.dex */
public class TTLogger {
    public final TikTokBusinessSdk.LogLevel logLevel;
    private final String tag;

    public TTLogger(String r3, TikTokBusinessSdk.LogLevel r4) {
        this.tag = wrapTag(r3);
        this.logLevel = r4;
    }

    private String resolvedStr(String r3, Object... r4) {
        if (r3 != null) goto L6;
        return "null";
    L6:
        if (r4.length != 0) goto L9;
        return r3;
    L9:
        return String.format(r3, r4);
    }

    private boolean shouldLog(TikTokBusinessSdk.LogLevel r3) {
        if (this.logLevel.ordinal() < r3.ordinal()) goto L6;
        return true;
    L6:
        return false;
    }

    private String wrapTag(String r3) {
        StringBuilder r4 = new StringBuilder();
        r4.append("TTSDK-");
        if (r3 != null) goto L5;
        r3 = "";
    L5:
        r4.append(r3);
        return r4.toString();
    }

    public void debug(String r4, Object... r5) {
        if (shouldLog(TikTokBusinessSdk.LogLevel.DEBUG) == false) goto L10;
        String r6 = resolvedStr(r4, r5);
        if (r6.length() <= 1000) goto L8;
        Log.d(this.tag, r6.substring(0, 1000));
        debug(r6.substring(1000), new Object[0]);
        return;
    L8:
        Log.d(this.tag, r6);
        return;
    }

    public void error(Throwable r3, String r4, Object... r5) {
        if (shouldLog(TikTokBusinessSdk.LogLevel.INFO) == false) goto L6;
        Log.e(this.tag, resolvedStr(r4, r5), r3);
        return;
    }

    public void info(String r4, Object... r5) {
        if (shouldLog(TikTokBusinessSdk.LogLevel.INFO) == false) goto L10;
        String r6 = resolvedStr(r4, r5);
        if (r6.length() <= 1000) goto L8;
        Log.i(this.tag, r6.substring(0, 1000));
        info(r6.substring(1000), new Object[0]);
        return;
    L8:
        Log.i(this.tag, r6);
        return;
    }

    public void warn(String r3, Object... r4) {
        if (shouldLog(TikTokBusinessSdk.LogLevel.WARN) == false) goto L6;
        Log.w(this.tag, resolvedStr(r3, r4));
        return;
    }
}
