package com.bykv.vk.openvk.qam.qam.nf.sh;

import com.bytedance.sdk.openadsdk.gow.lej;
import java.io.File;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes2.dex */
public class nf {
    public static File a(String r3, String r4) {
        File r5 = new File(r3);
        if (r5.isFile() == false) goto L6;
        r5.delete();
    L6:
        if (r5.exists() == true) goto L9;
        r5.mkdirs();
    L9:
        return new File(r5, r4);
    }

    public static File b(String r3, String r4) {
        File r5 = new File(r3);
        if (r5.isFile() == false) goto L6;
        r5.delete();
    L6:
        if (r5.exists() == true) goto L9;
        r5.mkdirs();
    L9:
        return new File(r5, r4 + ".temp");
    }

    public static long c(String r3, String r4) {
        File r5 = a(r3, r4);
        if (r5.exists() == true) goto L5;
        File r6 = b(r3, r4);
        if (r6.exists() == true) goto L9;
        return 0;
    L9:
        return r6.length();
    L5:
        return r5.length();
    }

    public static void d(RandomAccessFile r3, byte[] r4, int r5, int r6, String r7) {
        r3.seek(r5);     // Catch: Throwable -> L5
        r3.write(r4, 0, r6);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrU8UuI=", "becpkAyaYMuFWeJJhR2z", "Wv49kA24", 69);
    }
}
