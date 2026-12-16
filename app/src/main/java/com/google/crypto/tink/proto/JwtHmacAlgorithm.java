package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.Internal;

/* JADX INFO: loaded from: classes4.dex */
public final enum JwtHmacAlgorithm extends Enum<JwtHmacAlgorithm> implements Internal.EnumLite {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final JwtHmacAlgorithm f39853b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final JwtHmacAlgorithm f39854c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final JwtHmacAlgorithm f39855d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final JwtHmacAlgorithm f39856e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final JwtHmacAlgorithm f39857f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Internal.EnumLiteMap f39858g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ JwtHmacAlgorithm[] f39859h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39860a;

    private static final class JwtHmacAlgorithmVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Internal.EnumVerifier f39861a = null;

        static {
            f39861a = new JwtHmacAlgorithmVerifier();
        }

        private JwtHmacAlgorithmVerifier() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier
        public boolean isInRange(int r3) {
            if (JwtHmacAlgorithm.f(r3) == null) goto L6;
            return true;
        L6:
            return false;
        }
    }

    static {
        f39853b = new JwtHmacAlgorithm("HS_UNKNOWN", 0, 0);
        f39854c = new JwtHmacAlgorithm("HS256", 1, 1);
        f39855d = new JwtHmacAlgorithm("HS384", 2, 2);
        f39856e = new JwtHmacAlgorithm("HS512", 3, 3);
        f39857f = new JwtHmacAlgorithm("UNRECOGNIZED", 4, -1);
        f39859h = d();
        f39858g = new AnonymousClass1();
    }

    private JwtHmacAlgorithm(String r3, int r4, int r5) {
        super(r3, r4);
        this.f39860a = r5;
    }

    private static /* synthetic */ JwtHmacAlgorithm[] d() {
        return new JwtHmacAlgorithm[]{f39853b, f39854c, f39855d, f39856e, f39857f};
    }

    public static JwtHmacAlgorithm f(int r3) {
        if (r3 == 0) goto L18;
        if (r3 == 1) goto L16;
        if (r3 == 2) goto L14;
        if (r3 == 3) goto L12;
        return null;
    L12:
        return f39856e;
    L14:
        return f39855d;
    L16:
        return f39854c;
    L18:
        return f39853b;
    }

    public static JwtHmacAlgorithm valueOf(String r3) {
        return (JwtHmacAlgorithm) Enum.valueOf(JwtHmacAlgorithm.class, r3);
    }

    public static JwtHmacAlgorithm[] values() {
        return (JwtHmacAlgorithm[]) f39859h.clone();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this == f39857f) goto L7;
        return this.f39860a;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
