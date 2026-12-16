package com.mbridge.msdk.foundation.download.utils;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.resource.stream.DownloadFileOutputStream;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.thrid.okhttp.a0;
import com.mbridge.msdk.thrid.okhttp.b0;
import java.io.File;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class Objects {
    public Objects() {
    }

    public static void closeInputStream(InputStream r3) {
        if (r3 != null) goto L9;
        return;
    L9:
        r3.close();     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        q0.a("closeStream", e.getLocalizedMessage());
    }

    public static void closeOutputStream(DownloadFileOutputStream r3) {
        if (r3 != null) goto L9;
        return;
    L9:
        r3.close();     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        q0.a("closeStream", e.getLocalizedMessage());
    }

    public static void closeResponse(a0 r3) {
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

    public static void closeResponseBody(b0 r3) {
        if (r3 != null) goto L9;
        return;
    L9:
        r3.close();     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        q0.a("closeStream", e.getLocalizedMessage());
    }

    private static boolean doubleCheckExists(File r3, final String r4, final String r5) {
        File[] r6 = r3.getParentFile().listFiles(new AnonymousClass1(r4, r5));     // Catch: Exception -> L5
    L7:
        if (r6 != null) goto L9;
    L11:
        return false;
    L9:
        if (r3.length() <= 0) goto L11;
        return true;
    L5:
        e = move-exception;
        q0.a("doubleCheckExists", e.getLocalizedMessage());
        r6 = null;
        goto L7
    }

    public static boolean exists(File r3, String r4, String r5) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (TextUtils.isEmpty(r4) == true) goto L13;
        boolean r6 = r3.exists();
        if (r6 == false) goto L9;
        return r6;
    L9:
        return doubleCheckExists(r3, r4, r5);
    L13:
        return false;
    }

    public static int hash(Object... r3) {
        return Arrays.hashCode(r3);
    }

    public static boolean isNotNull(Object r3) {
        return !isNull(r3);
    }

    public static boolean isNull(Object r3) {
        if (r3 != null) goto L5;
        return true;
    L5:
        return false;
    }
}
