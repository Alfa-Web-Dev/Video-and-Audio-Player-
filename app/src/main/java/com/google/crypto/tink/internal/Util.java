package com.google.crypto.tink.internal;

import com.google.crypto.tink.KeyStatus;
import com.google.crypto.tink.KeysetHandleInterface;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class Util {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f39201a = null;

    static {
        f39201a = Charset.forName("UTF-8");
    }

    private static final byte a(char r3) {
        if (r3 < '!') goto L9;
        if (r3 > '~') goto L9;
        return (byte) r3;
    L9:
        throw new GeneralSecurityException("Not a printable ASCII character: " + r3);
    }

    public static final Bytes b(String r3) {
        byte[] r4 = new byte[r3.length()];
        int r5 = 0;
    L4:
        if (r5 >= r3.length()) goto L7;
        r4[r5] = a(r3.charAt(r5));
        r5 = r5 + 1;
        goto L4
    L7:
        return Bytes.a(r4);
    }

    public static Integer c() {
        if (e() == true) goto L7;
        return null;
    L7:
        return BuildDispatchedCode.a();
    }

    public static boolean d(KeysetHandleInterface r4) {
        int r3 = 0;
    L4:
        if (r3 >= r4.size()) goto L12;
        KeysetHandleInterface.Entry r5 = r4.a(r3);
        if (r5.r() == false) goto L11;
        if (r5.getStatus().equals(KeyStatus.f38391b) == false) goto L11;
        return true;
    L11:
        r3 = r3 + 1;
        goto L4
    L12:
        return false;
    }

    public static boolean e() {
        return Objects.equals(System.getProperty("java.vendor"), "The Android Project");
    }

    public static boolean f(byte[] r4, byte[] r5) {
        if (r5.length >= r4.length) goto L5;
        return false;
    L5:
        int r3 = 0;
    L7:
        if (r3 >= r4.length) goto L12;
        if (r5[r3] != r4[r3]) goto L10;
        r3 = r3 + 1;
        goto L7
    L10:
        return false;
    L12:
        return true;
    }

    public static int g() {
        int r3 = 0;
    L3:
        if (r3 != 0) goto L5;
        byte[] r4 = Random.d(4);
        r3 = (r4[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((((r4[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((r4[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r4[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8));
        goto L3
    L5:
        return r3;
    }

    public static SecretBytes h(InputStream r4, int r5, SecretKeyAccess r6) {
        byte[] r3 = new byte[r5];
        int r7 = 0;
    L3:
        if (r7 >= r5) goto L13;
        int r8 = r4.read(r3, r7, r5 - r7);     // Catch: IOException -> L10
        if (r8 == (-1)) goto L9;
        r7 = r7 + r8;     // Catch: IOException -> L10
        goto L3
    L9:
        throw new GeneralSecurityException("Not enough pseudorandomness provided");     // Catch: IOException -> L10
    L11:
        throw new GeneralSecurityException("Reading pseudorandomness failed");
    L13:
        return SecretBytes.a(r3, r6);
    }
}
