package com.google.gson;

/* JADX INFO: loaded from: classes4.dex */
public abstract enum FieldNamingPolicy extends Enum<FieldNamingPolicy> implements FieldNamingStrategy {
    private static final /* synthetic */ FieldNamingPolicy[] $VALUES = null;
    public static final FieldNamingPolicy IDENTITY = null;
    public static final FieldNamingPolicy LOWER_CASE_WITH_DASHES = null;
    public static final FieldNamingPolicy LOWER_CASE_WITH_DOTS = null;
    public static final FieldNamingPolicy LOWER_CASE_WITH_UNDERSCORES = null;
    public static final FieldNamingPolicy UPPER_CAMEL_CASE = null;
    public static final FieldNamingPolicy UPPER_CAMEL_CASE_WITH_SPACES = null;
    public static final FieldNamingPolicy UPPER_CASE_WITH_UNDERSCORES = null;

    private static /* synthetic */ FieldNamingPolicy[] $values() {
        return new FieldNamingPolicy[]{IDENTITY, UPPER_CAMEL_CASE, UPPER_CAMEL_CASE_WITH_SPACES, UPPER_CASE_WITH_UNDERSCORES, LOWER_CASE_WITH_UNDERSCORES, LOWER_CASE_WITH_DASHES, LOWER_CASE_WITH_DOTS};
    }

    static {
        final String r3 = "IDENTITY";
        final int r4 = 0;
        IDENTITY = new AnonymousClass1(r3, r4);
        final String r5 = "UPPER_CAMEL_CASE";
        final int r6 = 1;
        UPPER_CAMEL_CASE = new AnonymousClass2(r5, r6);
        final String r7 = "UPPER_CAMEL_CASE_WITH_SPACES";
        final int r8 = 2;
        UPPER_CAMEL_CASE_WITH_SPACES = new AnonymousClass3(r7, r8);
        final String r9 = "UPPER_CASE_WITH_UNDERSCORES";
        final int r10 = 3;
        UPPER_CASE_WITH_UNDERSCORES = new AnonymousClass4(r9, r10);
        final String r11 = "LOWER_CASE_WITH_UNDERSCORES";
        final int r12 = 4;
        LOWER_CASE_WITH_UNDERSCORES = new AnonymousClass5(r11, r12);
        final String r13 = "LOWER_CASE_WITH_DASHES";
        final int r14 = 5;
        LOWER_CASE_WITH_DASHES = new AnonymousClass6(r13, r14);
        final String r15 = "LOWER_CASE_WITH_DOTS";
        final int r16 = 6;
        LOWER_CASE_WITH_DOTS = new AnonymousClass7(r15, r16);
        $VALUES = $values();
    }

    private FieldNamingPolicy(String r3, int r4) {
        super(r3, r4);
    }

    static String separateCamelCase(String r5, char r6) {
        StringBuilder r3 = new StringBuilder();
        int r4 = r5.length();
        int r7 = 0;
    L3:
        if (r7 >= r4) goto L11;
        char r8 = r5.charAt(r7);
        if (Character.isUpperCase(r8) == false) goto L9;
        if (r3.length() == 0) goto L9;
        r3.append(r6);
    L9:
        r3.append(r8);
        r7 = r7 + 1;
        goto L3
    L11:
        return r3.toString();
    }

    static String upperCaseFirstLetter(String r5) {
        int r3 = r5.length();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L16;
        char r6 = r5.charAt(r4);
        if (Character.isLetter(r6) == true) goto L7;
        r4 = r4 + 1;
        goto L3
    L7:
        if (Character.isUpperCase(r6) == true) goto L16;
        char r7 = Character.toUpperCase(r6);
        if (r4 != 0) goto L14;
        return r7 + r5.substring(1);
    L14:
        return r5.substring(0, r4) + r7 + r5.substring(r4 + 1);
    L16:
        return r5;
    }

    public static FieldNamingPolicy valueOf(String r3) {
        return (FieldNamingPolicy) Enum.valueOf(FieldNamingPolicy.class, r3);
    }

    public static FieldNamingPolicy[] values() {
        return (FieldNamingPolicy[]) $VALUES.clone();
    }

    /* synthetic */ FieldNamingPolicy(String r3, int r4, AnonymousClass1 r5) {
        this(r3, r4);
    }
}
