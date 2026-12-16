package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.Internal;

/* JADX INFO: loaded from: classes4.dex */
public final enum MlDsaInstance extends Enum<MlDsaInstance> implements Internal.EnumLite {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final MlDsaInstance f39928b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final MlDsaInstance f39929c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final MlDsaInstance f39930d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final MlDsaInstance f39931e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final MlDsaInstance f39932f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Internal.EnumLiteMap f39933g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ MlDsaInstance[] f39934h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39935a;

    private static final class MlDsaInstanceVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Internal.EnumVerifier f39936a = null;

        static {
            f39936a = new MlDsaInstanceVerifier();
        }

        private MlDsaInstanceVerifier() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier
        public boolean isInRange(int r3) {
            if (MlDsaInstance.f(r3) == null) goto L6;
            return true;
        L6:
            return false;
        }
    }

    static {
        f39928b = new MlDsaInstance("ML_DSA_UNKNOWN_INSTANCE", 0, 0);
        f39929c = new MlDsaInstance("ML_DSA_65", 1, 1);
        f39930d = new MlDsaInstance("ML_DSA_87", 2, 2);
        f39931e = new MlDsaInstance("ML_DSA_44", 3, 3);
        f39932f = new MlDsaInstance("UNRECOGNIZED", 4, -1);
        f39934h = d();
        f39933g = new AnonymousClass1();
    }

    private MlDsaInstance(String r3, int r4, int r5) {
        super(r3, r4);
        this.f39935a = r5;
    }

    private static /* synthetic */ MlDsaInstance[] d() {
        return new MlDsaInstance[]{f39928b, f39929c, f39930d, f39931e, f39932f};
    }

    public static MlDsaInstance f(int r3) {
        if (r3 == 0) goto L18;
        if (r3 == 1) goto L16;
        if (r3 == 2) goto L14;
        if (r3 == 3) goto L12;
        return null;
    L12:
        return f39931e;
    L14:
        return f39930d;
    L16:
        return f39929c;
    L18:
        return f39928b;
    }

    public static MlDsaInstance valueOf(String r3) {
        return (MlDsaInstance) Enum.valueOf(MlDsaInstance.class, r3);
    }

    public static MlDsaInstance[] values() {
        return (MlDsaInstance[]) f39934h.clone();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this == f39932f) goto L7;
        return this.f39935a;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
