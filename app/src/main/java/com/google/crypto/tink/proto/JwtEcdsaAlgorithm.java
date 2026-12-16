package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.Internal;

/* JADX INFO: loaded from: classes4.dex */
public final enum JwtEcdsaAlgorithm extends Enum<JwtEcdsaAlgorithm> implements Internal.EnumLite {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final JwtEcdsaAlgorithm f39841b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final JwtEcdsaAlgorithm f39842c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final JwtEcdsaAlgorithm f39843d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final JwtEcdsaAlgorithm f39844e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final JwtEcdsaAlgorithm f39845f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Internal.EnumLiteMap f39846g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ JwtEcdsaAlgorithm[] f39847h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39848a;

    private static final class JwtEcdsaAlgorithmVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Internal.EnumVerifier f39849a = null;

        static {
            f39849a = new JwtEcdsaAlgorithmVerifier();
        }

        private JwtEcdsaAlgorithmVerifier() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier
        public boolean isInRange(int r3) {
            if (JwtEcdsaAlgorithm.f(r3) == null) goto L6;
            return true;
        L6:
            return false;
        }
    }

    static {
        f39841b = new JwtEcdsaAlgorithm("ES_UNKNOWN", 0, 0);
        f39842c = new JwtEcdsaAlgorithm("ES256", 1, 1);
        f39843d = new JwtEcdsaAlgorithm("ES384", 2, 2);
        f39844e = new JwtEcdsaAlgorithm("ES512", 3, 3);
        f39845f = new JwtEcdsaAlgorithm("UNRECOGNIZED", 4, -1);
        f39847h = d();
        f39846g = new AnonymousClass1();
    }

    private JwtEcdsaAlgorithm(String r3, int r4, int r5) {
        super(r3, r4);
        this.f39848a = r5;
    }

    private static /* synthetic */ JwtEcdsaAlgorithm[] d() {
        return new JwtEcdsaAlgorithm[]{f39841b, f39842c, f39843d, f39844e, f39845f};
    }

    public static JwtEcdsaAlgorithm f(int r3) {
        if (r3 == 0) goto L18;
        if (r3 == 1) goto L16;
        if (r3 == 2) goto L14;
        if (r3 == 3) goto L12;
        return null;
    L12:
        return f39844e;
    L14:
        return f39843d;
    L16:
        return f39842c;
    L18:
        return f39841b;
    }

    public static JwtEcdsaAlgorithm valueOf(String r3) {
        return (JwtEcdsaAlgorithm) Enum.valueOf(JwtEcdsaAlgorithm.class, r3);
    }

    public static JwtEcdsaAlgorithm[] values() {
        return (JwtEcdsaAlgorithm[]) f39847h.clone();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this == f39845f) goto L7;
        return this.f39848a;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
