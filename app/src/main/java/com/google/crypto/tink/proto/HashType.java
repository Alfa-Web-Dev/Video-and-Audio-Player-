package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.Internal;

/* JADX INFO: loaded from: classes4.dex */
public final enum HashType extends Enum<HashType> implements Internal.EnumLite {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashType f39786b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashType f39787c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashType f39788d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HashType f39789e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HashType f39790f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final HashType f39791g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final HashType f39792h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Internal.EnumLiteMap f39793i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ HashType[] f39794j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39795a;

    private static final class HashTypeVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Internal.EnumVerifier f39796a = null;

        static {
            f39796a = new HashTypeVerifier();
        }

        private HashTypeVerifier() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier
        public boolean isInRange(int r3) {
            if (HashType.f(r3) == null) goto L6;
            return true;
        L6:
            return false;
        }
    }

    static {
        f39786b = new HashType("UNKNOWN_HASH", 0, 0);
        f39787c = new HashType("SHA1", 1, 1);
        f39788d = new HashType("SHA384", 2, 2);
        f39789e = new HashType("SHA256", 3, 3);
        f39790f = new HashType("SHA512", 4, 4);
        f39791g = new HashType("SHA224", 5, 5);
        f39792h = new HashType("UNRECOGNIZED", 6, -1);
        f39794j = d();
        f39793i = new AnonymousClass1();
    }

    private HashType(String r3, int r4, int r5) {
        super(r3, r4);
        this.f39795a = r5;
    }

    private static /* synthetic */ HashType[] d() {
        return new HashType[]{f39786b, f39787c, f39788d, f39789e, f39790f, f39791g, f39792h};
    }

    public static HashType f(int r3) {
        if (r3 == 0) goto L26;
        if (r3 == 1) goto L24;
        if (r3 == 2) goto L22;
        if (r3 == 3) goto L20;
        if (r3 == 4) goto L18;
        if (r3 == 5) goto L16;
        return null;
    L16:
        return f39791g;
    L18:
        return f39790f;
    L20:
        return f39789e;
    L22:
        return f39788d;
    L24:
        return f39787c;
    L26:
        return f39786b;
    }

    public static HashType valueOf(String r3) {
        return (HashType) Enum.valueOf(HashType.class, r3);
    }

    public static HashType[] values() {
        return (HashType[]) f39794j.clone();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this == f39792h) goto L7;
        return this.f39795a;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
