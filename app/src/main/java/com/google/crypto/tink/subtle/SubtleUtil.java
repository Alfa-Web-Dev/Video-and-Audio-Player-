package com.google.crypto.tink.subtle;

import com.google.crypto.tink.internal.BigIntegerEncoding;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes4.dex */
public final class SubtleUtil {

    /* JADX INFO: renamed from: com.google.crypto.tink.subtle.SubtleUtil$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f41652a = null;

        static {
            int[] r3 = new int[Enums.HashType.values().length];
            f41652a = r3;
            r3[Enums.HashType.f41525a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L14:
            f41652a[Enums.HashType.f41526b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L18:
            f41652a[Enums.HashType.f41527c.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L22:
            f41652a[Enums.HashType.f41528d.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L16:
            f41652a[Enums.HashType.f41529e.ordinal()] = 5;     // Catch: NoSuchFieldError -> L13
            return;
        }
    }

    public static BigInteger a(byte[] r3) {
        return BigIntegerEncoding.a(r3);
    }

    public static byte[] b(BigInteger r3, int r4) {
        return BigIntegerEncoding.c(r3, r4);
    }

    public static boolean c() {
        return "The Android Project".equals(System.getProperty("java.vendor"));
    }

    public static byte[] d(byte[] r8, int r9, Enums.HashType r10) {
        MessageDigest r11 = (MessageDigest) EngineFactory.f41520e.a(f(r10));
        int r3 = r11.getDigestLength();
        byte[] r4 = new byte[r9];
        int r5 = 0;
        int r6 = 0;
    L4:
        if (r5 > ((r9 - 1) / r3)) goto L6;
        r11.reset();
        r11.update(r8);
        r11.update(b(BigInteger.valueOf(r5), 4));
        byte[] r7 = r11.digest();
        System.arraycopy(r7, 0, r4, r6, Math.min(r7.length, r9 - r6));
        r6 = r6 + r7.length;
        r5 = r5 + 1;
        goto L4
    L6:
        return r4;
    }

    public static void e(ByteBuffer r3, long r4) {
        if (0 > r4) goto L9;
        if (r4 >= IjkMediaMeta.AV_CH_WIDE_RIGHT) goto L9;
        r3.putInt((int) r4);
        return;
    L9:
        throw new GeneralSecurityException("Index out of range");
    }

    public static String f(Enums.HashType r3) {
        int r4 = AnonymousClass1.f41652a[r3.ordinal()];
        if (r4 != 1) goto L5;
        return AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1;
    L5:
        if (r4 != 2) goto L7;
        return "SHA-224";
    L7:
        if (r4 != 3) goto L9;
        return "SHA-256";
    L9:
        if (r4 != 4) goto L11;
        return "SHA-384";
    L11:
        if (r4 != 5) goto L15;
        return "SHA-512";
    L15:
        throw new GeneralSecurityException("Unsupported hash " + String.valueOf(r3));
    }

    public static String g(Enums.HashType r3) {
        Validators.e(r3);
        return String.valueOf(r3) + "withECDSA";
    }
}
