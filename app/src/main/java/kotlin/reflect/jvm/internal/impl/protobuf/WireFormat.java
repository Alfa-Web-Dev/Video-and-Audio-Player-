package kotlin.reflect.jvm.internal.impl.protobuf;

/* JADX INFO: loaded from: classes7.dex */
public final class WireFormat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f89512a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f89513b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f89514c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f89515d = 0;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.WireFormat$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static enum FieldType extends Enum<FieldType> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final FieldType f89516c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final FieldType f89517d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final FieldType f89518e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final FieldType f89519f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final FieldType f89520g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final FieldType f89521h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final FieldType f89522i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final FieldType f89523j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final FieldType f89524k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final FieldType f89525l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final FieldType f89526m = null;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final FieldType f89527n = null;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final FieldType f89528o = null;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final FieldType f89529p = null;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final FieldType f89530q = null;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final FieldType f89531r = null;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final FieldType f89532s = null;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final FieldType f89533t = null;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ FieldType[] f89534u = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final JavaType f89535a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f89536b;

        static {
            FieldType r3 = new FieldType("DOUBLE", 0, JavaType.f89540e, 1);
            f89516c = r3;
            FieldType r4 = new FieldType("FLOAT", 1, JavaType.f89539d, 5);
            f89517d = r4;
            JavaType r5 = JavaType.f89538c;
            final int r8 = 2;
            FieldType r6 = new FieldType("INT64", 2, r5, 0);
            f89518e = r6;
            final int r10 = 3;
            FieldType r7 = new FieldType("UINT64", 3, r5, 0);
            f89519f = r7;
            JavaType r11 = JavaType.f89537b;
            FieldType r9 = new FieldType("INT32", 4, r11, 0);
            f89520g = r9;
            FieldType r12 = new FieldType("FIXED64", 5, r5, 1);
            f89521h = r12;
            FieldType r14 = new FieldType("FIXED32", 6, r11, 5);
            f89522i = r14;
            FieldType r15 = new FieldType("BOOL", 7, JavaType.f89541f, 0);
            f89523j = r15;
            final JavaType r13 = JavaType.f89542g;
            final String r16 = "STRING";
            final int r17 = 8;
            FieldType r18 = new AnonymousClass1(r16, r17, r13, r8);
            f89524k = r18;
            final JavaType r19 = JavaType.f89545j;
            final String r20 = "GROUP";
            final int r21 = 9;
            FieldType r22 = new AnonymousClass2(r20, r21, r19, r10);
            f89525l = r22;
            final String r23 = "MESSAGE";
            final int r110 = 10;
            final int r24 = 2;
            FieldType r25 = new AnonymousClass3(r23, r110, r19, r24);
            f89526m = r25;
            final JavaType r111 = JavaType.f89543h;
            final String r112 = "BYTES";
            final int r26 = 11;
            FieldType r27 = new AnonymousClass4(r112, r26, r111, r24);
            f89527n = r27;
            FieldType r28 = new FieldType("UINT32", 12, r11, 0);
            f89528o = r28;
            FieldType r113 = new FieldType("ENUM", 13, JavaType.f89544i, 0);
            f89529p = r113;
            FieldType r29 = new FieldType("SFIXED32", 14, r11, 5);
            f89530q = r29;
            FieldType r30 = new FieldType("SFIXED64", 15, r5, 1);
            f89531r = r30;
            FieldType r31 = new FieldType("SINT32", 16, r11, 0);
            f89532s = r31;
            FieldType r32 = new FieldType("SINT64", 17, r5, 0);
            f89533t = r32;
            f89534u = new FieldType[]{r3, r4, r6, r7, r9, r12, r14, r15, r18, r22, r25, r27, r28, r113, r29, r30, r31, r32};
        }

        /* synthetic */ FieldType(String r3, int r4, JavaType r5, int r6, AnonymousClass1 r7) {
            this(r3, r4, r5, r6);
        }

        public static FieldType valueOf(String r3) {
            return (FieldType) Enum.valueOf(FieldType.class, r3);
        }

        public static FieldType[] values() {
            return (FieldType[]) f89534u.clone();
        }

        public JavaType d() {
            return this.f89535a;
        }

        public int h() {
            return this.f89536b;
        }

        public boolean i() {
            return true;
        }

        private FieldType(String r3, int r4, JavaType r5, int r6) {
            super(r3, r4);
            this.f89535a = r5;
            this.f89536b = r6;
        }
    }

    public static final enum JavaType extends Enum<JavaType> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final JavaType f89537b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final JavaType f89538c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final JavaType f89539d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final JavaType f89540e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final JavaType f89541f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final JavaType f89542g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final JavaType f89543h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final JavaType f89544i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final JavaType f89545j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final /* synthetic */ JavaType[] f89546k = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f89547a;

        static {
            JavaType r3 = new JavaType("INT", 0, 0);
            f89537b = r3;
            JavaType r4 = new JavaType("LONG", 1, 0L);
            f89538c = r4;
            JavaType r5 = new JavaType("FLOAT", 2, Float.valueOf(0.0f));
            f89539d = r5;
            JavaType r6 = new JavaType("DOUBLE", 3, Double.valueOf(0.0d));
            f89540e = r6;
            JavaType r7 = new JavaType("BOOLEAN", 4, Boolean.FALSE);
            f89541f = r7;
            JavaType r8 = new JavaType("STRING", 5, "");
            f89542g = r8;
            JavaType r9 = new JavaType("BYTE_STRING", 6, ByteString.f89396a);
            f89543h = r9;
            JavaType r10 = new JavaType("ENUM", 7, null);
            f89544i = r10;
            JavaType r11 = new JavaType("MESSAGE", 8, null);
            f89545j = r11;
            f89546k = new JavaType[]{r3, r4, r5, r6, r7, r8, r9, r10, r11};
        }

        private JavaType(String r3, int r4, Object r5) {
            super(r3, r4);
            this.f89547a = r5;
        }

        public static JavaType valueOf(String r3) {
            return (JavaType) Enum.valueOf(JavaType.class, r3);
        }

        public static JavaType[] values() {
            return (JavaType[]) f89546k.clone();
        }
    }

    static {
        f89512a = c(1, 3);
        f89513b = c(1, 4);
        f89514c = c(2, 0);
        f89515d = c(3, 2);
    }

    public static int a(int r3) {
        return r3 >>> 3;
    }

    static int b(int r3) {
        return r3 & 7;
    }

    static int c(int r3, int r4) {
        return (r3 << 3) | r4;
    }
}
