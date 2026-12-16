package com.mbridge.msdk.config.component.load.downloader.utils;

import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.thrid.okhttp.a0;
import com.mbridge.msdk.thrid.okhttp.b0;
import java.io.File;
import java.io.FileFilter;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: com.mbridge.msdk.config.component.load.downloader.utils.a$a, reason: collision with other inner class name */
    class C0239a implements FileFilter {
        C0239a() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File r3) {
            return r3.exists();
        }
    }

    public static void a(InputStream r3) {
        if (r3 != null) goto L9;
        return;
    L9:
        r3.close();     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        q0.a("closeStream", e.getLocalizedMessage());
    }

    public static boolean b(Object r3) {
        if (r3 != null) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean b(File r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        boolean r4 = r3.exists();
        if (r4 == false) goto L8;
        return r4;
    L8:
        return a(r3);
    }

    public static void a(com.mbridge.msdk.config.component.load.downloader.resource.stream.a r3) {
        if (r3 != null) goto L9;
        return;
    L9:
        r3.close();     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        q0.a("closeStream", e.getLocalizedMessage());
    }

    public static void a(a0 r3) {
        if (r3 != null) goto L12;
        return;
    L12:
    L9:
        e = move-exception;
        q0.a("closeStream", e.getLocalizedMessage());
        return;
    L5:
        if (r3.d() == null) goto L7;
        r3.d().close();     // Catch: Exception -> L9
    L7:
        r3.close();     // Catch: Exception -> L9
    }

    public static void a(b0 r3) {
        if (r3 != null) goto L9;
        return;
    L9:
        r3.close();     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        q0.a("closeStream", e.getLocalizedMessage());
    }

    private static boolean a(File r4) {
        File[] r3 = r4.getParentFile().listFiles(new C0239a());     // Catch: Exception -> L5
    L7:
        if (r3 != null) goto L9;
    L11:
        return false;
    L9:
        if (r4.length() <= 0) goto L11;
        return true;
    L5:
        e = move-exception;
        q0.a("doubleCheckExists", e.getLocalizedMessage());
        r3 = null;
        goto L7
    }

    public static boolean a(Object r3) {
        return !b(r3);
    }
}
