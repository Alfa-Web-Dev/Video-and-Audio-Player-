package com.pgl.ssdk;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes5.dex */
public class as {
    public static void a(Closeable r3) {
        if (r3 != null) goto L7;
        return;
    L7:
        r3.close();     // Catch: IOException -> L6
        return;
    }

    public static void a(String r3, int r4) {
        at.a("android.os.FileUtils", r3, new Object[]{Integer.valueOf(r4), -1, -1});
    }

    public static void a(ZipFile r3) {
        if (r3 != null) goto L7;
        return;
    L7:
        r3.close();     // Catch: IOException -> L6
        return;
    }

    public static boolean a(String r3) {
        return new File(r3).mkdirs();
    }
}
