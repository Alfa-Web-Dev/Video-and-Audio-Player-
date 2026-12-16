package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.Internal;

/* JADX INFO: loaded from: classes4.dex */
public final enum JwtRsaSsaPssAlgorithm extends Enum<JwtRsaSsaPssAlgorithm> implements Internal.EnumLite {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final JwtRsaSsaPssAlgorithm f39888b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final JwtRsaSsaPssAlgorithm f39889c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final JwtRsaSsaPssAlgorithm f39890d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final JwtRsaSsaPssAlgorithm f39891e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final JwtRsaSsaPssAlgorithm f39892f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Internal.EnumLiteMap f39893g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ JwtRsaSsaPssAlgorithm[] f39894h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39895a;

    private static final class JwtRsaSsaPssAlgorithmVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Internal.EnumVerifier f39896a = null;

        static {
            f39896a = new JwtRsaSsaPssAlgorithmVerifier();
        }

        private JwtRsaSsaPssAlgorithmVerifier() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier
        public boolean isInRange(int r3) {
            if (JwtRsaSsaPssAlgorithm.f(r3) == null) goto L6;
            return true;
        L6:
            return false;
        }
    }

    static {
        f39888b = new JwtRsaSsaPssAlgorithm("PS_UNKNOWN", 0, 0);
        f39889c = new JwtRsaSsaPssAlgorithm("PS256", 1, 1);
        f39890d = new JwtRsaSsaPssAlgorithm("PS384", 2, 2);
        f39891e = new JwtRsaSsaPssAlgorithm("PS512", 3, 3);
        f39892f = new JwtRsaSsaPssAlgorithm("UNRECOGNIZED", 4, -1);
        f39894h = d();
        f39893g = new AnonymousClass1();
    }

    private JwtRsaSsaPssAlgorithm(String r3, int r4, int r5) {
        super(r3, r4);
        this.f39895a = r5;
    }

    private static /* synthetic */ JwtRsaSsaPssAlgorithm[] d() {
        return new JwtRsaSsaPssAlgorithm[]{f39888b, f39889c, f39890d, f39891e, f39892f};
    }

    public static JwtRsaSsaPssAlgorithm f(int r3) {
        if (r3 == 0) goto L18;
        if (r3 == 1) goto L16;
        if (r3 == 2) goto L14;
        if (r3 == 3) goto L12;
        return null;
    L12:
        return f39891e;
    L14:
        return f39890d;
    L16:
        return f39889c;
    L18:
        return f39888b;
    }

    public static JwtRsaSsaPssAlgorithm valueOf(String r3) {
        return (JwtRsaSsaPssAlgorithm) Enum.valueOf(JwtRsaSsaPssAlgorithm.class, r3);
    }

    public static JwtRsaSsaPssAlgorithm[] values() {
        return (JwtRsaSsaPssAlgorithm[]) f39894h.clone();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this == f39892f) goto L7;
        return this.f39895a;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
