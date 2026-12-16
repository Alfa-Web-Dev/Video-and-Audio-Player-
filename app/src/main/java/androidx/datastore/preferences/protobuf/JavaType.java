package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final enum JavaType extends java.lang.Enum<JavaType> {
    private static final /* synthetic */ JavaType[] $VALUES = null;
    public static final JavaType BOOLEAN = null;
    public static final JavaType BYTE_STRING = null;
    public static final JavaType DOUBLE = null;
    public static final JavaType ENUM = null;
    public static final JavaType FLOAT = null;
    public static final JavaType INT = null;
    public static final JavaType LONG = null;
    public static final JavaType MESSAGE = null;
    public static final JavaType STRING = null;
    public static final JavaType VOID = null;
    private final Class<?> boxedType;
    private final Object defaultDefault;
    private final Class<?> type;

    static {
        JavaType r3 = new JavaType("VOID", 0, Void.class, Void.class, null);
        VOID = r3;
        Class r4 = Integer.TYPE;
        JavaType r5 = new JavaType("INT", 1, r4, Integer.class, 0);
        INT = r5;
        JavaType r6 = new JavaType("LONG", 2, Long.TYPE, Long.class, 0L);
        LONG = r6;
        Float r10 = Float.valueOf(0.0f);
        JavaType r7 = new JavaType("FLOAT", 3, Float.TYPE, Float.class, r10);
        FLOAT = r7;
        Double r11 = Double.valueOf(0.0d);
        JavaType r8 = new JavaType("DOUBLE", 4, Double.TYPE, Double.class, r11);
        DOUBLE = r8;
        Boolean r12 = Boolean.FALSE;
        JavaType r9 = new JavaType("BOOLEAN", 5, Boolean.TYPE, Boolean.class, r12);
        BOOLEAN = r9;
        JavaType r13 = new JavaType("STRING", 6, String.class, String.class, "");
        STRING = r13;
        JavaType r14 = new JavaType("BYTE_STRING", 7, ByteString.class, ByteString.class, ByteString.EMPTY);
        BYTE_STRING = r14;
        JavaType r15 = new JavaType("ENUM", 8, r4, Integer.class, null);
        ENUM = r15;
        JavaType r16 = new JavaType("MESSAGE", 9, Object.class, Object.class, null);
        MESSAGE = r16;
        $VALUES = new JavaType[]{r3, r5, r6, r7, r8, r9, r13, r14, r15, r16};
    }

    private JavaType(String r3, int r4, Class r5, Class r6, Object r7) {
        super(r3, r4);
        this.type = r5;
        this.boxedType = r6;
        this.defaultDefault = r7;
    }

    public static JavaType valueOf(String r3) {
        return (JavaType) java.lang.Enum.valueOf(JavaType.class, r3);
    }

    public static JavaType[] values() {
        return (JavaType[]) $VALUES.clone();
    }

    public Class<?> getBoxedType() {
        return this.boxedType;
    }

    public Object getDefaultDefault() {
        return this.defaultDefault;
    }

    public Class<?> getType() {
        return this.type;
    }

    public boolean isValidType(Class<?> r3) {
        return this.type.isAssignableFrom(r3);
    }
}
