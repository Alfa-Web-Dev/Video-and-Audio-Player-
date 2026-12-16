package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.Internal;

/* JADX INFO: loaded from: classes4.dex */
public final enum SlhDsaSignatureType extends Enum<SlhDsaSignatureType> implements Internal.EnumLite {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final SlhDsaSignatureType f39976b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final SlhDsaSignatureType f39977c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final SlhDsaSignatureType f39978d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SlhDsaSignatureType f39979e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Internal.EnumLiteMap f39980f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ SlhDsaSignatureType[] f39981g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39982a;

    private static final class SlhDsaSignatureTypeVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Internal.EnumVerifier f39983a = null;

        static {
            f39983a = new SlhDsaSignatureTypeVerifier();
        }

        private SlhDsaSignatureTypeVerifier() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier
        public boolean isInRange(int r3) {
            if (SlhDsaSignatureType.f(r3) == null) goto L6;
            return true;
        L6:
            return false;
        }
    }

    static {
        f39976b = new SlhDsaSignatureType("SLH_DSA_SIGNATURE_TYPE_UNSPECIFIED", 0, 0);
        f39977c = new SlhDsaSignatureType("FAST_SIGNING", 1, 1);
        f39978d = new SlhDsaSignatureType("SMALL_SIGNATURE", 2, 2);
        f39979e = new SlhDsaSignatureType("UNRECOGNIZED", 3, -1);
        f39981g = d();
        f39980f = new AnonymousClass1();
    }

    private SlhDsaSignatureType(String r3, int r4, int r5) {
        super(r3, r4);
        this.f39982a = r5;
    }

    private static /* synthetic */ SlhDsaSignatureType[] d() {
        return new SlhDsaSignatureType[]{f39976b, f39977c, f39978d, f39979e};
    }

    public static SlhDsaSignatureType f(int r3) {
        if (r3 == 0) goto L14;
        if (r3 == 1) goto L12;
        if (r3 == 2) goto L10;
        return null;
    L10:
        return f39978d;
    L12:
        return f39977c;
    L14:
        return f39976b;
    }

    public static SlhDsaSignatureType valueOf(String r3) {
        return (SlhDsaSignatureType) Enum.valueOf(SlhDsaSignatureType.class, r3);
    }

    public static SlhDsaSignatureType[] values() {
        return (SlhDsaSignatureType[]) f39981g.clone();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this == f39979e) goto L7;
        return this.f39982a;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
