package com.google.gson;

/* JADX INFO: loaded from: classes4.dex */
public abstract enum ToNumberPolicy extends Enum<ToNumberPolicy> implements ToNumberStrategy {
    private static final /* synthetic */ ToNumberPolicy[] $VALUES = null;
    public static final ToNumberPolicy BIG_DECIMAL = null;
    public static final ToNumberPolicy DOUBLE = null;
    public static final ToNumberPolicy LAZILY_PARSED_NUMBER = null;
    public static final ToNumberPolicy LONG_OR_DOUBLE = null;

    private static /* synthetic */ ToNumberPolicy[] $values() {
        return new ToNumberPolicy[]{DOUBLE, LAZILY_PARSED_NUMBER, LONG_OR_DOUBLE, BIG_DECIMAL};
    }

    static {
        final String r3 = "DOUBLE";
        final int r4 = 0;
        DOUBLE = new AnonymousClass1(r3, r4);
        final String r5 = "LAZILY_PARSED_NUMBER";
        final int r6 = 1;
        LAZILY_PARSED_NUMBER = new AnonymousClass2(r5, r6);
        final String r7 = "LONG_OR_DOUBLE";
        final int r8 = 2;
        LONG_OR_DOUBLE = new AnonymousClass3(r7, r8);
        final String r9 = "BIG_DECIMAL";
        final int r10 = 3;
        BIG_DECIMAL = new AnonymousClass4(r9, r10);
        $VALUES = $values();
    }

    private ToNumberPolicy(String r3, int r4) {
        super(r3, r4);
    }

    public static ToNumberPolicy valueOf(String r3) {
        return (ToNumberPolicy) Enum.valueOf(ToNumberPolicy.class, r3);
    }

    public static ToNumberPolicy[] values() {
        return (ToNumberPolicy[]) $VALUES.clone();
    }

    /* synthetic */ ToNumberPolicy(String r3, int r4, AnonymousClass1 r5) {
        this(r3, r4);
    }
}
