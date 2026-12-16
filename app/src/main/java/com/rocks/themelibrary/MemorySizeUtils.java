package com.rocks.themelibrary;

import android.os.Environment;
import android.os.StatFs;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes6.dex */
public class MemorySizeUtils {
    public static String a(long r3) {
        double r4 = r3;
        if (r4 < 1024.0d) goto L11;
        r4 = r4 / 1024.0d;
        if (r4 < 1024.0d) goto L10;
        r4 = r4 / 1024.0d;
        if (r4 < 1024.0d) goto L9;
        r4 = r4 / 1024.0d;
        String r5 = " GB";
    L13:
        return new DecimalFormat("0.##").format(r4) + r5;
    L9:
        r5 = " MB";
        goto L13
    L10:
        r5 = " KB";
        goto L13
    L11:
        r5 = " B";
        goto L13
    }

    public static long b() {
        StatFs r3 = new StatFs(Environment.getDataDirectory().getPath());
        long r4 = r3.getBlockSizeLong();
        return r3.getAvailableBlocksLong() * r4;
    }

    public static long c() {
        StatFs r3 = new StatFs(Environment.getDataDirectory().getPath());
        long r4 = r3.getBlockSizeLong();
        return r3.getBlockCountLong() * r4;
    }
}
