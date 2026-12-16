package com.google.crypto.tink;

import androidx.media3.exoplayer.RendererCapabilities;
import com.google.crypto.tink.subtle.Enums;

/* JADX INFO: loaded from: classes4.dex */
public final enum PemKeyType extends Enum<PemKeyType> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final PemKeyType f38427e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final PemKeyType f38428f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final PemKeyType f38429g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final PemKeyType f38430h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final PemKeyType f38431i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final PemKeyType f38432j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PemKeyType f38433k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final PemKeyType f38434l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final PemKeyType f38435m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final PemKeyType f38436n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final PemKeyType f38437o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final PemKeyType f38438p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final PemKeyType f38439q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final PemKeyType f38440r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final PemKeyType f38441s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final /* synthetic */ PemKeyType[] f38442t = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f38444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f38445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Enums.HashType f38446d;

    static {
        Enums.HashType r7 = Enums.HashType.f41527c;
        f38427e = new PemKeyType("RSA_PSS_2048_SHA256", 0, "RSA", "RSASSA-PSS", 2048, r7);
        f38428f = new PemKeyType("RSA_PSS_3072_SHA256", 1, "RSA", "RSASSA-PSS", 3072, r7);
        f38429g = new PemKeyType("RSA_PSS_4096_SHA256", 2, "RSA", "RSASSA-PSS", 4096, r7);
        Enums.HashType r6 = Enums.HashType.f41529e;
        f38430h = new PemKeyType("RSA_PSS_4096_SHA512", 3, "RSA", "RSASSA-PSS", 4096, r6);
        f38431i = new PemKeyType("RSA_SIGN_PKCS1_2048_SHA256", 4, "RSA", "RSASSA-PKCS1-v1_5", 2048, r7);
        f38432j = new PemKeyType("RSA_SIGN_PKCS1_3072_SHA256", 5, "RSA", "RSASSA-PKCS1-v1_5", 3072, r7);
        f38433k = new PemKeyType("RSA_SIGN_PKCS1_4096_SHA256", 6, "RSA", "RSASSA-PKCS1-v1_5", 4096, r7);
        f38434l = new PemKeyType("RSA_SIGN_PKCS1_4096_SHA512", 7, "RSA", "RSASSA-PKCS1-v1_5", 4096, r6);
        f38435m = new PemKeyType("ECDSA_P256_SHA256", 8, "EC", "ECDSA", 256, r7);
        f38436n = new PemKeyType("ECDSA_P384_SHA384", 9, "EC", "ECDSA", RendererCapabilities.DECODER_SUPPORT_MASK, Enums.HashType.f41528d);
        f38437o = new PemKeyType("ECDSA_P521_SHA512", 10, "EC", "ECDSA", 521, r6);
        f38438p = new PemKeyType("ED25519", 11, "EdDSA", "EdDSA", 256);
        f38439q = new PemKeyType("ML_DSA_44", 12, "ML-DSA", "ML-DSA", 10496);
        f38440r = new PemKeyType("ML_DSA_65", 13, "ML-DSA", "ML-DSA", 15616);
        f38441s = new PemKeyType("ML_DSA_87", 14, "ML-DSA", "ML-DSA", 20736);
        f38442t = d();
    }

    private PemKeyType(String r3, int r4, String r5, String r6, int r7, Enums.HashType r8) {
        super(r3, r4);
        this.f38443a = r5;
        this.f38444b = r6;
        this.f38445c = r7;
        this.f38446d = r8;
    }

    private static /* synthetic */ PemKeyType[] d() {
        return new PemKeyType[]{f38427e, f38428f, f38429g, f38430h, f38431i, f38432j, f38433k, f38434l, f38435m, f38436n, f38437o, f38438p, f38439q, f38440r, f38441s};
    }

    public static PemKeyType valueOf(String r3) {
        return (PemKeyType) Enum.valueOf(PemKeyType.class, r3);
    }

    public static PemKeyType[] values() {
        return (PemKeyType[]) f38442t.clone();
    }

    private PemKeyType(String r8, int r9, String r10, String r11, int r12) {
        this(r8, r9, r10, r11, r12, null);
    }
}
