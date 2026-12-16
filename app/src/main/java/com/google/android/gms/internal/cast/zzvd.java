package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: classes3.dex */
final class zzvd extends zzvc {
    zzvd() {
    }

    @Override // com.google.android.gms.internal.cast.zzvc
    final int zza(int r8, byte[] r9, int r10, int r11) {
        int r12 = 0;
    L3:
        if (r12 >= r11) goto L7;
        if (r9[r12] < 0) goto L7;
        r12 = r12 + 1;
    L7:
        if (r12 < r11) goto L9;
        return 0;
    L9:
        if (r12 >= r11) goto L10;
        int r3 = r12 + 1;
        byte r4 = r9[r12];
        if (r4 < 0) goto L14;
        r12 = r3;
        goto L9
    L14:
        if (r4 < (-32)) goto L15;
        if (r4 < (-16)) goto L25;
        if (r3 >= (r11 - 2)) goto L46;
        int r5 = r12 + 2;
        byte r6 = r9[r3];
        if (r6 > (-65)) goto L55;
        if ((((r4 << 28) + (r6 + 112)) >> 30) != 0) goto L55;
        int r7 = r12 + 3;
        if (r9[r5] > (-65)) goto L55;
        r12 = r12 + 4;
        if (r9[r7] <= (-65)) goto L9;
    L55:
        return -1;
    L46:
        return zzvf.zza(r9, r3, r11);
    L25:
        if (r3 >= (r11 - 1)) goto L27;
        int r13 = r12 + 2;
        byte r14 = r9[r3];
        if (r14 > (-65)) goto L42;
        if (r4 != (-32)) goto L36;
        if (r14 >= (-96)) goto L36;
        return -1;
    L36:
        if (r4 != (-19)) goto L40;
        if (r14 < (-96)) goto L40;
        return -1;
    L40:
        r12 = r12 + 3;
        if (r9[r13] <= (-65)) goto L9;
    L42:
        return -1;
    L27:
        return zzvf.zza(r9, r3, r11);
    L15:
        if (r3 >= r11) goto L21;
        if (r4 < (-62)) goto L20;
        r12 = r12 + 2;
        if (r9[r3] <= (-65)) goto L9;
    L20:
        return -1;
    L21:
        return r4;
    L10:
        return 0;
    }
}
