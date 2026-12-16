package com.inmobi.media;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.inmobi.media.bl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2817bl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f47990a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f47991b = null;

    static {
        f47990a = Charset.forName("US-ASCII");
        f47991b = Charset.forName("UTF-8");
    }

    public static String a(InputStreamReader r4) {
        StringWriter r3 = new StringWriter();     // Catch: Throwable -> L6
        char[] r5 = new char[1024];     // Catch: Throwable -> L6
    L3:
        int r6 = r4.read(r5);     // Catch: Throwable -> L6
        if (r6 == (-1)) goto L8;
        r3.write(r5, 0, r6);     // Catch: Throwable -> L6
        goto L3
    L8:
        String r7 = r3.toString();     // Catch: Throwable -> L6
        r4.close();
        return r7;
    L6:
        th = move-exception;
        r4.close();
        throw th;
    }

    public static void a(File r4) {
        File[] r3 = r4.listFiles();
        if (r3 == null) goto L16;
        int r5 = r3.length;
        int r6 = 0;
    L5:
        if (r6 >= r5) goto L14;
        File r7 = r3[r6];
        if (r7.isDirectory() == false) goto L10;
        a(r7);
    L10:
        if (r7.delete() == false) goto L13;
        r6 = r6 + 1;
        goto L5
    L13:
        throw new IOException("failed to delete file: " + r7);
    L14:
        return;
    L16:
        throw new IOException("not a readable directory: " + r4);
    }

    public static void a(Closeable r3) {
        if (r3 != null) goto L9;
        return;
    L9:
        r3.close();     // Catch: Exception -> L8 RuntimeException -> L5
        return;
    L5:
        e = move-exception;
        throw e;
    }
}
