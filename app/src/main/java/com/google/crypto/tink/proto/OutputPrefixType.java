package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.Internal;

/* JADX INFO: loaded from: classes4.dex */
public final enum OutputPrefixType extends Enum<OutputPrefixType> implements Internal.EnumLite {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final OutputPrefixType f39941b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final OutputPrefixType f39942c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final OutputPrefixType f39943d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final OutputPrefixType f39944e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final OutputPrefixType f39945f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final OutputPrefixType f39946g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final OutputPrefixType f39947h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Internal.EnumLiteMap f39948i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ OutputPrefixType[] f39949j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39950a;

    private static final class OutputPrefixTypeVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Internal.EnumVerifier f39951a = null;

        static {
            f39951a = new OutputPrefixTypeVerifier();
        }

        private OutputPrefixTypeVerifier() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier
        public boolean isInRange(int r3) {
            if (OutputPrefixType.f(r3) == null) goto L6;
            return true;
        L6:
            return false;
        }
    }

    static {
        f39941b = new OutputPrefixType("UNKNOWN_PREFIX", 0, 0);
        f39942c = new OutputPrefixType("TINK", 1, 1);
        f39943d = new OutputPrefixType("LEGACY", 2, 2);
        f39944e = new OutputPrefixType("RAW", 3, 3);
        f39945f = new OutputPrefixType("CRUNCHY", 4, 4);
        f39946g = new OutputPrefixType("WITH_ID_REQUIREMENT", 5, 5);
        f39947h = new OutputPrefixType("UNRECOGNIZED", 6, -1);
        f39949j = d();
        f39948i = new AnonymousClass1();
    }

    private OutputPrefixType(String r3, int r4, int r5) {
        super(r3, r4);
        this.f39950a = r5;
    }

    private static /* synthetic */ OutputPrefixType[] d() {
        return new OutputPrefixType[]{f39941b, f39942c, f39943d, f39944e, f39945f, f39946g, f39947h};
    }

    public static OutputPrefixType f(int r3) {
        if (r3 == 0) goto L26;
        if (r3 == 1) goto L24;
        if (r3 == 2) goto L22;
        if (r3 == 3) goto L20;
        if (r3 == 4) goto L18;
        if (r3 == 5) goto L16;
        return null;
    L16:
        return f39946g;
    L18:
        return f39945f;
    L20:
        return f39944e;
    L22:
        return f39943d;
    L24:
        return f39942c;
    L26:
        return f39941b;
    }

    public static OutputPrefixType valueOf(String r3) {
        return (OutputPrefixType) Enum.valueOf(OutputPrefixType.class, r3);
    }

    public static OutputPrefixType[] values() {
        return (OutputPrefixType[]) f39949j.clone();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this == f39947h) goto L7;
        return this.f39950a;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
