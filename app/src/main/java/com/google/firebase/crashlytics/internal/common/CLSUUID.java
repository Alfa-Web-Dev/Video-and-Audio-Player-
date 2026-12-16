package com.google.firebase.crashlytics.internal.common;

import android.os.Process;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
class CLSUUID {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f42031b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicLong f42032c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42033a;

    static {
        f42031b = CommonUtils.A(UUID.randomUUID().toString() + System.currentTimeMillis());
        f42032c = new AtomicLong(0);
    }

    CLSUUID() {
        byte[] r3 = new byte[10];
        f(r3);
        e(r3);
        d(r3);
        String r4 = CommonUtils.u(r3);
        Locale r5 = Locale.US;
        this.f42033a = String.format(r5, "%s%s%s%s", new Object[]{r4.substring(0, 12), r4.substring(12, 16), r4.subSequence(16, 20), f42031b.substring(0, 12)}).toUpperCase(r5);
    }

    private static byte[] a(long r3) {
        ByteBuffer r4 = ByteBuffer.allocate(4);
        r4.putInt((int) r3);
        r4.order(ByteOrder.BIG_ENDIAN);
        r4.position(0);
        return r4.array();
    }

    private static byte[] b(long r3) {
        ByteBuffer r4 = ByteBuffer.allocate(2);
        r4.putShort((short) r3);
        r4.order(ByteOrder.BIG_ENDIAN);
        r4.position(0);
        return r4.array();
    }

    private void d(byte[] r4) {
        byte[] r3 = b(Integer.valueOf(Process.myPid()).shortValue());
        r4[8] = r3[0];
        r4[9] = r3[1];
    }

    private void e(byte[] r4) {
        byte[] r3 = b(f42032c.incrementAndGet());
        r4[6] = r3[0];
        r4[7] = r3[1];
    }

    private void f(byte[] r8) {
        long r3 = new Date().getTime();
        long r4 = r3 / 1000;
        byte[] r5 = a(r4);
        r8[0] = r5[0];
        r8[1] = r5[1];
        r8[2] = r5[2];
        r8[3] = r5[3];
        byte[] r6 = b(r3 % 1000);
        r8[4] = r6[0];
        r8[5] = r6[1];
    }

    public String c() {
        return this.f42033a;
    }

    public String toString() {
        return this.f42033a;
    }
}
