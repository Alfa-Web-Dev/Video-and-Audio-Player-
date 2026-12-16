package cz.msebera.android.httpclient.client.utils;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
@Deprecated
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
