package com.google.firebase;

import android.os.SystemClock;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class StartupTime {
    public StartupTime() {
    }

    public static StartupTime a(long r7, long r9, long r11) {
        return new AutoValue_StartupTime(r7, r9, r11);
    }

    public static StartupTime e() {
        return a(System.currentTimeMillis(), SystemClock.elapsedRealtime(), SystemClock.uptimeMillis());
    }

    public abstract long b();

    public abstract long c();

    public abstract long d();
}
