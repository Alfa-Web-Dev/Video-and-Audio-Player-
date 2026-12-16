package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.Internal;

/* JADX INFO: loaded from: classes4.dex */
public final enum JwtMlDsaAlgorithm extends Enum<JwtMlDsaAlgorithm> implements Internal.EnumLite {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final JwtMlDsaAlgorithm f39864b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final JwtMlDsaAlgorithm f39865c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final JwtMlDsaAlgorithm f39866d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final JwtMlDsaAlgorithm f39867e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final JwtMlDsaAlgorithm f39868f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Internal.EnumLiteMap f39869g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ JwtMlDsaAlgorithm[] f39870h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39871a;

    private static final class JwtMlDsaAlgorithmVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Internal.EnumVerifier f39872a = null;

        static {
            f39872a = new JwtMlDsaAlgorithmVerifier();
        }

        private JwtMlDsaAlgorithmVerifier() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier
        public boolean isInRange(int r3) {
            if (JwtMlDsaAlgorithm.f(r3) == null) goto L6;
            return true;
        L6:
            return false;
        }
    }

    static {
        f39864b = new JwtMlDsaAlgorithm("ML_DSA_UNKNOWN", 0, 0);
        f39865c = new JwtMlDsaAlgorithm("ML_DSA44", 1, 1);
        f39866d = new JwtMlDsaAlgorithm("ML_DSA65", 2, 2);
        f39867e = new JwtMlDsaAlgorithm("ML_DSA87", 3, 3);
        f39868f = new JwtMlDsaAlgorithm("UNRECOGNIZED", 4, -1);
        f39870h = d();
        f39869g = new AnonymousClass1();
    }

    private JwtMlDsaAlgorithm(String r3, int r4, int r5) {
        super(r3, r4);
        this.f39871a = r5;
    }

    private static /* synthetic */ JwtMlDsaAlgorithm[] d() {
        return new JwtMlDsaAlgorithm[]{f39864b, f39865c, f39866d, f39867e, f39868f};
    }

    public static JwtMlDsaAlgorithm f(int r3) {
        if (r3 == 0) goto L18;
        if (r3 == 1) goto L16;
        if (r3 == 2) goto L14;
        if (r3 == 3) goto L12;
        return null;
    L12:
        return f39867e;
    L14:
        return f39866d;
    L16:
        return f39865c;
    L18:
        return f39864b;
    }

    public static JwtMlDsaAlgorithm valueOf(String r3) {
        return (JwtMlDsaAlgorithm) Enum.valueOf(JwtMlDsaAlgorithm.class, r3);
    }

    public static JwtMlDsaAlgorithm[] values() {
        return (JwtMlDsaAlgorithm[]) f39870h.clone();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this == f39868f) goto L7;
        return this.f39871a;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
