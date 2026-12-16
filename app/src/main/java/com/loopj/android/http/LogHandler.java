package com.loopj.android.http;

import android.annotation.TargetApi;
import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public class LogHandler implements LogInterface {
    boolean mLoggingEnabled;
    int mLoggingLevel;

    public LogHandler() {
        this.mLoggingEnabled = true;
        this.mLoggingLevel = 2;
    }

    @TargetApi(8)
    private void checkedWtf(String r3, String r4, Throwable r5) {
        Log.wtf(r3, r4, r5);
    }

    @Override // com.loopj.android.http.LogInterface
    public void d(String r3, String r4) {
        log(2, r3, r4);
    }

    @Override // com.loopj.android.http.LogInterface
    public void e(String r3, String r4) {
        log(6, r3, r4);
    }

    @Override // com.loopj.android.http.LogInterface
    public int getLoggingLevel() {
        return this.mLoggingLevel;
    }

    @Override // com.loopj.android.http.LogInterface
    public void i(String r3, String r4) {
        log(4, r3, r4);
    }

    @Override // com.loopj.android.http.LogInterface
    public boolean isLoggingEnabled() {
        return this.mLoggingEnabled;
    }

    public void log(int r3, String r4, String r5) {
        logWithThrowable(r3, r4, r5, null);
    }

    public void logWithThrowable(int r3, String r4, String r5, Throwable r6) {
        if (isLoggingEnabled() == true) goto L5;
        return;
    L5:
        if (shouldLog(r3) == true) goto L7;
        return;
    L7:
        if (r3 != 2) goto L9;
        Log.v(r4, r5, r6);
        return;
    L9:
        if (r3 != 3) goto L11;
        Log.d(r4, r5, r6);
        return;
    L11:
        if (r3 != 4) goto L13;
        Log.i(r4, r5, r6);
        return;
    L13:
        if (r3 != 5) goto L15;
        Log.w(r4, r5, r6);
        return;
    L15:
        if (r3 != 6) goto L17;
        Log.e(r4, r5, r6);
        return;
    L17:
        if (r3 == 8) goto L20;
        return;
    L20:
        if (Integer.valueOf(Build.VERSION.SDK).intValue() <= 8) goto L23;
        checkedWtf(r4, r5, r6);
        return;
    L23:
        Log.e(r4, r5, r6);
    }

    @Override // com.loopj.android.http.LogInterface
    public void setLoggingEnabled(boolean r3) {
        this.mLoggingEnabled = r3;
    }

    @Override // com.loopj.android.http.LogInterface
    public void setLoggingLevel(int r3) {
        this.mLoggingLevel = r3;
    }

    @Override // com.loopj.android.http.LogInterface
    public boolean shouldLog(int r3) {
        if (r3 < this.mLoggingLevel) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.loopj.android.http.LogInterface
    public void v(String r3, String r4) {
        log(2, r3, r4);
    }

    @Override // com.loopj.android.http.LogInterface
    public void w(String r3, String r4) {
        log(5, r3, r4);
    }

    @Override // com.loopj.android.http.LogInterface
    public void wtf(String r3, String r4) {
        log(8, r3, r4);
    }

    @Override // com.loopj.android.http.LogInterface
    public void d(String r3, String r4, Throwable r5) {
        logWithThrowable(3, r3, r4, r5);
    }

    @Override // com.loopj.android.http.LogInterface
    public void e(String r3, String r4, Throwable r5) {
        logWithThrowable(6, r3, r4, r5);
    }

    @Override // com.loopj.android.http.LogInterface
    public void i(String r3, String r4, Throwable r5) {
        logWithThrowable(4, r3, r4, r5);
    }

    @Override // com.loopj.android.http.LogInterface
    public void v(String r3, String r4, Throwable r5) {
        logWithThrowable(2, r3, r4, r5);
    }

    @Override // com.loopj.android.http.LogInterface
    public void w(String r3, String r4, Throwable r5) {
        logWithThrowable(5, r3, r4, r5);
    }

    @Override // com.loopj.android.http.LogInterface
    public void wtf(String r3, String r4, Throwable r5) {
        logWithThrowable(8, r3, r4, r5);
    }
}
