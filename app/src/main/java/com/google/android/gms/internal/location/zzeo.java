package com.google.android.gms.internal.location;

import androidx.annotation.GuardedBy;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeo {
    private static final SimpleDateFormat zza = null;
    private static final SimpleDateFormat zzb = null;

    @GuardedBy("sharedStringBuilder")
    private static final StringBuilder zzc = null;

    static {
        Locale r3 = Locale.ROOT;
        zza = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", r3);
        zzb = new SimpleDateFormat("MM-dd HH:mm:ss", r3);
        zzc = new StringBuilder(33);
    }

    public static String zza(long r3) {
        if (r3 < 0) goto L7;
        return zza.format(new Date(r3));
    L7:
        return Long.toString(r3);
    }

    public static String zzb(long r3) {
        StringBuilder r4 = zzc;
        monitor-enter(r4);
        r4.setLength(0);     // Catch: Throwable -> L8
        zzc(r3, r4);     // Catch: Throwable -> L8
        String r5 = r4.toString();     // Catch: Throwable -> L8
        monitor-exit(r4);     // Catch: Throwable -> L8
        return r5;
    L8:
        th = move-exception;
        throw th;
    }

    public static StringBuilder zzc(long r9, StringBuilder r11) {
        if (r9 != 0) goto L6;
        r11.append("0s");
        return r11;
    L6:
        r11.ensureCapacity(r11.length() + 27);
        boolean r4 = false;
        if (r9 >= 0) goto L13;
        r11.append("-");
        if (r9 == Long.MIN_VALUE) goto L11;
        r9 = -r9;
        goto L13
    L11:
        r9 = Long.MAX_VALUE;
        r4 = true;
    L13:
        if (r9 < 86400000) goto L15;
        r11.append(r9 / 86400000);
        r11.append("d");
        r9 = r9 % 86400000;
    L15:
        if (true != r4) goto L19;
        r9 = 25975808;
    L19:
        if (r9 < 3600000) goto L22;
        r11.append(r9 / 3600000);
        r11.append(CmcdData.STREAMING_FORMAT_HLS);
        r9 = r9 % 3600000;
    L22:
        if (r9 < 60000) goto L25;
        r11.append(r9 / 60000);
        r11.append(CmcdData.OBJECT_TYPE_MANIFEST);
        r9 = r9 % 60000;
    L25:
        if (r9 < 1000) goto L28;
        r11.append(r9 / 1000);
        r11.append(CmcdData.STREAMING_FORMAT_SS);
        r9 = r9 % 1000;
    L28:
        if (r9 <= 0) goto L30;
        r11.append(r9);
        r11.append("ms");
    L30:
        return r11;
    }
}
