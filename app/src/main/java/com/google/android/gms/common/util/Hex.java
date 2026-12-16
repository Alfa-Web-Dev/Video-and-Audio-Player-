package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
@KeepForSdk
public class Hex {
    private static final char[] zza = null;
    private static final char[] zzb = null;

    static {
        zza = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        zzb = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    }

    public Hex() {
    }

    @NonNull
    @KeepForSdk
    public static String bytesToStringLowercase(@NonNull byte[] r7) {
        int r3 = r7.length;
        char[] r4 = new char[r3 + r3];
        int r5 = 0;
        int r6 = 0;
    L4:
        if (r5 >= r7.length) goto L7;
        byte r8 = r7[r5];
        int r9 = r8 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        char[] r10 = zzb;
        r4[r6] = r10[r9 >>> 4];
        r4[r6 + 1] = r10[r8 & 15];
        r6 = r6 + 2;
        r5 = r5 + 1;
        goto L4
    L7:
        return new String(r4);
    }

    @NonNull
    @KeepForSdk
    public static String bytesToStringUppercase(@NonNull byte[] r3) {
        return bytesToStringUppercase(r3, false);
    }

    @NonNull
    @KeepForSdk
    public static byte[] stringToBytes(@NonNull String r6) throws IllegalArgumentException {
        int r3 = r6.length();
        if ((r3 % 2) != 0) goto L9;
        byte[] r4 = new byte[r3 / 2];
        int r5 = 0;
    L5:
        if (r5 >= r3) goto L7;
        int r7 = r5 + 2;
        r4[r5 / 2] = (byte) Integer.parseInt(r6.substring(r5, r7), 16);
        r5 = r7;
        goto L5
    L7:
        return r4;
    L9:
        throw new IllegalArgumentException("Hex string has odd number of characters");
    }

    @NonNull
    @KeepForSdk
    public static String bytesToStringUppercase(@NonNull byte[] r5, boolean r6) {
        int r3 = r5.length;
        StringBuilder r4 = new StringBuilder(r3 + r3);
        int r7 = 0;
    L3:
        if (r7 >= r3) goto L11;
        if (r6 == false) goto L9;
        if (r7 != (r3 - 1)) goto L9;
        if ((r5[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) == 0) goto L11;
    L9:
        char[] r8 = zza;
        r4.append(r8[(r5[r7] & 240) >>> 4]);
        r4.append(r8[r5[r7] & 15]);
        r7 = r7 + 1;
    L11:
        return r4.toString();
    }
}
