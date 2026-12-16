package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.hybrid.HpkeParameters;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.subtle.Bytes;
import com.google.crypto.tink.subtle.EllipticCurves;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class HpkeUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f38985a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f38986b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f38987c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f38988d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f38989e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f38990f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f38991g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f38992h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f38993i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final byte[] f38994j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final byte[] f38995k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final byte[] f38996l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final byte[] f38997m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final byte[] f38998n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final byte[] f38999o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final byte[] f39000p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final byte[] f39001q = null;

    static {
        f38985a = e(1, 0);
        f38986b = e(1, 2);
        f38987c = e(2, 32);
        f38988d = e(2, 16);
        f38989e = e(2, 17);
        f38990f = e(2, 18);
        f38991g = e(2, 25722);
        f38992h = e(2, 1);
        f38993i = e(2, 2);
        f38994j = e(2, 3);
        f38995k = e(2, 1);
        f38996l = e(2, 2);
        f38997m = e(2, 3);
        f38998n = new byte[0];
        Charset r3 = Util.f39201a;
        f38999o = "KEM".getBytes(r3);
        f39000p = "HPKE".getBytes(r3);
        f39001q = "HPKE-v1".getBytes(r3);
    }

    public static int a(HpkeParameters.KemId r3) {
        if (r3 != HpkeParameters.KemId.f38893f) goto L7;
        return 32;
    L7:
        if (r3 != HpkeParameters.KemId.f38890c) goto L11;
        return 65;
    L11:
        if (r3 != HpkeParameters.KemId.f38891d) goto L15;
        return 97;
    L15:
        if (r3 != HpkeParameters.KemId.f38892e) goto L19;
        return Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE;
    L19:
        if (r3 != HpkeParameters.KemId.f38894g) goto L23;
        return 1120;
    L23:
        throw new IllegalArgumentException("Unable to determine KEM-encoding length for " + String.valueOf(r3));
    }

    public static int b(HpkeParameters.KemId r3) {
        if (r3 != HpkeParameters.KemId.f38893f) goto L6;
        return 32;
    L6:
        if (r3 != HpkeParameters.KemId.f38890c) goto L9;
        return 32;
    L9:
        if (r3 != HpkeParameters.KemId.f38891d) goto L13;
        return 48;
    L13:
        if (r3 != HpkeParameters.KemId.f38892e) goto L17;
        return 66;
    L17:
        if (r3 != HpkeParameters.KemId.f38894g) goto L20;
        return 32;
    L20:
        throw new GeneralSecurityException("Unrecognized HPKE KEM identifier");
    }

    public static int c(HpkeParameters.KemId r3) {
        if (r3 != HpkeParameters.KemId.f38893f) goto L7;
        return 32;
    L7:
        if (r3 != HpkeParameters.KemId.f38890c) goto L11;
        return 65;
    L11:
        if (r3 != HpkeParameters.KemId.f38891d) goto L15;
        return 97;
    L15:
        if (r3 != HpkeParameters.KemId.f38892e) goto L19;
        return Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE;
    L19:
        if (r3 != HpkeParameters.KemId.f38894g) goto L23;
        return 1216;
    L23:
        throw new GeneralSecurityException("Unrecognized HPKE KEM identifier");
    }

    static byte[] d(byte[] r3, byte[] r4, byte[] r5) {
        return Bytes.a(new byte[][]{f39000p, r3, r4, r5});
    }

    public static byte[] e(int r4, int r5) {
        if (r4 > 4) goto L17;
        if (r4 < 0) goto L17;
        if (r5 < 0) goto L15;
        if (r4 < 4) goto L9;
    L10:
        byte[] r3 = new byte[r4];
        int r6 = 0;
    L11:
        if (r6 >= r4) goto L13;
        r3[r6] = (byte) ((r5 >> (((r4 - r6) - 1) * 8)) & 255);
        r6 = r6 + 1;
        goto L11
    L13:
        return r3;
    L9:
        if (r5 < (1 << (r4 * 8))) goto L10;
    L15:
        throw new IllegalArgumentException("value too large");
    L17:
        throw new IllegalArgumentException("capacity must be between 0 and 4");
    }

    static byte[] f(byte[] r3) {
        return Bytes.a(new byte[][]{f38999o, r3});
    }

    static byte[] g(String r3, byte[] r4, byte[] r5) {
        return Bytes.a(new byte[][]{f39001q, r5, r3.getBytes(Util.f39201a), r4});
    }

    static byte[] h(String r3, byte[] r4, byte[] r5, int r6) {
        return Bytes.a(new byte[][]{e(2, r6), f39001q, r5, r3.getBytes(Util.f39201a), r4});
    }

    static EllipticCurves.CurveType i(HpkeParameters.KemId r3) {
        if (r3 != HpkeParameters.KemId.f38890c) goto L7;
        return EllipticCurves.CurveType.f41502a;
    L7:
        if (r3 != HpkeParameters.KemId.f38891d) goto L11;
        return EllipticCurves.CurveType.f41503b;
    L11:
        if (r3 != HpkeParameters.KemId.f38892e) goto L15;
        return EllipticCurves.CurveType.f41504c;
    L15:
        throw new GeneralSecurityException("Unrecognized NIST HPKE KEM identifier");
    }
}
