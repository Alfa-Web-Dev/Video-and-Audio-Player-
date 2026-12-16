package com.google.firebase.database.core.utilities;

import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
public class PushIdGenerator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Random f43504a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static long f43505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f43506c = null;

    static {
        f43504a = new Random();
        f43505b = 0;
        f43506c = new int[12];
    }

    public static synchronized String a(long r13) {
        monitor-enter(PushIdGenerator.class);
        boolean r3 = false;
        if (r13 != f43505b) goto L7;
        boolean r4 = true;
    L8:
        f43505b = r13;     // Catch: Throwable -> L11
        char[] r5 = new char[8];     // Catch: Throwable -> L11
        StringBuilder r6 = new StringBuilder(20);     // Catch: Throwable -> L11
        int r7 = 7;
    L9:
        if (r7 < 0) goto L14;
        r5[r7] = "-0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ_abcdefghijklmnopqrstuvwxyz".charAt((int) (r13 % 64));     // Catch: Throwable -> L11
        r13 = r13 / 64;     // Catch: Throwable -> L11
        r7 = r7 - 1;     // Catch: Throwable -> L11
        goto L9
    L14:
        if (r13 != 0) goto L16;
        boolean r14 = true;
    L17:
        Utilities.f(r14);     // Catch: Throwable -> L11
        r6.append(r5);     // Catch: Throwable -> L11
        if (r4 == true) goto L22;
        int r15 = 0;
    L20:
        if (r15 >= 12) goto L23;
        f43506c[r15] = f43504a.nextInt(64);     // Catch: Throwable -> L11
        r15 = r15 + 1;     // Catch: Throwable -> L11
    L23:
        int r16 = 0;
    L24:
        if (r16 >= 12) goto L27;
        r6.append("-0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ_abcdefghijklmnopqrstuvwxyz".charAt(f43506c[r16]));     // Catch: Throwable -> L11
        r16 = r16 + 1;     // Catch: Throwable -> L11
        goto L24
    L27:
        if (r6.length() != 20) goto L29;
        r3 = true;
    L29:
        Utilities.f(r3);     // Catch: Throwable -> L11
        String r17 = r6.toString();     // Catch: Throwable -> L11
        monitor-exit(PushIdGenerator.class);
        return r17;
    L22:
        b();     // Catch: Throwable -> L11
        goto L23
    L16:
        r14 = false;
        goto L17
    L7:
        r4 = false;
    L11:
        th = move-exception;
        throw th;
    }

    private static void b() {
        int r3 = 11;
    L3:
        if (r3 < 0) goto L9;
        int[] r4 = f43506c;
        int r5 = r4[r3];
        if (r5 != 63) goto L6;
        r4[r3] = 0;
        r3 = r3 - 1;
        goto L3
    L6:
        r4[r3] = r5 + 1;
        return;
    }
}
