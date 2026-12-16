package com.google.crypto.tink.internal;

import java.security.Provider;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes4.dex */
public final class Random {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f39192a = null;

    static {
        f39192a = new AnonymousClass1();
    }

    static /* bridge */ /* synthetic */ SecureRandom a() {
        return c();
    }

    private static SecureRandom b() {
        Provider r3 = ConscryptUtil.a();
        if (r3 != null) goto L14;
    L6:
        Provider r4 = ConscryptUtil.b();
        if (r4 == null) goto L11;
        return SecureRandom.getInstance("SHA1PRNG", r4);
    L11:
        return new SecureRandom();
    L14:
        return SecureRandom.getInstance("SHA1PRNG", r3);
    }

    private static SecureRandom c() {
        SecureRandom r3 = b();
        r3.nextLong();
        return r3;
    }

    public static byte[] d(int r3) {
        byte[] r4 = new byte[r3];
        ((SecureRandom) f39192a.get()).nextBytes(r4);
        return r4;
    }
}
