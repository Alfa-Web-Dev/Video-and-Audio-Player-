package com.google.gson;

/* JADX INFO: loaded from: classes4.dex */
public abstract enum LongSerializationPolicy extends Enum<LongSerializationPolicy> {
    private static final /* synthetic */ LongSerializationPolicy[] $VALUES = null;
    public static final LongSerializationPolicy DEFAULT = null;
    public static final LongSerializationPolicy STRING = null;

    private static /* synthetic */ LongSerializationPolicy[] $values() {
        return new LongSerializationPolicy[]{DEFAULT, STRING};
    }

    static {
        final String r3 = "DEFAULT";
        final int r4 = 0;
        DEFAULT = new AnonymousClass1(r3, r4);
        final String r5 = "STRING";
        final int r6 = 1;
        STRING = new AnonymousClass2(r5, r6);
        $VALUES = $values();
    }

    private LongSerializationPolicy(String r3, int r4) {
        super(r3, r4);
    }

    public static LongSerializationPolicy valueOf(String r3) {
        return (LongSerializationPolicy) Enum.valueOf(LongSerializationPolicy.class, r3);
    }

    public static LongSerializationPolicy[] values() {
        return (LongSerializationPolicy[]) $VALUES.clone();
    }

    public abstract JsonElement serialize(Long r3);

    /* synthetic */ LongSerializationPolicy(String r3, int r4, AnonymousClass1 r5) {
        this(r3, r4);
    }
}
