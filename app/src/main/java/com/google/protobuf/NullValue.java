package com.google.protobuf;

/* JADX INFO: loaded from: classes5.dex */
public final enum NullValue extends java.lang.Enum<NullValue> implements Internal.EnumLite {
    private static final /* synthetic */ NullValue[] $VALUES = null;
    public static final NullValue NULL_VALUE = null;
    public static final int NULL_VALUE_VALUE = 0;
    public static final NullValue UNRECOGNIZED = null;
    private static final Internal.EnumLiteMap<NullValue> internalValueMap = null;
    private final int value;

    private static final class NullValueVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Internal.EnumVerifier f45353a = null;

        static {
            f45353a = new NullValueVerifier();
        }

        private NullValueVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int r3) {
            if (NullValue.forNumber(r3) == null) goto L6;
            return true;
        L6:
            return false;
        }
    }

    static {
        NullValue r3 = new NullValue("NULL_VALUE", 0, 0);
        NULL_VALUE = r3;
        NullValue r4 = new NullValue("UNRECOGNIZED", 1, -1);
        UNRECOGNIZED = r4;
        $VALUES = new NullValue[]{r3, r4};
        internalValueMap = new AnonymousClass1();
    }

    private NullValue(String r3, int r4, int r5) {
        super(r3, r4);
        this.value = r5;
    }

    public static NullValue forNumber(int r3) {
        if (r3 == 0) goto L6;
        return null;
    L6:
        return NULL_VALUE;
    }

    public static Internal.EnumLiteMap<NullValue> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return NullValueVerifier.f45353a;
    }

    public static NullValue valueOf(String r3) {
        return (NullValue) java.lang.Enum.valueOf(NullValue.class, r3);
    }

    public static NullValue[] values() {
        return (NullValue[]) $VALUES.clone();
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this == UNRECOGNIZED) goto L7;
        return this.value;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static NullValue valueOf(int r3) {
        return forNumber(r3);
    }
}
