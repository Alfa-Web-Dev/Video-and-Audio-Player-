package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class US extends Exception implements InterfaceC1018Jt {
    public static final InterfaceC1017Js<US> A02 = null;
    public static final String A03 = null;
    public static final String A04 = null;
    public static final String A05 = null;
    public static final String A06 = null;
    public static final String A07 = null;
    public final int A00;
    public final long A01;

    static {
        A03 = N1.A0h(0);
        A04 = N1.A0h(1);
        A07 = N1.A0h(2);
        A05 = N1.A0h(3);
        A06 = N1.A0h(4);
        A02 = new UT();
    }

    public US(Bundle r9) {
        this(r9.getString(A07), A09(r9), r9.getInt(A03, 1000), r9.getLong(A04, SystemClock.elapsedRealtime()));
    }

    public US(String r3, Throwable r4, int r5, long r6) {
        super(r3, r4);
        this.A00 = r5;
        this.A01 = r6;
    }

    public static RemoteException A08(String r3) {
        return new RemoteException(r3);
    }

    public static Throwable A09(Bundle r5) {
        String r4 = r5.getString(A05);
        String causeClassName = A06;
        String r3 = r5.getString(causeClassName);
        Throwable r6 = null;
        if (TextUtils.isEmpty(r4) == true) goto L14;
        Class<?> r7 = Class.forName(r4, true, US.class.getClassLoader());     // Catch: Throwable -> L9
        if (Throwable.class.isAssignableFrom(r7) == false) goto L7;
        r6 = A0A(r7, r3);     // Catch: Throwable -> L9
    L7:
        if (r6 == null) goto L11;
        return r6;
    L11:
        return A08(r3);
    L9:
        if (r6 == null) goto L11;
        return r6;
    L14:
        return null;
    }

    public static Throwable A0A(Class<?> clazz, String r5) throws Exception {
        return (Throwable) clazz.getConstructor(new Class[]{String.class}).newInstance(new Object[]{r5});
    }
}
