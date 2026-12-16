package com.malmstein.fenster.controller;

import java.util.Formatter;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class JCUtils {
    public static String a(int r5) {
        if (r5 > 0) goto L4;
        return "00:00";
    L4:
        if (r5 >= 86400000) goto L14;
        int r6 = r5 / 1000;
        int r3 = r6 % 60;
        int r4 = (r6 / 60) % 60;
        int r7 = r6 / 3600;
        Formatter r8 = new Formatter(new StringBuilder(), Locale.getDefault());
        if (r7 <= 0) goto L11;
        return r8.format("%d:%02d:%02d", new Object[]{Integer.valueOf(r7), Integer.valueOf(r4), Integer.valueOf(r3)}).toString();
    L11:
        return r8.format("%02d:%02d", new Object[]{Integer.valueOf(r4), Integer.valueOf(r3)}).toString();
    L14:
        return "00:00";
    }

    public static String b(long r9) {
        if (r9 > 0) goto L5;
        return "00:00";
    L5:
        if (r9 >= 86400000) goto L15;
        long r10 = r9 / 1000;
        long r4 = r10 % 60;
        long r6 = (r10 / 60) % 60;
        long r11 = r10 / 3600;
        Formatter r3 = new Formatter(new StringBuilder(), Locale.getDefault());
        if (r11 <= 0) goto L12;
        return r3.format("%d:%02d:%02d", new Object[]{Long.valueOf(r11), Long.valueOf(r6), Long.valueOf(r4)}).toString();
    L12:
        return r3.format("%02d:%02d", new Object[]{Long.valueOf(r6), Long.valueOf(r4)}).toString();
    L15:
        return "00:00";
    }
}
