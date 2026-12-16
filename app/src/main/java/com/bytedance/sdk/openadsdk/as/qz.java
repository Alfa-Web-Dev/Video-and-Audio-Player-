package com.bytedance.sdk.openadsdk.as;

import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;

/* JADX INFO: loaded from: classes3.dex */
public final class qz {
    public static final Charset nf = null;
    public static final Charset qam = null;

    static {
        Charset r3 = null;
        Charset r4 = Charset.forName("SJIS");     // Catch: UnsupportedCharsetException -> L5
    L7:
        qam = r4;
        r3 = Charset.forName("GB2312");     // Catch: UnsupportedCharsetException -> L10
    L12:
        nf = r3;
        return;
    L10:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf6w==", "aPo/nA27XNOJRsQ=", "B+0hnA21fZk=", 46);
    L5:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE50Doydf6w==", "aPo/nA27XNOJRsQ=", "B+0hnA21fZk=", 35);
        r4 = null;
        goto L7
    }
}
