package com.mbridge.msdk.foundation.same.image;

import android.graphics.Bitmap;
import com.mbridge.msdk.MBridgeConstans;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static InputStream a(Bitmap r4) {
        ByteArrayOutputStream r3 = null;
        ByteArrayOutputStream r5 = new ByteArrayOutputStream();     // Catch: Throwable -> L16 Exception -> L18
        r4.compress(Bitmap.CompressFormat.JPEG, 100, r5);     // Catch: Throwable -> L12 Exception -> L14
        ByteArrayInputStream r6 = new ByteArrayInputStream(r5.toByteArray());     // Catch: Throwable -> L12 Exception -> L14
        r5.close();     // Catch: Exception -> L7
    L55:
        return r6;
    L7:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L55;
        e.printStackTrace();
        goto L55
    L14:
        e = e;
    L47:
    L24:
        th = th;
        r3 = r5;
    L34:
        r5 = r3;
    L35:
        if (r5 != null) goto L45;
    L42:
        throw th;
    L45:
        r5.close();     // Catch: Exception -> L38
    L38:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L42;
        e.printStackTrace();
        goto L42
    L21:
        if (MBridgeConstans.DEBUG == false) goto L26;
        e.printStackTrace();     // Catch: Throwable -> L24
    L26:
        if (r5 == null) goto L56;
        r5.close();     // Catch: Exception -> L29
        return null;
    L29:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L57;
        e.printStackTrace();
        return null;
    L57:
        return null;
    L56:
        return null;
    L12:
        th = th;
        goto L35
    L18:
        e = e;
        r5 = null;
    L16:
        th = th;
        goto L34
    }
}
