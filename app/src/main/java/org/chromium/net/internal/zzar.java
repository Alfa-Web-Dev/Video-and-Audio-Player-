package org.chromium.net.internal;

import android.util.Log;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes7.dex */
public final class zzar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f98575a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final MessageDigest f98576b = null;

    static {
        f98575a = zzao.class.getSimpleName();
        f98576b = b();
    }

    public static long a(String r3) {
        MessageDigest r4 = f98576b;
        if (r4 == null) goto L14;
        if (r3 != null) goto L6;
        return 0;
    L6:
        if (r3.isEmpty() == true) goto L19;
        byte[] r5 = r3.getBytes(StandardCharsets.UTF_8);
        if (r5 != null) goto L11;
        return 0;
    L11:
        if (r5.length != 0) goto L13;
        return 0;
    L13:
        return ByteBuffer.wrap(r4.digest(r5)).getLong();
    L19:
        return 0;
    L14:
        return 0;
    }

    private static MessageDigest b() {
        return MessageDigest.getInstance(SameMD5.TAG);
    L4:
        e = move-exception;
        String r3 = f98575a;
        if (Log.isLoggable(r3, 3) == false) goto L12;
        org.chromium.base.zzn.a(r3, "Error while instantiating messageDigest", new Object[]{e});
        return null;
    L12:
        return null;
    }
}
