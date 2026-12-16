package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final enum Syntax extends java.lang.Enum<Syntax> implements Internal.EnumLite {
    private static final /* synthetic */ Syntax[] $VALUES = null;
    public static final Syntax SYNTAX_EDITIONS = null;
    public static final int SYNTAX_EDITIONS_VALUE = 2;
    public static final Syntax SYNTAX_PROTO2 = null;
    public static final int SYNTAX_PROTO2_VALUE = 0;
    public static final Syntax SYNTAX_PROTO3 = null;
    public static final int SYNTAX_PROTO3_VALUE = 1;
    public static final Syntax UNRECOGNIZED = null;
    private static final Internal.EnumLiteMap<Syntax> internalValueMap = null;
    private final int value;

    private static final class SyntaxVerifier implements Internal.EnumVerifier {
        static final Internal.EnumVerifier INSTANCE = null;

        static {
            INSTANCE = new SyntaxVerifier();
        }

        private SyntaxVerifier() {
        }

        @Override // androidx.datastore.preferences.protobuf.Internal.EnumVerifier
        public boolean isInRange(int r3) {
            if (Syntax.forNumber(r3) == null) goto L6;
            return true;
        L6:
            return false;
        }
    }

    static {
        Syntax r3 = new Syntax("SYNTAX_PROTO2", 0, 0);
        SYNTAX_PROTO2 = r3;
        Syntax r4 = new Syntax("SYNTAX_PROTO3", 1, 1);
        SYNTAX_PROTO3 = r4;
        Syntax r5 = new Syntax("SYNTAX_EDITIONS", 2, 2);
        SYNTAX_EDITIONS = r5;
        Syntax r6 = new Syntax("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r6;
        $VALUES = new Syntax[]{r3, r4, r5, r6};
        internalValueMap = new AnonymousClass1();
    }

    private Syntax(String r3, int r4, int r5) {
        super(r3, r4);
        this.value = r5;
    }

    public static Syntax forNumber(int r3) {
        if (r3 == 0) goto L14;
        if (r3 == 1) goto L12;
        if (r3 == 2) goto L10;
        return null;
    L10:
        return SYNTAX_EDITIONS;
    L12:
        return SYNTAX_PROTO3;
    L14:
        return SYNTAX_PROTO2;
    }

    public static Internal.EnumLiteMap<Syntax> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return SyntaxVerifier.INSTANCE;
    }

    public static Syntax valueOf(String r3) {
        return (Syntax) java.lang.Enum.valueOf(Syntax.class, r3);
    }

    public static Syntax[] values() {
        return (Syntax[]) $VALUES.clone();
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this == UNRECOGNIZED) goto L7;
        return this.value;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static Syntax valueOf(int r3) {
        return forNumber(r3);
    }
}
