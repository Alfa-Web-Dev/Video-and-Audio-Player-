package org.apache.http.client.utils;

import org.apache.http.annotation.Immutable;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class Punycode {
    private static final Idn impl = null;

    static {
        Idn r3 = new JdkIdn();     // Catch: Exception -> L4
    L5:
        impl = r3;
        return;
    L4:
        r3 = new Rfc3492Idn();
        goto L5
    }

    public Punycode() {
    }

    public static String toUnicode(String r3) {
        return impl.toUnicode(r3);
    }
}
