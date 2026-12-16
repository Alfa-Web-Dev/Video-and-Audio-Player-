package com.google.protobuf;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.TypeVariable;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final enum FieldType extends java.lang.Enum<FieldType> {
    private static final /* synthetic */ FieldType[] $VALUES = null;
    public static final FieldType BOOL = null;
    public static final FieldType BOOL_LIST = null;
    public static final FieldType BOOL_LIST_PACKED = null;
    public static final FieldType BYTES = null;
    public static final FieldType BYTES_LIST = null;
    public static final FieldType DOUBLE = null;
    public static final FieldType DOUBLE_LIST = null;
    public static final FieldType DOUBLE_LIST_PACKED = null;
    private static final java.lang.reflect.Type[] EMPTY_TYPES = null;
    public static final FieldType ENUM = null;
    public static final FieldType ENUM_LIST = null;
    public static final FieldType ENUM_LIST_PACKED = null;
    public static final FieldType FIXED32 = null;
    public static final FieldType FIXED32_LIST = null;
    public static final FieldType FIXED32_LIST_PACKED = null;
    public static final FieldType FIXED64 = null;
    public static final FieldType FIXED64_LIST = null;
    public static final FieldType FIXED64_LIST_PACKED = null;
    public static final FieldType FLOAT = null;
    public static final FieldType FLOAT_LIST = null;
    public static final FieldType FLOAT_LIST_PACKED = null;
    public static final FieldType GROUP = null;
    public static final FieldType GROUP_LIST = null;
    public static final FieldType INT32 = null;
    public static final FieldType INT32_LIST = null;
    public static final FieldType INT32_LIST_PACKED = null;
    public static final FieldType INT64 = null;
    public static final FieldType INT64_LIST = null;
    public static final FieldType INT64_LIST_PACKED = null;
    public static final FieldType MAP = null;
    public static final FieldType MESSAGE = null;
    public static final FieldType MESSAGE_LIST = null;
    public static final FieldType SFIXED32 = null;
    public static final FieldType SFIXED32_LIST = null;
    public static final FieldType SFIXED32_LIST_PACKED = null;
    public static final FieldType SFIXED64 = null;
    public static final FieldType SFIXED64_LIST = null;
    public static final FieldType SFIXED64_LIST_PACKED = null;
    public static final FieldType SINT32 = null;
    public static final FieldType SINT32_LIST = null;
    public static final FieldType SINT32_LIST_PACKED = null;
    public static final FieldType SINT64 = null;
    public static final FieldType SINT64_LIST = null;
    public static final FieldType SINT64_LIST_PACKED = null;
    public static final FieldType STRING = null;
    public static final FieldType STRING_LIST = null;
    public static final FieldType UINT32 = null;
    public static final FieldType UINT32_LIST = null;
    public static final FieldType UINT32_LIST_PACKED = null;
    public static final FieldType UINT64 = null;
    public static final FieldType UINT64_LIST = null;
    public static final FieldType UINT64_LIST_PACKED = null;
    private static final FieldType[] VALUES = null;
    private final Collection collection;
    private final Class<?> elementType;
    private final int id;
    private final JavaType javaType;
    private final boolean primitiveScalar;

    /* JADX INFO: renamed from: com.google.protobuf.FieldType$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45258a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f45259b = null;

        static {
            int[] r3 = new int[JavaType.values().length];
            f45259b = r3;
            r3[JavaType.BYTE_STRING.ordinal()] = 1;     // Catch: NoSuchFieldError -> L13
        L21:
            f45259b[JavaType.MESSAGE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L14
        L23:
            f45259b[JavaType.STRING.ordinal()] = 3;     // Catch: NoSuchFieldError -> L15
        L8:
            int[] r4 = new int[Collection.values().length];
            f45258a = r4;
            r4[Collection.f45263e.ordinal()] = 1;     // Catch: NoSuchFieldError -> L16
        L29:
            f45258a[Collection.f45261c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L17
        L19:
            f45258a[Collection.f45260b.ordinal()] = 3;     // Catch: NoSuchFieldError -> L18
            return;
        }
    }

    static final enum Collection extends java.lang.Enum<Collection> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Collection f45260b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Collection f45261c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Collection f45262d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Collection f45263e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ Collection[] f45264f = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f45265a;

        static {
            Collection r3 = new Collection("SCALAR", 0, false);
            f45260b = r3;
            Collection r4 = new Collection("VECTOR", 1, true);
            f45261c = r4;
            Collection r5 = new Collection("PACKED_VECTOR", 2, true);
            f45262d = r5;
            Collection r6 = new Collection("MAP", 3, false);
            f45263e = r6;
            f45264f = new Collection[]{r3, r4, r5, r6};
        }

        private Collection(String r3, int r4, boolean r5) {
            super(r3, r4);
            this.f45265a = r5;
        }

        public static Collection valueOf(String r3) {
            return (Collection) java.lang.Enum.valueOf(Collection.class, r3);
        }

        public static Collection[] values() {
            return (Collection[]) f45264f.clone();
        }

        public boolean d() {
            return this.f45265a;
        }
    }

    static {
        Collection r5 = Collection.f45260b;
        JavaType r11 = JavaType.DOUBLE;
        FieldType r3 = new FieldType("DOUBLE", 0, 0, r5, r11);
        DOUBLE = r3;
        JavaType r17 = JavaType.FLOAT;
        FieldType r4 = new FieldType("FLOAT", 1, 1, r5, r17);
        FLOAT = r4;
        JavaType r24 = JavaType.LONG;
        FieldType r6 = new FieldType("INT64", 2, 2, r5, r24);
        INT64 = r6;
        FieldType r7 = new FieldType("UINT64", 3, 3, r5, r24);
        UINT64 = r7;
        JavaType r32 = JavaType.INT;
        FieldType r8 = new FieldType("INT32", 4, 4, r5, r32);
        INT32 = r8;
        FieldType r9 = new FieldType("FIXED64", 5, 5, r5, r24);
        FIXED64 = r9;
        FieldType r10 = new FieldType("FIXED32", 6, 6, r5, r32);
        FIXED32 = r10;
        JavaType r41 = JavaType.BOOLEAN;
        FieldType r12 = new FieldType("BOOL", 7, 7, r5, r41);
        BOOL = r12;
        JavaType r48 = JavaType.STRING;
        FieldType r13 = new FieldType("STRING", 8, 8, r5, r48);
        STRING = r13;
        JavaType r14 = JavaType.MESSAGE;
        FieldType r15 = new FieldType("MESSAGE", 9, 9, r5, r14);
        MESSAGE = r15;
        JavaType r16 = JavaType.BYTE_STRING;
        FieldType r18 = new FieldType("BYTES", 10, 10, r5, r16);
        BYTES = r18;
        FieldType r19 = new FieldType("UINT32", 11, 11, r5, r32);
        UINT32 = r19;
        JavaType r70 = JavaType.ENUM;
        FieldType r20 = new FieldType("ENUM", 12, 12, r5, r70);
        ENUM = r20;
        FieldType r21 = new FieldType("SFIXED32", 13, 13, r5, r32);
        SFIXED32 = r21;
        FieldType r22 = new FieldType("SFIXED64", 14, 14, r5, r24);
        SFIXED64 = r22;
        FieldType r110 = new FieldType("SINT32", 15, 15, r5, r32);
        SINT32 = r110;
        FieldType r23 = new FieldType("SINT64", 16, 16, r5, r24);
        SINT64 = r23;
        FieldType r25 = new FieldType("GROUP", 17, 17, r5, r14);
        GROUP = r25;
        Collection r26 = Collection.f45261c;
        FieldType r111 = new FieldType("DOUBLE_LIST", 18, 18, r26, r11);
        DOUBLE_LIST = r111;
        FieldType r27 = new FieldType("FLOAT_LIST", 19, 19, r26, r17);
        FLOAT_LIST = r27;
        FieldType r112 = new FieldType("INT64_LIST", 20, 20, r26, r24);
        INT64_LIST = r112;
        FieldType r113 = new FieldType("UINT64_LIST", 21, 21, r26, r24);
        UINT64_LIST = r113;
        FieldType r28 = new FieldType("INT32_LIST", 22, 22, r26, r32);
        INT32_LIST = r28;
        FieldType r114 = new FieldType("FIXED64_LIST", 23, 23, r26, r24);
        FIXED64_LIST = r114;
        FieldType r29 = new FieldType("FIXED32_LIST", 24, 24, r26, r32);
        FIXED32_LIST = r29;
        FieldType r36 = new FieldType("BOOL_LIST", 25, 25, r26, r41);
        BOOL_LIST = r36;
        FieldType r43 = new FieldType("STRING_LIST", 26, 26, r26, r48);
        STRING_LIST = r43;
        FieldType r50 = new FieldType("MESSAGE_LIST", 27, 27, r26, r14);
        MESSAGE_LIST = r50;
        FieldType r57 = new FieldType("BYTES_LIST", 28, 28, r26, r16);
        BYTES_LIST = r57;
        FieldType r210 = new FieldType("UINT32_LIST", 29, 29, r26, r32);
        UINT32_LIST = r210;
        FieldType r65 = new FieldType("ENUM_LIST", 30, 30, r26, r70);
        ENUM_LIST = r65;
        FieldType r211 = new FieldType("SFIXED32_LIST", 31, 31, r26, r32);
        SFIXED32_LIST = r211;
        FieldType r115 = new FieldType("SFIXED64_LIST", 32, 32, r26, r24);
        SFIXED64_LIST = r115;
        FieldType r212 = new FieldType("SINT32_LIST", 33, 33, r26, r32);
        SINT32_LIST = r212;
        FieldType r116 = new FieldType("SINT64_LIST", 34, 34, r26, r24);
        SINT64_LIST = r116;
        Collection r213 = Collection.f45262d;
        FieldType r37 = new FieldType("DOUBLE_LIST_PACKED", 35, 35, r213, r11);
        DOUBLE_LIST_PACKED = r37;
        FieldType r38 = new FieldType("FLOAT_LIST_PACKED", 36, 36, r213, r17);
        FLOAT_LIST_PACKED = r38;
        FieldType r117 = new FieldType("INT64_LIST_PACKED", 37, 37, r213, r24);
        INT64_LIST_PACKED = r117;
        FieldType r118 = new FieldType("UINT64_LIST_PACKED", 38, 38, r213, r24);
        UINT64_LIST_PACKED = r118;
        FieldType r40 = new FieldType("INT32_LIST_PACKED", 39, 39, r213, r32);
        INT32_LIST_PACKED = r40;
        FieldType r119 = new FieldType("FIXED64_LIST_PACKED", 40, 40, r213, r24);
        FIXED64_LIST_PACKED = r119;
        FieldType r214 = new FieldType("FIXED32_LIST_PACKED", 41, 41, r213, r32);
        FIXED32_LIST_PACKED = r214;
        FieldType r39 = new FieldType("BOOL_LIST_PACKED", 42, 42, r213, r41);
        BOOL_LIST_PACKED = r39;
        FieldType r215 = new FieldType("UINT32_LIST_PACKED", 43, 43, r213, r32);
        UINT32_LIST_PACKED = r215;
        FieldType r66 = new FieldType("ENUM_LIST_PACKED", 44, 44, r213, r70);
        ENUM_LIST_PACKED = r66;
        FieldType r216 = new FieldType("SFIXED32_LIST_PACKED", 45, 45, r213, r32);
        SFIXED32_LIST_PACKED = r216;
        FieldType r120 = new FieldType("SFIXED64_LIST_PACKED", 46, 46, r213, r24);
        SFIXED64_LIST_PACKED = r120;
        FieldType r217 = new FieldType("SINT32_LIST_PACKED", 47, 47, r213, r32);
        SINT32_LIST_PACKED = r217;
        FieldType r121 = new FieldType("SINT64_LIST_PACKED", 48, 48, r213, r24);
        SINT64_LIST_PACKED = r121;
        FieldType r51 = new FieldType("GROUP_LIST", 49, 49, r26, r14);
        GROUP_LIST = r51;
        FieldType r80 = new FieldType("MAP", 50, 50, Collection.f45263e, JavaType.VOID);
        MAP = r80;
        $VALUES = new FieldType[]{r3, r4, r6, r7, r8, r9, r10, r12, r13, r15, r18, r19, r20, r21, r22, r110, r23, r25, r111, r27, r112, r113, r28, r114, r29, r36, r43, r50, r57, r210, r65, r211, r115, r212, r116, r37, r38, r117, r118, r40, r119, r214, r39, r215, r66, r216, r120, r217, r121, r51, r80};
        int r30 = 0;
        EMPTY_TYPES = new java.lang.reflect.Type[0];
        FieldType[] r31 = values();
        VALUES = new FieldType[r31.length];
        int r33 = r31.length;
    L3:
        if (r30 >= r33) goto L5;
        FieldType r34 = r31[r30];
        VALUES[r34.id] = r34;
        r30 = r30 + 1;
        goto L3
    }

    private FieldType(String r3, int r4, int r5, Collection r6, JavaType r7) {
        super(r3, r4);
        this.id = r5;
        this.collection = r6;
        this.javaType = r7;
        int r8 = AnonymousClass1.f45258a[r6.ordinal()];
        boolean r9 = true;
        if (r8 == 1) goto L7;
        if (r8 == 2) goto L6;
        this.elementType = null;
    L9:
        if (r6 != Collection.f45260b) goto L16;
        int r10 = AnonymousClass1.f45259b[r7.ordinal()];
        if (r10 == 1) goto L16;
        if (r10 == 2) goto L16;
        if (r10 == 3) goto L16;
    L17:
        this.primitiveScalar = r9;
        return;
    L16:
        r9 = false;
        goto L17
    L6:
        this.elementType = r7.getBoxedType();
        goto L9
    L7:
        this.elementType = r7.getBoxedType();
        goto L9
    }

    public static FieldType forId(int r3) {
        if (r3 < 0) goto L8;
        FieldType[] r4 = VALUES;
        if (r3 < r4.length) goto L7;
        return null;
    L7:
        return r4[r3];
    L8:
        return null;
    }

    private static java.lang.reflect.Type getGenericSuperList(Class<?> r6) {
        java.lang.reflect.Type[] r3 = r6.getGenericInterfaces();
        int r4 = r3.length;
        int r5 = 0;
    L4:
        if (r5 >= r4) goto L11;
        java.lang.reflect.Type r7 = r3[r5];
        if ((r7 instanceof ParameterizedType) == false) goto L10;
        if (List.class.isAssignableFrom((Class) ((ParameterizedType) r7).getRawType()) == false) goto L10;
        return r7;
    L10:
        r5 = r5 + 1;
        goto L4
    L11:
        java.lang.reflect.Type r8 = r6.getGenericSuperclass();
        if ((r8 instanceof ParameterizedType) == true) goto L14;
        return null;
    L14:
        if (List.class.isAssignableFrom((Class) ((ParameterizedType) r8).getRawType()) == false) goto L22;
        return r8;
    L22:
        return null;
    }

    private static java.lang.reflect.Type getListParameter(Class<?> r8, java.lang.reflect.Type[] r9) {
    L2:
        int r3 = 0;
        if (r8 == List.class) goto L34;
        java.lang.reflect.Type r4 = getGenericSuperList(r8);
        if ((r4 instanceof ParameterizedType) == true) goto L6;
        r9 = EMPTY_TYPES;
        Class<?>[] r5 = r8.getInterfaces();
        int r6 = r5.length;
    L27:
        if (r3 >= r6) goto L32;
        Class<?> r7 = r5[r3];
        if (List.class.isAssignableFrom(r7) == true) goto L30;
        r3 = r3 + 1;
        goto L27
    L30:
        r8 = r7;
        goto L2
    L32:
        r8 = r8.getSuperclass();
        goto L2
    L6:
        ParameterizedType r10 = (ParameterizedType) r4;
        java.lang.reflect.Type[] r11 = r10.getActualTypeArguments();
        int r12 = 0;
    L8:
        if (r12 >= r11.length) goto L25;
        java.lang.reflect.Type r13 = r11[r12];
        if ((r13 instanceof TypeVariable) == false) goto L24;
        TypeVariable<Class<?>>[] r14 = r8.getTypeParameters();
        if (r9.length != r14.length) goto L23;
        int r15 = 0;
    L15:
        if (r15 >= r14.length) goto L21;
        if (r13 == r14[r15]) goto L18;
        r15 = r15 + 1;
        goto L15
    L18:
        r11[r12] = r9[r15];
        goto L24
    L21:
        throw new RuntimeException("Unable to find replacement for " + r13);
    L23:
        throw new RuntimeException("Type array mismatch");
    L24:
        r12 = r12 + 1;
        goto L8
    L25:
        r8 = (Class) r10.getRawType();
        r9 = r11;
        goto L2
    L34:
        if (r9.length != 1) goto L38;
        return r9[0];
    L38:
        throw new RuntimeException("Unable to identify parameter type for List<T>");
    }

    private boolean isValidForList(java.lang.reflect.Field r4) {
        Class<?> r3 = r4.getType();
        if (this.javaType.getType().isAssignableFrom(r3) == true) goto L6;
        return false;
    L6:
        java.lang.reflect.Type[] r5 = EMPTY_TYPES;
        if ((r4.getGenericType() instanceof ParameterizedType) == false) goto L9;
        r5 = ((ParameterizedType) r4.getGenericType()).getActualTypeArguments();
    L9:
        java.lang.reflect.Type r6 = getListParameter(r3, r5);
        if ((r6 instanceof Class) == true) goto L14;
        return true;
    L14:
        return this.elementType.isAssignableFrom((Class) r6);
    }

    public static FieldType valueOf(String r3) {
        return (FieldType) java.lang.Enum.valueOf(FieldType.class, r3);
    }

    public static FieldType[] values() {
        return (FieldType[]) $VALUES.clone();
    }

    public JavaType getJavaType() {
        return this.javaType;
    }

    public int id() {
        return this.id;
    }

    public boolean isList() {
        return this.collection.d();
    }

    public boolean isMap() {
        if (this.collection != Collection.f45263e) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isPacked() {
        return Collection.f45262d.equals(this.collection);
    }

    public boolean isPrimitiveScalar() {
        return this.primitiveScalar;
    }

    public boolean isScalar() {
        if (this.collection != Collection.f45260b) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isValidForField(java.lang.reflect.Field r3) {
        if (Collection.f45261c.equals(this.collection) == false) goto L7;
        return isValidForList(r3);
    L7:
        return this.javaType.getType().isAssignableFrom(r3.getType());
    }
}
