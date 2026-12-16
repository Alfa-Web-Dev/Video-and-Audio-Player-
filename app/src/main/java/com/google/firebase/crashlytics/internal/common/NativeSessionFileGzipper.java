package com.google.firebase.crashlytics.internal.common;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes4.dex */
class NativeSessionFileGzipper {
    private static void a(InputStream r4, File r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        byte[] r3 = new byte[8192];
        GZIPOutputStream r6 = null;
        GZIPOutputStream r7 = new GZIPOutputStream(new FileOutputStream(r5));     // Catch: Throwable -> L14
    L19:
        int r8 = r4.read(r3);     // Catch: Throwable -> L9
        if (r8 <= 0) goto L11;
        r7.write(r3, 0, r8);     // Catch: Throwable -> L9
        goto L19
    L11:
        r7.finish();     // Catch: Throwable -> L9
        CommonUtils.g(r7);
        return;
    L9:
        th = th;
        r6 = r7;
    L15:
        CommonUtils.g(r6);
        throw th;
    L14:
        th = th;
        goto L15
    }

    static void b(File r3, List r4) {
        Iterator r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L14;
        NativeSessionFile r6 = (NativeSessionFile) r5.next();
        InputStream r7 = null;
        r7 = r6.getStream();     // Catch: IOException -> L15 Throwable -> L11
        if (r7 == null) goto L8;
        a(r7, new File(r3, r6.a()));     // Catch: IOException -> L15 Throwable -> L11
    L11:
        th = move-exception;
        CommonUtils.g(null);
        throw th;
    L8:
        CommonUtils.g(r7);
        goto L4
    }
}
