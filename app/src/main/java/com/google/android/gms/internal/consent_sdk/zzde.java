package com.google.android.gms.internal.consent_sdk;

import cz.msebera.android.httpclient.message.TokenParser;

/* JADX INFO: loaded from: classes3.dex */
final class zzde extends zzdd {
    zzde(char r3) {
    }

    public final String toString() {
        char[] r3 = new char[6];
        int r4 = 0;
        r3[0] = TokenParser.ESCAPE;
        r3[1] = 'u';
        r3[2] = 0;
        r3[3] = 0;
        r3[4] = 0;
        r3[5] = 0;
        int r5 = 44;
    L3:
        if (r4 >= 4) goto L6;
        r3[5 - r4] = "0123456789ABCDEF".charAt(r5 & 15);
        r5 = r5 >> 4;
        r4 = r4 + 1;
        goto L3
    L6:
        return "CharMatcher.is('" + String.copyValueOf(r3) + "')";
    }
}
