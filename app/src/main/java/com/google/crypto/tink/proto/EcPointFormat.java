package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.Internal;

/* JADX INFO: loaded from: classes4.dex */
public final enum EcPointFormat extends Enum<EcPointFormat> implements Internal.EnumLite {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EcPointFormat f39745b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EcPointFormat f39746c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EcPointFormat f39747d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EcPointFormat f39748e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EcPointFormat f39749f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Internal.EnumLiteMap f39750g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ EcPointFormat[] f39751h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39752a;

    private static final class EcPointFormatVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Internal.EnumVerifier f39753a = null;

        static {
            f39753a = new EcPointFormatVerifier();
        }

        private EcPointFormatVerifier() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier
        public boolean isInRange(int r3) {
            if (EcPointFormat.f(r3) == null) goto L6;
            return true;
        L6:
            return false;
        }
    }

    static {
        f39745b = new EcPointFormat("UNKNOWN_FORMAT", 0, 0);
        f39746c = new EcPointFormat("UNCOMPRESSED", 1, 1);
        f39747d = new EcPointFormat("COMPRESSED", 2, 2);
        f39748e = new EcPointFormat("DO_NOT_USE_CRUNCHY_UNCOMPRESSED", 3, 3);
        f39749f = new EcPointFormat("UNRECOGNIZED", 4, -1);
        f39751h = d();
        f39750g = new AnonymousClass1();
    }

    private EcPointFormat(String r3, int r4, int r5) {
        super(r3, r4);
        this.f39752a = r5;
    }

    private static /* synthetic */ EcPointFormat[] d() {
        return new EcPointFormat[]{f39745b, f39746c, f39747d, f39748e, f39749f};
    }

    public static EcPointFormat f(int r3) {
        if (r3 == 0) goto L18;
        if (r3 == 1) goto L16;
        if (r3 == 2) goto L14;
        if (r3 == 3) goto L12;
        return null;
    L12:
        return f39748e;
    L14:
        return f39747d;
    L16:
        return f39746c;
    L18:
        return f39745b;
    }

    public static EcPointFormat valueOf(String r3) {
        return (EcPointFormat) Enum.valueOf(EcPointFormat.class, r3);
    }

    public static EcPointFormat[] values() {
        return (EcPointFormat[]) f39751h.clone();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this == f39749f) goto L7;
        return this.f39752a;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
