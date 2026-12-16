package com.google.android.datatransport.cct;

/* JADX INFO: loaded from: classes3.dex */
public final class StringMerger {
    static String a(String r3, String r4) {
        int r5 = r3.length() - r4.length();
        if (r5 < 0) goto L16;
        if (r5 > 1) goto L16;
        StringBuilder r6 = new StringBuilder(r3.length() + r4.length());
        int r7 = 0;
    L8:
        if (r7 >= r3.length()) goto L14;
        r6.append(r3.charAt(r7));
        if (r4.length() <= r7) goto L12;
        r6.append(r4.charAt(r7));
    L12:
        r7 = r7 + 1;
        goto L8
    L14:
        return r6.toString();
    L16:
        throw new IllegalArgumentException("Invalid input received");
    }
}
