package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.Internal;

/* JADX INFO: loaded from: classes4.dex */
public final enum KeyStatusType extends Enum<KeyStatusType> implements Internal.EnumLite {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final KeyStatusType f39911b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final KeyStatusType f39912c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final KeyStatusType f39913d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final KeyStatusType f39914e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final KeyStatusType f39915f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Internal.EnumLiteMap f39916g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ KeyStatusType[] f39917h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39918a;

    private static final class KeyStatusTypeVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Internal.EnumVerifier f39919a = null;

        static {
            f39919a = new KeyStatusTypeVerifier();
        }

        private KeyStatusTypeVerifier() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier
        public boolean isInRange(int r3) {
            if (KeyStatusType.f(r3) == null) goto L6;
            return true;
        L6:
            return false;
        }
    }

    static {
        f39911b = new KeyStatusType("UNKNOWN_STATUS", 0, 0);
        f39912c = new KeyStatusType("ENABLED", 1, 1);
        f39913d = new KeyStatusType("DISABLED", 2, 2);
        f39914e = new KeyStatusType("DESTROYED", 3, 3);
        f39915f = new KeyStatusType("UNRECOGNIZED", 4, -1);
        f39917h = d();
        f39916g = new AnonymousClass1();
    }

    private KeyStatusType(String r3, int r4, int r5) {
        super(r3, r4);
        this.f39918a = r5;
    }

    private static /* synthetic */ KeyStatusType[] d() {
        return new KeyStatusType[]{f39911b, f39912c, f39913d, f39914e, f39915f};
    }

    public static KeyStatusType f(int r3) {
        if (r3 == 0) goto L18;
        if (r3 == 1) goto L16;
        if (r3 == 2) goto L14;
        if (r3 == 3) goto L12;
        return null;
    L12:
        return f39914e;
    L14:
        return f39913d;
    L16:
        return f39912c;
    L18:
        return f39911b;
    }

    public static KeyStatusType valueOf(String r3) {
        return (KeyStatusType) Enum.valueOf(KeyStatusType.class, r3);
    }

    public static KeyStatusType[] values() {
        return (KeyStatusType[]) f39917h.clone();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this == f39915f) goto L7;
        return this.f39918a;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
