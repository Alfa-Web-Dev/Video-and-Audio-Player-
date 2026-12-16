package com.airbnb.lottie.utils;

import android.util.Log;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieLogger;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class LogcatLogger implements LottieLogger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set f23241a = null;

    static {
        f23241a = new HashSet();
    }

    public LogcatLogger() {
    }

    @Override // com.airbnb.lottie.LottieLogger
    public void a(String r3) {
        b(r3, null);
    }

    @Override // com.airbnb.lottie.LottieLogger
    public void b(String r3, Throwable r4) {
        Set r5 = f23241a;
        if (r5.contains(r3) == false) goto L5;
        return;
    L5:
        Log.w("LOTTIE", r3, r4);
        r5.add(r3);
    }

    public void c(String r3, Throwable r4) {
        if (L.f22370a == false) goto L6;
        Log.d("LOTTIE", r3, r4);
        return;
    }

    @Override // com.airbnb.lottie.LottieLogger
    public void debug(String r3) {
        c(r3, null);
    }

    @Override // com.airbnb.lottie.LottieLogger
    public void error(String r3, Throwable r4) {
        if (L.f22370a == false) goto L6;
        Log.d("LOTTIE", r3, r4);
        return;
    }
}
