package com.google.android.gms.internal.common;

import cz.msebera.android.httpclient.message.TokenParser;

/* JADX INFO: loaded from: classes3.dex */
final class zzm extends zzl {
    private final char zza;

    zzm(char r3) {
        this.zza = r3;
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
        int r5 = this.zza;
    L3:
        if (r4 >= 4) goto L5;
        r3[5 - r4] = "0123456789ABCDEF".charAt(r5 & 15);
        r5 = r5 >> 4;
        r4 = r4 + 1;
        goto L3
    L5:
        String r6 = String.copyValueOf(r3);
        StringBuilder r7 = new StringBuilder(String.valueOf(r6).length() + 18);
        r7.append("CharMatcher.is('");
        r7.append(r6);
        r7.append("')");
        return r7.toString();
    }

    @Override // com.google.android.gms.internal.common.zzp
    public final boolean zza(char r3) {
        if (r3 != this.zza) goto L6;
        return true;
    L6:
        return false;
    }
}
