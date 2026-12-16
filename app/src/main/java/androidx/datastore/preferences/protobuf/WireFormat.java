package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class WireFormat {
    static final int FIXED32_SIZE = 4;
    static final int FIXED64_SIZE = 8;
    static final int MAX_VARINT32_SIZE = 5;
    static final int MAX_VARINT64_SIZE = 10;
    static final int MAX_VARINT_SIZE = 10;
    static final int MESSAGE_SET_ITEM = 1;
    static final int MESSAGE_SET_ITEM_END_TAG = 0;
    static final int MESSAGE_SET_ITEM_TAG = 0;
    static final int MESSAGE_SET_MESSAGE = 3;
    static final int MESSAGE_SET_MESSAGE_TAG = 0;
    static final int MESSAGE_SET_TYPE_ID = 2;
    static final int MESSAGE_SET_TYPE_ID_TAG = 0;
    static final int TAG_TYPE_BITS = 3;
    static final int TAG_TYPE_MASK = 7;
    public static final int WIRETYPE_END_GROUP = 4;
    public static final int WIRETYPE_FIXED32 = 5;
    public static final int WIRETYPE_FIXED64 = 1;
    public static final int WIRETYPE_LENGTH_DELIMITED = 2;
    public static final int WIRETYPE_START_GROUP = 3;
    public static final int WIRETYPE_VARINT = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.WireFormat$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType = null;

        static {
            int[] r3 = new int[FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = r3;
            r3[FieldType.DOUBLE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L22
        L62:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.FLOAT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L23
        L46:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.INT64.ordinal()] = 3;     // Catch: NoSuchFieldError -> L24
        L58:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.UINT64.ordinal()] = 4;     // Catch: NoSuchFieldError -> L25
        L64:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.INT32.ordinal()] = 5;     // Catch: NoSuchFieldError -> L26
        L48:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.FIXED64.ordinal()] = 6;     // Catch: NoSuchFieldError -> L27
        L52:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.FIXED32.ordinal()] = 7;     // Catch: NoSuchFieldError -> L28
        L74:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.BOOL.ordinal()] = 8;     // Catch: NoSuchFieldError -> L29
        L42:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.BYTES.ordinal()] = 9;     // Catch: NoSuchFieldError -> L30
        L68:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.UINT32.ordinal()] = 10;     // Catch: NoSuchFieldError -> L31
        L70:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.SFIXED32.ordinal()] = 11;     // Catch: NoSuchFieldError -> L32
        L54:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.SFIXED64.ordinal()] = 12;     // Catch: NoSuchFieldError -> L33
        L60:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.SINT32.ordinal()] = 13;     // Catch: NoSuchFieldError -> L34
        L44:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.SINT64.ordinal()] = 14;     // Catch: NoSuchFieldError -> L35
        L50:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.STRING.ordinal()] = 15;     // Catch: NoSuchFieldError -> L36
        L72:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.GROUP.ordinal()] = 16;     // Catch: NoSuchFieldError -> L37
        L40:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.MESSAGE.ordinal()] = 17;     // Catch: NoSuchFieldError -> L38
        L66:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[FieldType.ENUM.ordinal()] = 18;     // Catch: NoSuchFieldError -> L39
            return;
        }
    }

    public static enum FieldType extends java.lang.Enum<FieldType> {
        private static final /* synthetic */ FieldType[] $VALUES = null;
        public static final FieldType BOOL = null;
        public static final FieldType BYTES = null;
        public static final FieldType DOUBLE = null;
        public static final FieldType ENUM = null;
        public static final FieldType FIXED32 = null;
        public static final FieldType FIXED64 = null;
        public static final FieldType FLOAT = null;
        public static final FieldType GROUP = null;
        public static final FieldType INT32 = null;
        public static final FieldType INT64 = null;
        public static final FieldType MESSAGE = null;
        public static final FieldType SFIXED32 = null;
        public static final FieldType SFIXED64 = null;
        public static final FieldType SINT32 = null;
        public static final FieldType SINT64 = null;
        public static final FieldType STRING = null;
        public static final FieldType UINT32 = null;
        public static final FieldType UINT64 = null;
        private final JavaType javaType;
        private final int wireType;

        static {
            FieldType r3 = new FieldType("DOUBLE", 0, JavaType.DOUBLE, 1);
            DOUBLE = r3;
            FieldType r4 = new FieldType("FLOAT", 1, JavaType.FLOAT, 5);
            FLOAT = r4;
            JavaType r5 = JavaType.LONG;
            final int r8 = 2;
            FieldType r6 = new FieldType("INT64", 2, r5, 0);
            INT64 = r6;
            final int r10 = 3;
            FieldType r7 = new FieldType("UINT64", 3, r5, 0);
            UINT64 = r7;
            JavaType r11 = JavaType.INT;
            FieldType r9 = new FieldType("INT32", 4, r11, 0);
            INT32 = r9;
            FieldType r12 = new FieldType("FIXED64", 5, r5, 1);
            FIXED64 = r12;
            FieldType r14 = new FieldType("FIXED32", 6, r11, 5);
            FIXED32 = r14;
            FieldType r15 = new FieldType("BOOL", 7, JavaType.BOOLEAN, 0);
            BOOL = r15;
            final JavaType r13 = JavaType.STRING;
            final String r16 = "STRING";
            final int r17 = 8;
            FieldType r18 = new AnonymousClass1(r16, r17, r13, r8);
            STRING = r18;
            final JavaType r19 = JavaType.MESSAGE;
            final String r20 = "GROUP";
            final int r21 = 9;
            FieldType r22 = new AnonymousClass2(r20, r21, r19, r10);
            GROUP = r22;
            final String r23 = "MESSAGE";
            final int r110 = 10;
            final int r24 = 2;
            FieldType r25 = new AnonymousClass3(r23, r110, r19, r24);
            MESSAGE = r25;
            final JavaType r111 = JavaType.BYTE_STRING;
            final String r112 = "BYTES";
            final int r26 = 11;
            FieldType r27 = new AnonymousClass4(r112, r26, r111, r24);
            BYTES = r27;
            FieldType r28 = new FieldType("UINT32", 12, r11, 0);
            UINT32 = r28;
            FieldType r113 = new FieldType("ENUM", 13, JavaType.ENUM, 0);
            ENUM = r113;
            FieldType r29 = new FieldType("SFIXED32", 14, r11, 5);
            SFIXED32 = r29;
            FieldType r30 = new FieldType("SFIXED64", 15, r5, 1);
            SFIXED64 = r30;
            FieldType r31 = new FieldType("SINT32", 16, r11, 0);
            SINT32 = r31;
            FieldType r32 = new FieldType("SINT64", 17, r5, 0);
            SINT64 = r32;
            $VALUES = new FieldType[]{r3, r4, r6, r7, r9, r12, r14, r15, r18, r22, r25, r27, r28, r113, r29, r30, r31, r32};
        }

        /* synthetic */ FieldType(String r3, int r4, JavaType r5, int r6, AnonymousClass1 r7) {
            this(r3, r4, r5, r6);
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

        public int getWireType() {
            return this.wireType;
        }

        public boolean isPackable() {
            return true;
        }

        private FieldType(String r3, int r4, JavaType r5, int r6) {
            super(r3, r4);
            this.javaType = r5;
            this.wireType = r6;
        }
    }

    public static final enum JavaType extends java.lang.Enum<JavaType> {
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
        private final Object defaultDefault;

        static {
            JavaType r3 = new JavaType("INT", 0, 0);
            INT = r3;
            JavaType r4 = new JavaType("LONG", 1, 0L);
            LONG = r4;
            JavaType r5 = new JavaType("FLOAT", 2, Float.valueOf(0.0f));
            FLOAT = r5;
            JavaType r6 = new JavaType("DOUBLE", 3, Double.valueOf(0.0d));
            DOUBLE = r6;
            JavaType r7 = new JavaType("BOOLEAN", 4, Boolean.FALSE);
            BOOLEAN = r7;
            JavaType r8 = new JavaType("STRING", 5, "");
            STRING = r8;
            JavaType r9 = new JavaType("BYTE_STRING", 6, ByteString.EMPTY);
            BYTE_STRING = r9;
            JavaType r10 = new JavaType("ENUM", 7, null);
            ENUM = r10;
            JavaType r11 = new JavaType("MESSAGE", 8, null);
            MESSAGE = r11;
            $VALUES = new JavaType[]{r3, r4, r5, r6, r7, r8, r9, r10, r11};
        }

        private JavaType(String r3, int r4, Object r5) {
            super(r3, r4);
            this.defaultDefault = r5;
        }

        public static JavaType valueOf(String r3) {
            return (JavaType) java.lang.Enum.valueOf(JavaType.class, r3);
        }

        public static JavaType[] values() {
            return (JavaType[]) $VALUES.clone();
        }

        Object getDefaultDefault() {
            return this.defaultDefault;
        }
    }

    static abstract enum Utf8Validation extends java.lang.Enum<Utf8Validation> {
        private static final /* synthetic */ Utf8Validation[] $VALUES = null;
        public static final Utf8Validation LAZY = null;
        public static final Utf8Validation LOOSE = null;
        public static final Utf8Validation STRICT = null;

        static {
            final String r3 = "LOOSE";
            final int r4 = 0;
            Utf8Validation r5 = new AnonymousClass1(r3, r4);
            LOOSE = r5;
            final String r6 = "STRICT";
            final int r7 = 1;
            Utf8Validation r8 = new AnonymousClass2(r6, r7);
            STRICT = r8;
            final String r9 = "LAZY";
            final int r10 = 2;
            Utf8Validation r11 = new AnonymousClass3(r9, r10);
            LAZY = r11;
            $VALUES = new Utf8Validation[]{r5, r8, r11};
        }

        private Utf8Validation(String r3, int r4) {
            super(r3, r4);
        }

        public static Utf8Validation valueOf(String r3) {
            return (Utf8Validation) java.lang.Enum.valueOf(Utf8Validation.class, r3);
        }

        public static Utf8Validation[] values() {
            return (Utf8Validation[]) $VALUES.clone();
        }

        abstract Object readString(CodedInputStream r3) throws IOException;

        /* synthetic */ Utf8Validation(String r3, int r4, AnonymousClass1 r5) {
            this(r3, r4);
        }
    }

    static {
        MESSAGE_SET_ITEM_TAG = makeTag(1, 3);
        MESSAGE_SET_ITEM_END_TAG = makeTag(1, 4);
        MESSAGE_SET_TYPE_ID_TAG = makeTag(2, 0);
        MESSAGE_SET_MESSAGE_TAG = makeTag(3, 2);
    }

    private WireFormat() {
    }

    public static int getTagFieldNumber(int r3) {
        return r3 >>> 3;
    }

    public static int getTagWireType(int r3) {
        return r3 & 7;
    }

    static int makeTag(int r3, int r4) {
        return (r3 << 3) | r4;
    }

    static Object readPrimitiveField(CodedInputStream r3, FieldType r4, Utf8Validation r5) throws IOException {
        switch(AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[r4.ordinal()]) {
            case 1: goto L41;
            case 2: goto L39;
            case 3: goto L37;
            case 4: goto L35;
            case 5: goto L33;
            case 6: goto L31;
            case 7: goto L29;
            case 8: goto L27;
            case 9: goto L25;
            case 10: goto L23;
            case 11: goto L21;
            case 12: goto L19;
            case 13: goto L17;
            case 14: goto L15;
            case 15: goto L13;
            case 16: goto L11;
            case 17: goto L9;
            case 18: goto L7;
            default: goto L5;
        };
    L5:
        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
    L7:
        throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
    L9:
        throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
    L11:
        throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
    L13:
        return r5.readString(r3);
    L15:
        return Long.valueOf(r3.readSInt64());
    L17:
        return Integer.valueOf(r3.readSInt32());
    L19:
        return Long.valueOf(r3.readSFixed64());
    L21:
        return Integer.valueOf(r3.readSFixed32());
    L23:
        return Integer.valueOf(r3.readUInt32());
    L25:
        return r3.readBytes();
    L27:
        return Boolean.valueOf(r3.readBool());
    L29:
        return Integer.valueOf(r3.readFixed32());
    L31:
        return Long.valueOf(r3.readFixed64());
    L33:
        return Integer.valueOf(r3.readInt32());
    L35:
        return Long.valueOf(r3.readUInt64());
    L37:
        return Long.valueOf(r3.readInt64());
    L39:
        return Float.valueOf(r3.readFloat());
    L41:
        return Double.valueOf(r3.readDouble());
    }
}
