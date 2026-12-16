package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.Internal;

/* JADX INFO: loaded from: classes4.dex */
public final enum SlhDsaHashType extends Enum<SlhDsaHashType> implements Internal.EnumLite {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final SlhDsaHashType f39964b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final SlhDsaHashType f39965c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final SlhDsaHashType f39966d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SlhDsaHashType f39967e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Internal.EnumLiteMap f39968f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ SlhDsaHashType[] f39969g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39970a;

    private static final class SlhDsaHashTypeVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Internal.EnumVerifier f39971a = null;

        static {
            f39971a = new SlhDsaHashTypeVerifier();
        }

        private SlhDsaHashTypeVerifier() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier
        public boolean isInRange(int r3) {
            if (SlhDsaHashType.f(r3) == null) goto L6;
            return true;
        L6:
            return false;
        }
    }

    static {
        f39964b = new SlhDsaHashType("SLH_DSA_HASH_TYPE_UNSPECIFIED", 0, 0);
        f39965c = new SlhDsaHashType("SHA2", 1, 1);
        f39966d = new SlhDsaHashType("SHAKE", 2, 2);
        f39967e = new SlhDsaHashType("UNRECOGNIZED", 3, -1);
        f39969g = d();
        f39968f = new AnonymousClass1();
    }

    private SlhDsaHashType(String r3, int r4, int r5) {
        super(r3, r4);
        this.f39970a = r5;
    }

    private static /* synthetic */ SlhDsaHashType[] d() {
        return new SlhDsaHashType[]{f39964b, f39965c, f39966d, f39967e};
    }

    public static SlhDsaHashType f(int r3) {
        if (r3 == 0) goto L14;
        if (r3 == 1) goto L12;
        if (r3 == 2) goto L10;
        return null;
    L10:
        return f39966d;
    L12:
        return f39965c;
    L14:
        return f39964b;
    }

    public static SlhDsaHashType valueOf(String r3) {
        return (SlhDsaHashType) Enum.valueOf(SlhDsaHashType.class, r3);
    }

    public static SlhDsaHashType[] values() {
        return (SlhDsaHashType[]) f39969g.clone();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this == f39967e) goto L7;
        return this.f39970a;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
