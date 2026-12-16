package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes3.dex */
final class zzhm extends zzhl {
    zzhm() {
    }

    @Override // com.google.android.gms.internal.auth.zzhl
    final int zza(int r8, byte[] r9, int r10, int r11) {
    L2:
        if (r10 >= r11) goto L7;
        if (r9[r10] < 0) goto L7;
        r10 = r10 + 1;
    L7:
        if (r10 < r11) goto L9;
        return 0;
    L9:
        if (r10 >= r11) goto L10;
        int r3 = r10 + 1;
        byte r4 = r9[r10];
        if (r4 < 0) goto L14;
        r10 = r3;
        goto L9
    L14:
        if (r4 < (-32)) goto L15;
        if (r4 < (-16)) goto L25;
        if (r3 >= (r11 - 2)) goto L46;
        int r5 = r10 + 2;
        byte r6 = r9[r3];
        if (r6 > (-65)) goto L55;
        if ((((r4 << 28) + (r6 + 112)) >> 30) != 0) goto L55;
        int r7 = r10 + 3;
        if (r9[r5] > (-65)) goto L55;
        r10 = r10 + 4;
        if (r9[r7] <= (-65)) goto L9;
    L55:
        return -1;
    L46:
        return zzhn.zza(r9, r3, r11);
    L25:
        if (r3 >= (r11 - 1)) goto L27;
        int r12 = r10 + 2;
        byte r13 = r9[r3];
        if (r13 > (-65)) goto L42;
        if (r4 != (-32)) goto L36;
        if (r13 >= (-96)) goto L36;
        return -1;
    L36:
        if (r4 != (-19)) goto L40;
        if (r13 < (-96)) goto L40;
        return -1;
    L40:
        r10 = r10 + 3;
        if (r9[r12] <= (-65)) goto L9;
    L42:
        return -1;
    L27:
        return zzhn.zza(r9, r3, r11);
    L15:
        if (r3 >= r11) goto L16;
        if (r4 < (-62)) goto L21;
        r10 = r10 + 2;
        if (r9[r3] <= (-65)) goto L9;
    L21:
        return -1;
    L16:
        return r4;
    L10:
        return 0;
    }
}
