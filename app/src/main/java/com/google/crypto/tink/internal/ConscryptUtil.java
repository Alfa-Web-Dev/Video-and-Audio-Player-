package com.google.crypto.tink.internal;

import java.security.Provider;
import java.security.Security;

/* JADX INFO: loaded from: classes4.dex */
public final class ConscryptUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f39061a = null;

    static {
        f39061a = new String[]{"AndroidOpenSSL", "GmsCore_OpenSSL", "Conscrypt"};
    }

    public static Provider a() {
        String[] r3 = f39061a;
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L8;
        Provider r6 = Security.getProvider(r3[r5]);
        if (r6 != null) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        return r6;
    L8:
        return null;
    }

    public static Provider b() {
        return (Provider) Class.forName("org.conscrypt.Conscrypt").getMethod("newProvider", null).invoke(null, null);
    L5:
        return null;
    }
}
