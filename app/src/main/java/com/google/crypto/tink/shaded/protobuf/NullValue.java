package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes4.dex */
public final enum NullValue extends java.lang.Enum<NullValue> implements Internal.EnumLite {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final NullValue f40609b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final NullValue f40610c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Internal.EnumLiteMap f40611d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ NullValue[] f40612e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f40613a;

    private static final class NullValueVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Internal.EnumVerifier f40614a = null;

        static {
            f40614a = new NullValueVerifier();
        }

        private NullValueVerifier() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier
        public boolean isInRange(int r3) {
            if (NullValue.f(r3) == null) goto L6;
            return true;
        L6:
            return false;
        }
    }

    static {
        f40609b = new NullValue("NULL_VALUE", 0, 0);
        f40610c = new NullValue("UNRECOGNIZED", 1, -1);
        f40612e = d();
        f40611d = new AnonymousClass1();
    }

    private NullValue(String r3, int r4, int r5) {
        super(r3, r4);
        this.f40613a = r5;
    }

    private static /* synthetic */ NullValue[] d() {
        return new NullValue[]{f40609b, f40610c};
    }

    public static NullValue f(int r3) {
        if (r3 == 0) goto L6;
        return null;
    L6:
        return f40609b;
    }

    public static NullValue valueOf(String r3) {
        return (NullValue) java.lang.Enum.valueOf(NullValue.class, r3);
    }

    public static NullValue[] values() {
        return (NullValue[]) f40612e.clone();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this == f40610c) goto L7;
        return this.f40613a;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
