package com.google.crypto.tink.subtle;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class Validators {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f41653a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f41654b = null;

    /* JADX INFO: renamed from: com.google.crypto.tink.subtle.Validators$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f41655a = null;

        static {
            int[] r3 = new int[Enums.HashType.values().length];
            f41655a = r3;
            r3[Enums.HashType.f41527c.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            f41655a[Enums.HashType.f41528d.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            f41655a[Enums.HashType.f41529e.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    static {
        f41653a = Pattern.compile(String.format("^projects/%s/locations/%s/keyRings/%s/cryptoKeys/%s$", new Object[]{"([0-9a-zA-Z\\-\\.\\_~])+", "([0-9a-zA-Z\\-\\.\\_~])+", "([0-9a-zA-Z\\-\\.\\_~])+", "([0-9a-zA-Z\\-\\.\\_~])+"}), 2);
        f41654b = Pattern.compile(String.format("^projects/%s/locations/%s/keyRings/%s/cryptoKeys/%s/cryptoKeyVersions/%s$", new Object[]{"([0-9a-zA-Z\\-\\.\\_~])+", "([0-9a-zA-Z\\-\\.\\_~])+", "([0-9a-zA-Z\\-\\.\\_~])+", "([0-9a-zA-Z\\-\\.\\_~])+", "([0-9a-zA-Z\\-\\.\\_~])+"}), 2);
    }

    public static void a(int r3) {
        if (r3 != 16) goto L5;
        return;
    L5:
        if (r3 != 32) goto L8;
        return;
    L8:
        throw new InvalidAlgorithmParameterException(String.format("invalid key size %d; only 128-bit and 256-bit AES keys are supported", new Object[]{Integer.valueOf(r3 * 8)}));
    }

    public static String b(String r3, String r4) {
        if (r4.toLowerCase(Locale.US).startsWith(r3) == false) goto L7;
        return r4.substring(r3.length());
    L7:
        throw new IllegalArgumentException(String.format("key URI must start with %s", new Object[]{r3}));
    }

    public static void c(int r3) {
        if (r3 < 2048) goto L14;
        if (TinkFipsUtil.c() == false) goto L12;
        if (r3 != 2048) goto L8;
        return;
    L8:
        if (r3 != 3072) goto L11;
        return;
    L11:
        throw new GeneralSecurityException(String.format("Modulus size is %d; only modulus size of 2048- or 3072-bit is supported in FIPS mode.", new Object[]{Integer.valueOf(r3)}));
    L12:
        return;
    L14:
        throw new GeneralSecurityException(String.format("Modulus size is %d; only modulus size >= 2048-bit is supported", new Object[]{Integer.valueOf(r3)}));
    }

    public static void d(BigInteger r3) {
        if (r3.testBit(0) == false) goto L10;
        if (r3.compareTo(BigInteger.valueOf(65536)) <= 0) goto L8;
        return;
    L8:
        throw new GeneralSecurityException("Public exponent must be greater than 65536.");
    L10:
        throw new GeneralSecurityException("Public exponent must be odd.");
    }

    public static void e(Enums.HashType r3) {
        int r4 = AnonymousClass1.f41655a[r3.ordinal()];
        if (r4 != 1) goto L5;
        return;
    L5:
        if (r4 != 2) goto L7;
        return;
    L7:
        if (r4 != 3) goto L10;
        return;
    L10:
        throw new GeneralSecurityException("Unsupported hash: " + r3.name());
    }
}
