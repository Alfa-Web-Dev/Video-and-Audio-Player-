package com.airbnb.lottie.utils;

import com.airbnb.lottie.LottieLogger;

/* JADX INFO: loaded from: classes2.dex */
public class Logger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static LottieLogger f23242a;

    static {
        f23242a = new LogcatLogger();
    }

    public static void a(String r3) {
        f23242a.debug(r3);
    }

    public static void b(String r3, Throwable r4) {
        f23242a.error(r3, r4);
    }

    public static void c(String r3) {
        f23242a.a(r3);
    }

    public static void d(String r3, Throwable r4) {
        f23242a.b(r3, r4);
    }
}
