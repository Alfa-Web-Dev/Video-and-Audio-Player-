package com.google.api.client.util;

import com.facebook.internal.security.OidcSecurityUtil;
import java.security.PrivateKey;
import java.security.Signature;

/* JADX INFO: loaded from: classes4.dex */
public final class SecurityUtils {
    public static Signature a() {
        return Signature.getInstance("SHA1withRSA");
    }

    public static Signature b() {
        return Signature.getInstance(OidcSecurityUtil.SIGNATURE_ALGORITHM_SHA256);
    }

    public static byte[] c(Signature r3, PrivateKey r4, byte[] r5) {
        r3.initSign(r4);
        r3.update(r5);
        return r3.sign();
    }
}
