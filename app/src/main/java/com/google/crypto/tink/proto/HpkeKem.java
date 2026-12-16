package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.Internal;

/* JADX INFO: loaded from: classes4.dex */
public final enum HpkeKem extends Enum<HpkeKem> implements Internal.EnumLite {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HpkeKem f39824b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HpkeKem f39825c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HpkeKem f39826d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HpkeKem f39827e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HpkeKem f39828f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final HpkeKem f39829g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final HpkeKem f39830h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final HpkeKem f39831i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final HpkeKem f39832j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Internal.EnumLiteMap f39833k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ HpkeKem[] f39834l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39835a;

    private static final class HpkeKemVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Internal.EnumVerifier f39836a = null;

        static {
            f39836a = new HpkeKemVerifier();
        }

        private HpkeKemVerifier() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier
        public boolean isInRange(int r3) {
            if (HpkeKem.f(r3) == null) goto L6;
            return true;
        L6:
            return false;
        }
    }

    static {
        f39824b = new HpkeKem("KEM_UNKNOWN", 0, 0);
        f39825c = new HpkeKem("DHKEM_X25519_HKDF_SHA256", 1, 1);
        f39826d = new HpkeKem("DHKEM_P256_HKDF_SHA256", 2, 2);
        f39827e = new HpkeKem("DHKEM_P384_HKDF_SHA384", 3, 3);
        f39828f = new HpkeKem("DHKEM_P521_HKDF_SHA512", 4, 4);
        f39829g = new HpkeKem("X_WING", 5, 5);
        f39830h = new HpkeKem("ML_KEM768", 6, 6);
        f39831i = new HpkeKem("ML_KEM1024", 7, 7);
        f39832j = new HpkeKem("UNRECOGNIZED", 8, -1);
        f39834l = d();
        f39833k = new AnonymousClass1();
    }

    private HpkeKem(String r3, int r4, int r5) {
        super(r3, r4);
        this.f39835a = r5;
    }

    private static /* synthetic */ HpkeKem[] d() {
        return new HpkeKem[]{f39824b, f39825c, f39826d, f39827e, f39828f, f39829g, f39830h, f39831i, f39832j};
    }

    public static HpkeKem f(int r3) {
        switch(r3) {
            case 0: goto L20;
            case 1: goto L18;
            case 2: goto L16;
            case 3: goto L14;
            case 4: goto L12;
            case 5: goto L10;
            case 6: goto L8;
            case 7: goto L6;
            default: goto L3;
        };
    L3:
        return null;
    L6:
        return f39831i;
    L8:
        return f39830h;
    L10:
        return f39829g;
    L12:
        return f39828f;
    L14:
        return f39827e;
    L16:
        return f39826d;
    L18:
        return f39825c;
    L20:
        return f39824b;
    }

    public static HpkeKem valueOf(String r3) {
        return (HpkeKem) Enum.valueOf(HpkeKem.class, r3);
    }

    public static HpkeKem[] values() {
        return (HpkeKem[]) f39834l.clone();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this == f39832j) goto L7;
        return this.f39835a;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
