package com.google.crypto.tink.subtle;

import androidx.media3.exoplayer.RendererCapabilities;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final enum PemKeyType extends Enum<PemKeyType> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final PemKeyType f41532e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final PemKeyType f41533f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final PemKeyType f41534g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final PemKeyType f41535h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final PemKeyType f41536i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final PemKeyType f41537j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PemKeyType f41538k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final PemKeyType f41539l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final PemKeyType f41540m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final PemKeyType f41541n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final PemKeyType f41542o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ PemKeyType[] f41543p = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f41544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f41545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f41546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Enums.HashType f41547d;

    static {
        Enums.HashType r7 = Enums.HashType.f41527c;
        f41532e = new PemKeyType("RSA_PSS_2048_SHA256", 0, "RSA", "RSASSA-PSS", 2048, r7);
        f41533f = new PemKeyType("RSA_PSS_3072_SHA256", 1, "RSA", "RSASSA-PSS", 3072, r7);
        f41534g = new PemKeyType("RSA_PSS_4096_SHA256", 2, "RSA", "RSASSA-PSS", 4096, r7);
        Enums.HashType r6 = Enums.HashType.f41529e;
        f41535h = new PemKeyType("RSA_PSS_4096_SHA512", 3, "RSA", "RSASSA-PSS", 4096, r6);
        f41536i = new PemKeyType("RSA_SIGN_PKCS1_2048_SHA256", 4, "RSA", "RSASSA-PKCS1-v1_5", 2048, r7);
        f41537j = new PemKeyType("RSA_SIGN_PKCS1_3072_SHA256", 5, "RSA", "RSASSA-PKCS1-v1_5", 3072, r7);
        f41538k = new PemKeyType("RSA_SIGN_PKCS1_4096_SHA256", 6, "RSA", "RSASSA-PKCS1-v1_5", 4096, r7);
        f41539l = new PemKeyType("RSA_SIGN_PKCS1_4096_SHA512", 7, "RSA", "RSASSA-PKCS1-v1_5", 4096, r6);
        f41540m = new PemKeyType("ECDSA_P256_SHA256", 8, "EC", "ECDSA", 256, r7);
        f41541n = new PemKeyType("ECDSA_P384_SHA384", 9, "EC", "ECDSA", RendererCapabilities.DECODER_SUPPORT_MASK, Enums.HashType.f41528d);
        f41542o = new PemKeyType("ECDSA_P521_SHA512", 10, "EC", "ECDSA", 521, r6);
        f41543p = d();
    }

    private PemKeyType(String r3, int r4, String r5, String r6, int r7, Enums.HashType r8) {
        super(r3, r4);
        this.f41544a = r5;
        this.f41545b = r6;
        this.f41546c = r7;
        this.f41547d = r8;
    }

    private static /* synthetic */ PemKeyType[] d() {
        return new PemKeyType[]{f41532e, f41533f, f41534g, f41535h, f41536i, f41537j, f41538k, f41539l, f41540m, f41541n, f41542o};
    }

    public static PemKeyType valueOf(String r3) {
        return (PemKeyType) Enum.valueOf(PemKeyType.class, r3);
    }

    public static PemKeyType[] values() {
        return (PemKeyType[]) f41543p.clone();
    }
}
