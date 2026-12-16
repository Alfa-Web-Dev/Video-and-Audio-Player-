package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.Internal;

/* JADX INFO: loaded from: classes4.dex */
public final enum HpkeKdf extends Enum<HpkeKdf> implements Internal.EnumLite {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HpkeKdf f39815b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HpkeKdf f39816c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HpkeKdf f39817d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HpkeKdf f39818e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HpkeKdf f39819f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Internal.EnumLiteMap f39820g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ HpkeKdf[] f39821h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39822a;

    private static final class HpkeKdfVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Internal.EnumVerifier f39823a = null;

        static {
            f39823a = new HpkeKdfVerifier();
        }

        private HpkeKdfVerifier() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier
        public boolean isInRange(int r3) {
            if (HpkeKdf.f(r3) == null) goto L6;
            return true;
        L6:
            return false;
        }
    }

    static {
        f39815b = new HpkeKdf("KDF_UNKNOWN", 0, 0);
        f39816c = new HpkeKdf("HKDF_SHA256", 1, 1);
        f39817d = new HpkeKdf("HKDF_SHA384", 2, 2);
        f39818e = new HpkeKdf("HKDF_SHA512", 3, 3);
        f39819f = new HpkeKdf("UNRECOGNIZED", 4, -1);
        f39821h = d();
        f39820g = new AnonymousClass1();
    }

    private HpkeKdf(String r3, int r4, int r5) {
        super(r3, r4);
        this.f39822a = r5;
    }

    private static /* synthetic */ HpkeKdf[] d() {
        return new HpkeKdf[]{f39815b, f39816c, f39817d, f39818e, f39819f};
    }

    public static HpkeKdf f(int r3) {
        if (r3 == 0) goto L18;
        if (r3 == 1) goto L16;
        if (r3 == 2) goto L14;
        if (r3 == 3) goto L12;
        return null;
    L12:
        return f39818e;
    L14:
        return f39817d;
    L16:
        return f39816c;
    L18:
        return f39815b;
    }

    public static HpkeKdf valueOf(String r3) {
        return (HpkeKdf) Enum.valueOf(HpkeKdf.class, r3);
    }

    public static HpkeKdf[] values() {
        return (HpkeKdf[]) f39821h.clone();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this == f39819f) goto L7;
        return this.f39822a;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
