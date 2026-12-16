package com.bumptech.glide.disklrucache;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
final class Util {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f24484a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Charset f24485b = null;

    static {
        f24484a = Charset.forName("US-ASCII");
        f24485b = Charset.forName("UTF-8");
    }

    static void a(Closeable r3) {
        if (r3 != null) goto L9;
        return;
    L9:
        r3.close();     // Catch: Exception -> L8 RuntimeException -> L5
        return;
    L5:
        e = move-exception;
        throw e;
    }

    static void b(File r4) {
        File[] r3 = r4.listFiles();
        if (r3 == null) goto L16;
        int r5 = r3.length;
        int r6 = 0;
    L5:
        if (r6 >= r5) goto L14;
        File r7 = r3[r6];
        if (r7.isDirectory() == false) goto L10;
        b(r7);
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
}
