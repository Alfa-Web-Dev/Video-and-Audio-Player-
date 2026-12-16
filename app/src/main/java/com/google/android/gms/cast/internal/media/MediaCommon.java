package com.google.android.gms.cast.internal.media;

import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class MediaCommon {
    public MediaCommon() {
    }

    @Nullable
    @KeepForSdk
    public static Integer mediaRepeatModeFromString(@Nullable String r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        switch(r3.hashCode()) {
            case -1118317585: goto L21;
            case -962896020: goto L17;
            case 1645938909: goto L13;
            case 1645952171: goto L9;
            default: goto L24;
        };
    L24:
        return null;
    L9:
        if (r3.equals("REPEAT_OFF") == false) goto L24;
        return 0;
    L13:
        if (r3.equals("REPEAT_ALL") == false) goto L24;
        return 1;
    L17:
        if (r3.equals("REPEAT_SINGLE") == false) goto L24;
        return 2;
    L21:
        if (r3.equals("REPEAT_ALL_AND_SHUFFLE") == false) goto L24;
        return 3;
    }

    @Nullable
    public static String zza(@Nullable Integer r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        int r4 = r3.intValue();
        if (r4 != 0) goto L8;
        return "REPEAT_OFF";
    L8:
        if (r4 != 1) goto L10;
        return "REPEAT_ALL";
    L10:
        if (r4 != 2) goto L12;
        return "REPEAT_SINGLE";
    L12:
        if (r4 == 3) goto L14;
        return null;
    L14:
        return "REPEAT_ALL_AND_SHUFFLE";
    }
}
