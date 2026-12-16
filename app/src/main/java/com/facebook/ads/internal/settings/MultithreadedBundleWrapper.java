package com.facebook.ads.internal.settings;

import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.infer.annotation.Nullsafe;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public class MultithreadedBundleWrapper {
    private final Bundle mBundle;

    public MultithreadedBundleWrapper() {
        this.mBundle = new Bundle();
    }

    public synchronized boolean getBoolean(String r3) {
        monitor-enter(this);
        boolean r4 = this.mBundle.getBoolean(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    public synchronized Integer getInteger(String r3) {
        monitor-enter(this);
    L7:
        th = move-exception;
        throw th;
    L4:
        if (this.mBundle.containsKey(r3) == false) goto L9;
        Integer r4 = Integer.valueOf(this.mBundle.getInt(r3));     // Catch: Throwable -> L7
    L10:
        monitor-exit(this);
        return r4;
    L9:
        r4 = null;
        goto L10
    }

    @Nullable
    public synchronized Serializable getSerializable(String r3) {
        monitor-enter(this);
        Serializable r4 = this.mBundle.getSerializable(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    public synchronized String getString(String r3, @Nullable String r4) {
        monitor-enter(this);
        String r5 = this.mBundle.getString(r3, r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r5;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    public synchronized String[] getStringArray(String r3) {
        monitor-enter(this);
        String[] r4 = this.mBundle.getStringArray(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    public synchronized ArrayList<String> getStringArrayList(String r3) {
        monitor-enter(this);
        ArrayList<String> r4 = this.mBundle.getStringArrayList(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void putBoolean(String r3, boolean r4) {
        monitor-enter(this);
        this.mBundle.putBoolean(r3, r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void putInteger(String r3, @Nullable Integer r4) {
        monitor-enter(this);
        if (r4 == null) goto L7;
        this.mBundle.putInt(r3, r4.intValue());     // Catch: Throwable -> L5
    L8:
        monitor-exit(this);
        return;
    L7:
        this.mBundle.remove(r3);     // Catch: Throwable -> L5
    L5:
        th = move-exception;
        throw th;
    }

    public synchronized void putSerializable(String r3, Serializable r4) {
        monitor-enter(this);
        this.mBundle.putSerializable(r3, r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void putString(String r3, @Nullable String r4) {
        monitor-enter(this);
        this.mBundle.putString(r3, r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void putStringArray(String r3, String[] r4) {
        monitor-enter(this);
        this.mBundle.putStringArray(r3, r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void putStringArrayList(String r3, ArrayList<String> r4) {
        monitor-enter(this);
        this.mBundle.putStringArrayList(r3, r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void reset(Bundle r3) {
        monitor-enter(this);
        this.mBundle.clear();     // Catch: Throwable -> L6
        this.mBundle.putAll(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public Bundle toBundle() {
        return new Bundle(this.mBundle);
    }

    public synchronized boolean getBoolean(String r3, boolean r4) {
        monitor-enter(this);
        boolean r5 = this.mBundle.getBoolean(r3, r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r5;
    L6:
        th = move-exception;
        throw th;
    }
}
