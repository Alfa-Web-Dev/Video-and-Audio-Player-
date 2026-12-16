package com.airbnb.lottie.parser.moshi;

/* JADX INFO: loaded from: classes2.dex */
final class JsonScope {
    static String a(int r4, int[] r5, String[] r6, int[] r7) {
        StringBuilder r3 = new StringBuilder();
        r3.append('$');
        int r8 = 0;
    L3:
        if (r8 >= r4) goto L21;
        int r9 = r5[r8];
        if (r9 != 1) goto L7;
    L18:
        r3.append('[');
        r3.append(r7[r8]);
        r3.append(']');
    L19:
        r8 = r8 + 1;
        goto L3
    L7:
        if (r9 == 2) goto L18;
        if (r9 != 3) goto L11;
    L15:
        r3.append('.');
        String r10 = r6[r8];
        if (r10 == null) goto L19;
        r3.append(r10);
        goto L19
    L11:
        if (r9 == 4) goto L15;
        if (r9 == 5) goto L15;
    L21:
        return r3.toString();
    }
}
