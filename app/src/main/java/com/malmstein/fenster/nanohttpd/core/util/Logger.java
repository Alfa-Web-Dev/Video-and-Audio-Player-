package com.malmstein.fenster.nanohttpd.core.util;

import android.util.Log;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes5.dex */
public class Logger {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f50740b = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f50741a;

    static {
    }

    private Logger(String r3) {
        this.f50741a = r3;
    }

    public static Logger a(String r3) {
        return new Logger(r3);
    }

    private int b(Level r3) {
        int r4 = r3.intValue();
        if (r4 != Level.INFO.intValue()) goto L7;
        return 4;
    L7:
        if (r4 != Level.WARNING.intValue()) goto L11;
        return 5;
    L11:
        if (r4 != Level.SEVERE.intValue()) goto L15;
        return 6;
    L15:
        if (r4 != Level.CONFIG.intValue()) goto L19;
        return 3;
    L19:
        if (r4 != Level.ALL.intValue()) goto L21;
        return 2;
    L21:
        if (r4 != Level.FINEST.intValue()) goto L23;
        return 2;
    L23:
        if (r4 == Level.FINER.intValue()) goto L29;
        Level.FINE.intValue();
        return 2;
    L29:
        return 2;
    }

    public void c(Level r3, String r4) {
        if (f50740b == false) goto L5;
        return;
    L5:
        Log.println(b(r3), this.f50741a, r4);
    }

    public void d(Level r3, String r4, Throwable r5) {
        if (f50740b == false) goto L5;
        return;
    L5:
        Log.println(b(r3), this.f50741a, r4 + "\n" + Log.getStackTraceString(r5));
    }
}
