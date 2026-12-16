package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.Internal;

/* JADX INFO: loaded from: classes4.dex */
public final enum CompositeMlDsaClassicalAlgorithm extends Enum<CompositeMlDsaClassicalAlgorithm> implements Internal.EnumLite {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final CompositeMlDsaClassicalAlgorithm f39727b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CompositeMlDsaClassicalAlgorithm f39728c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final CompositeMlDsaClassicalAlgorithm f39729d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final CompositeMlDsaClassicalAlgorithm f39730e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final CompositeMlDsaClassicalAlgorithm f39731f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final CompositeMlDsaClassicalAlgorithm f39732g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final CompositeMlDsaClassicalAlgorithm f39733h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final CompositeMlDsaClassicalAlgorithm f39734i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final CompositeMlDsaClassicalAlgorithm f39735j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final CompositeMlDsaClassicalAlgorithm f39736k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Internal.EnumLiteMap f39737l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final /* synthetic */ CompositeMlDsaClassicalAlgorithm[] f39738m = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39739a;

    private static final class CompositeMlDsaClassicalAlgorithmVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Internal.EnumVerifier f39740a = null;

        static {
            f39740a = new CompositeMlDsaClassicalAlgorithmVerifier();
        }

        private CompositeMlDsaClassicalAlgorithmVerifier() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier
        public boolean isInRange(int r3) {
            if (CompositeMlDsaClassicalAlgorithm.f(r3) == null) goto L6;
            return true;
        L6:
            return false;
        }
    }

    static {
        f39727b = new CompositeMlDsaClassicalAlgorithm("CLASSICAL_ALGORITHM_UNKNOWN", 0, 0);
        f39728c = new CompositeMlDsaClassicalAlgorithm("CLASSICAL_ALGORITHM_ED25519", 1, 1);
        f39729d = new CompositeMlDsaClassicalAlgorithm("CLASSICAL_ALGORITHM_ECDSA_P256", 2, 2);
        f39730e = new CompositeMlDsaClassicalAlgorithm("CLASSICAL_ALGORITHM_ECDSA_P384", 3, 3);
        f39731f = new CompositeMlDsaClassicalAlgorithm("CLASSICAL_ALGORITHM_ECDSA_P521", 4, 4);
        f39732g = new CompositeMlDsaClassicalAlgorithm("CLASSICAL_ALGORITHM_RSA3072_PSS", 5, 5);
        f39733h = new CompositeMlDsaClassicalAlgorithm("CLASSICAL_ALGORITHM_RSA4096_PSS", 6, 6);
        f39734i = new CompositeMlDsaClassicalAlgorithm("CLASSICAL_ALGORITHM_RSA3072_PKCS1", 7, 7);
        f39735j = new CompositeMlDsaClassicalAlgorithm("CLASSICAL_ALGORITHM_RSA4096_PKCS1", 8, 8);
        f39736k = new CompositeMlDsaClassicalAlgorithm("UNRECOGNIZED", 9, -1);
        f39738m = d();
        f39737l = new AnonymousClass1();
    }

    private CompositeMlDsaClassicalAlgorithm(String r3, int r4, int r5) {
        super(r3, r4);
        this.f39739a = r5;
    }

    private static /* synthetic */ CompositeMlDsaClassicalAlgorithm[] d() {
        return new CompositeMlDsaClassicalAlgorithm[]{f39727b, f39728c, f39729d, f39730e, f39731f, f39732g, f39733h, f39734i, f39735j, f39736k};
    }

    public static CompositeMlDsaClassicalAlgorithm f(int r3) {
        switch(r3) {
            case 0: goto L22;
            case 1: goto L20;
            case 2: goto L18;
            case 3: goto L16;
            case 4: goto L14;
            case 5: goto L12;
            case 6: goto L10;
            case 7: goto L8;
            case 8: goto L6;
            default: goto L3;
        };
    L3:
        return null;
    L6:
        return f39735j;
    L8:
        return f39734i;
    L10:
        return f39733h;
    L12:
        return f39732g;
    L14:
        return f39731f;
    L16:
        return f39730e;
    L18:
        return f39729d;
    L20:
        return f39728c;
    L22:
        return f39727b;
    }

    public static CompositeMlDsaClassicalAlgorithm valueOf(String r3) {
        return (CompositeMlDsaClassicalAlgorithm) Enum.valueOf(CompositeMlDsaClassicalAlgorithm.class, r3);
    }

    public static CompositeMlDsaClassicalAlgorithm[] values() {
        return (CompositeMlDsaClassicalAlgorithm[]) f39738m.clone();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this == f39736k) goto L7;
        return this.f39739a;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
