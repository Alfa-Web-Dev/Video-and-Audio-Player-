package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public final class HexDumpUtils {
    public HexDumpUtils() {
    }

    @Nullable
    @KeepForSdk
    public static String dump(@NonNull byte[] r10, int r11, int r12, boolean r13) {
        if (r10 == null) goto L50;
        int r3 = r10.length;
        if (r3 == 0) goto L59;
        if (r11 < 0) goto L60;
        if (r12 > 0) goto L8;
        return null;
    L8:
        if ((r11 + r12) > r3) goto L62;
        if (r13 == false) goto L12;
        int r4 = 75;
    L13:
        StringBuilder r5 = new StringBuilder(r4 * ((r12 + 15) / 16));
        int r6 = r12;
        int r7 = 0;
        int r8 = 0;
    L14:
        if (r6 <= 0) goto L49;
        if (r7 == 0) goto L18;
        if (r7 != 8) goto L24;
        r5.append(" -");
    L24:
        r5.append(String.format(" %02X", new Object[]{Integer.valueOf(r10[r11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)}));
        r6 = r6 - 1;
        r7 = r7 + 1;
        if (r13 == false) goto L44;
        if (r7 == 16) goto L28;
        if (r6 != 0) goto L44;
    L28:
        int r9 = 16 - r7;
        if (r9 <= 0) goto L34;
        int r14 = 0;
    L31:
        if (r14 >= r9) goto L34;
        r5.append("   ");
        r14 = r14 + 1;
    L34:
        if (r9 < 8) goto L36;
        r5.append("  ");
    L36:
        r5.append("  ");
        int r15 = 0;
    L37:
        if (r15 >= r7) goto L44;
        char r16 = (char) r10[r8 + r15];
        if (r16 >= ' ') goto L41;
    L42:
        r16 = '.';
    L43:
        r5.append(r16);
        r15 = r15 + 1;
        goto L37
    L41:
        if (r16 <= '~') goto L43;
    L44:
        if (r7 == 16) goto L46;
        if (r6 == 0) goto L46;
    L47:
        r11 = r11 + 1;
    L46:
        r5.append('\n');
        r7 = 0;
        goto L47
    L18:
        if (r12 >= 65536) goto L20;
        r5.append(String.format("%04X:", new Object[]{Integer.valueOf(r11)}));
    L21:
        r8 = r11;
        goto L24
    L20:
        r5.append(String.format("%08X:", new Object[]{Integer.valueOf(r11)}));
        goto L21
    L49:
        return r5.toString();
    L12:
        r4 = 57;
        goto L13
    L62:
        return null;
    L60:
        return null;
    L59:
        return null;
    L50:
        return null;
    }
}
