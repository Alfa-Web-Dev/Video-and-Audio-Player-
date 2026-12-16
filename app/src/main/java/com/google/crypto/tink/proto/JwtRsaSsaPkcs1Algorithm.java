package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.Internal;

/* JADX INFO: loaded from: classes4.dex */
public final enum JwtRsaSsaPkcs1Algorithm extends Enum<JwtRsaSsaPkcs1Algorithm> implements Internal.EnumLite {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final JwtRsaSsaPkcs1Algorithm f39876b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final JwtRsaSsaPkcs1Algorithm f39877c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final JwtRsaSsaPkcs1Algorithm f39878d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final JwtRsaSsaPkcs1Algorithm f39879e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final JwtRsaSsaPkcs1Algorithm f39880f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Internal.EnumLiteMap f39881g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ JwtRsaSsaPkcs1Algorithm[] f39882h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39883a;

    private static final class JwtRsaSsaPkcs1AlgorithmVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Internal.EnumVerifier f39884a = null;

        static {
            f39884a = new JwtRsaSsaPkcs1AlgorithmVerifier();
        }

        private JwtRsaSsaPkcs1AlgorithmVerifier() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier
        public boolean isInRange(int r3) {
            if (JwtRsaSsaPkcs1Algorithm.f(r3) == null) goto L6;
            return true;
        L6:
            return false;
        }
    }

    static {
        f39876b = new JwtRsaSsaPkcs1Algorithm("RS_UNKNOWN", 0, 0);
        f39877c = new JwtRsaSsaPkcs1Algorithm("RS256", 1, 1);
        f39878d = new JwtRsaSsaPkcs1Algorithm("RS384", 2, 2);
        f39879e = new JwtRsaSsaPkcs1Algorithm("RS512", 3, 3);
        f39880f = new JwtRsaSsaPkcs1Algorithm("UNRECOGNIZED", 4, -1);
        f39882h = d();
        f39881g = new AnonymousClass1();
    }

    private JwtRsaSsaPkcs1Algorithm(String r3, int r4, int r5) {
        super(r3, r4);
        this.f39883a = r5;
    }

    private static /* synthetic */ JwtRsaSsaPkcs1Algorithm[] d() {
        return new JwtRsaSsaPkcs1Algorithm[]{f39876b, f39877c, f39878d, f39879e, f39880f};
    }

    public static JwtRsaSsaPkcs1Algorithm f(int r3) {
        if (r3 == 0) goto L18;
        if (r3 == 1) goto L16;
        if (r3 == 2) goto L14;
        if (r3 == 3) goto L12;
        return null;
    L12:
        return f39879e;
    L14:
        return f39878d;
    L16:
        return f39877c;
    L18:
        return f39876b;
    }

    public static JwtRsaSsaPkcs1Algorithm valueOf(String r3) {
        return (JwtRsaSsaPkcs1Algorithm) Enum.valueOf(JwtRsaSsaPkcs1Algorithm.class, r3);
    }

    public static JwtRsaSsaPkcs1Algorithm[] values() {
        return (JwtRsaSsaPkcs1Algorithm[]) f39882h.clone();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this == f39880f) goto L7;
        return this.f39883a;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
