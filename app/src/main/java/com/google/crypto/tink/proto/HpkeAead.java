package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.Internal;

/* JADX INFO: loaded from: classes4.dex */
public final enum HpkeAead extends Enum<HpkeAead> implements Internal.EnumLite {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HpkeAead f39806b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HpkeAead f39807c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HpkeAead f39808d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HpkeAead f39809e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HpkeAead f39810f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Internal.EnumLiteMap f39811g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ HpkeAead[] f39812h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39813a;

    private static final class HpkeAeadVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Internal.EnumVerifier f39814a = null;

        static {
            f39814a = new HpkeAeadVerifier();
        }

        private HpkeAeadVerifier() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier
        public boolean isInRange(int r3) {
            if (HpkeAead.f(r3) == null) goto L6;
            return true;
        L6:
            return false;
        }
    }

    static {
        f39806b = new HpkeAead("AEAD_UNKNOWN", 0, 0);
        f39807c = new HpkeAead("AES_128_GCM", 1, 1);
        f39808d = new HpkeAead("AES_256_GCM", 2, 2);
        f39809e = new HpkeAead("CHACHA20_POLY1305", 3, 3);
        f39810f = new HpkeAead("UNRECOGNIZED", 4, -1);
        f39812h = d();
        f39811g = new AnonymousClass1();
    }

    private HpkeAead(String r3, int r4, int r5) {
        super(r3, r4);
        this.f39813a = r5;
    }

    private static /* synthetic */ HpkeAead[] d() {
        return new HpkeAead[]{f39806b, f39807c, f39808d, f39809e, f39810f};
    }

    public static HpkeAead f(int r3) {
        if (r3 == 0) goto L18;
        if (r3 == 1) goto L16;
        if (r3 == 2) goto L14;
        if (r3 == 3) goto L12;
        return null;
    L12:
        return f39809e;
    L14:
        return f39808d;
    L16:
        return f39807c;
    L18:
        return f39806b;
    }

    public static HpkeAead valueOf(String r3) {
        return (HpkeAead) Enum.valueOf(HpkeAead.class, r3);
    }

    public static HpkeAead[] values() {
        return (HpkeAead[]) f39812h.clone();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this == f39810f) goto L7;
        return this.f39813a;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
