package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.Internal;

/* JADX INFO: loaded from: classes4.dex */
public final enum EcdsaSignatureEncoding extends Enum<EcdsaSignatureEncoding> implements Internal.EnumLite {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EcdsaSignatureEncoding f39758b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EcdsaSignatureEncoding f39759c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EcdsaSignatureEncoding f39760d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EcdsaSignatureEncoding f39761e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Internal.EnumLiteMap f39762f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ EcdsaSignatureEncoding[] f39763g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39764a;

    private static final class EcdsaSignatureEncodingVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Internal.EnumVerifier f39765a = null;

        static {
            f39765a = new EcdsaSignatureEncodingVerifier();
        }

        private EcdsaSignatureEncodingVerifier() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier
        public boolean isInRange(int r3) {
            if (EcdsaSignatureEncoding.f(r3) == null) goto L6;
            return true;
        L6:
            return false;
        }
    }

    static {
        f39758b = new EcdsaSignatureEncoding("UNKNOWN_ENCODING", 0, 0);
        f39759c = new EcdsaSignatureEncoding("IEEE_P1363", 1, 1);
        f39760d = new EcdsaSignatureEncoding("DER", 2, 2);
        f39761e = new EcdsaSignatureEncoding("UNRECOGNIZED", 3, -1);
        f39763g = d();
        f39762f = new AnonymousClass1();
    }

    private EcdsaSignatureEncoding(String r3, int r4, int r5) {
        super(r3, r4);
        this.f39764a = r5;
    }

    private static /* synthetic */ EcdsaSignatureEncoding[] d() {
        return new EcdsaSignatureEncoding[]{f39758b, f39759c, f39760d, f39761e};
    }

    public static EcdsaSignatureEncoding f(int r3) {
        if (r3 == 0) goto L14;
        if (r3 == 1) goto L12;
        if (r3 == 2) goto L10;
        return null;
    L10:
        return f39760d;
    L12:
        return f39759c;
    L14:
        return f39758b;
    }

    public static EcdsaSignatureEncoding valueOf(String r3) {
        return (EcdsaSignatureEncoding) Enum.valueOf(EcdsaSignatureEncoding.class, r3);
    }

    public static EcdsaSignatureEncoding[] values() {
        return (EcdsaSignatureEncoding[]) f39763g.clone();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this == f39761e) goto L7;
        return this.f39764a;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
