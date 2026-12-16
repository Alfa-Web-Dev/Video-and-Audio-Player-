package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import androidx.collection.ScatterMapKt;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class MurmurHash3 {
    private MurmurHash3() {
    }

    @KeepForSdk
    public static int murmurhash3_x86_32(@NonNull byte[] r7, int r8, int r9, int r10) {
        int r3 = r8;
    L3:
        int r4 = (r9 & (-4)) + r8;
        if (r3 >= r4) goto L6;
        int r5 = r7[r3] & 255;
        int r6 = (r7[r3 + 1] & 255) << 8;
        int r11 = (((r5 | r6) | ((r7[r3 + 2] & 255) << 16)) | (r7[r3 + 3] << 24)) * ScatterMapKt.MurmurHashC1;
        int r12 = r10 ^ (((r11 >>> 17) | (r11 << 15)) * 461845907);
        r10 = (((r12 >>> 19) | (r12 << 13)) * 5) - 430675100;
        r3 = r3 + 4;
        goto L3
    L6:
        int r13 = r9 & 3;
        int r14 = 0;
        if (r13 != 1) goto L9;
    L15:
        int r15 = ((r7[r4] & 255) | r14) * ScatterMapKt.MurmurHashC1;
        r10 = r10 ^ (((r15 >>> 17) | (r15 << 15)) * 461845907);
    L16:
        int r16 = r10 ^ r9;
        int r17 = (r16 ^ (r16 >>> 16)) * (-2048144789);
        int r18 = (r17 ^ (r17 >>> 13)) * (-1028477387);
        return r18 ^ (r18 >>> 16);
    L9:
        if (r13 != 2) goto L11;
    L14:
        r14 = r14 | ((r7[r4 + 1] & 255) << 8);
        goto L15
    L11:
        if (r13 != 3) goto L16;
        r14 = (r7[r4 + 2] & 255) << 16;
        goto L14
    }
}
