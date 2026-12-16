package com.google.android.gms.internal.p000authapi;

import android.util.Base64;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes3.dex */
public final class zbat {
    private static final SecureRandom zba = null;

    static {
        zba = new SecureRandom();
    }

    public static String zba() {
        byte[] r3 = new byte[16];
        zba.nextBytes(r3);
        return Base64.encodeToString(r3, 11);
    }
}
