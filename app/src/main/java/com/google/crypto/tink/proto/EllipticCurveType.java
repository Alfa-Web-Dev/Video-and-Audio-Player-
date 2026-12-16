package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.Internal;

/* JADX INFO: loaded from: classes4.dex */
public final enum EllipticCurveType extends Enum<EllipticCurveType> implements Internal.EnumLite {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EllipticCurveType f39775b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EllipticCurveType f39776c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EllipticCurveType f39777d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EllipticCurveType f39778e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EllipticCurveType f39779f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EllipticCurveType f39780g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Internal.EnumLiteMap f39781h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ EllipticCurveType[] f39782i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39783a;

    private static final class EllipticCurveTypeVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Internal.EnumVerifier f39784a = null;

        static {
            f39784a = new EllipticCurveTypeVerifier();
        }

        private EllipticCurveTypeVerifier() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier
        public boolean isInRange(int r3) {
            if (EllipticCurveType.f(r3) == null) goto L6;
            return true;
        L6:
            return false;
        }
    }

    static {
        f39775b = new EllipticCurveType("UNKNOWN_CURVE", 0, 0);
        f39776c = new EllipticCurveType("NIST_P256", 1, 2);
        f39777d = new EllipticCurveType("NIST_P384", 2, 3);
        f39778e = new EllipticCurveType("NIST_P521", 3, 4);
        f39779f = new EllipticCurveType("CURVE25519", 4, 5);
        f39780g = new EllipticCurveType("UNRECOGNIZED", 5, -1);
        f39782i = d();
        f39781h = new AnonymousClass1();
    }

    private EllipticCurveType(String r3, int r4, int r5) {
        super(r3, r4);
        this.f39783a = r5;
    }

    private static /* synthetic */ EllipticCurveType[] d() {
        return new EllipticCurveType[]{f39775b, f39776c, f39777d, f39778e, f39779f, f39780g};
    }

    public static EllipticCurveType f(int r3) {
        if (r3 == 0) goto L22;
        if (r3 == 2) goto L20;
        if (r3 == 3) goto L18;
        if (r3 == 4) goto L16;
        if (r3 == 5) goto L14;
        return null;
    L14:
        return f39779f;
    L16:
        return f39778e;
    L18:
        return f39777d;
    L20:
        return f39776c;
    L22:
        return f39775b;
    }

    public static EllipticCurveType valueOf(String r3) {
        return (EllipticCurveType) Enum.valueOf(EllipticCurveType.class, r3);
    }

    public static EllipticCurveType[] values() {
        return (EllipticCurveType[]) f39782i.clone();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this == f39780g) goto L7;
        return this.f39783a;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
