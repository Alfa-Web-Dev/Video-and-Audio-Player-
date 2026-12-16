package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes4.dex */
public final class WireFormat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f40755a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f40756b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f40757c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f40758d = 0;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.WireFormat$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static enum FieldType extends java.lang.Enum<FieldType> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final FieldType f40759c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final FieldType f40760d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final FieldType f40761e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final FieldType f40762f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final FieldType f40763g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final FieldType f40764h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final FieldType f40765i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final FieldType f40766j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final FieldType f40767k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final FieldType f40768l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final FieldType f40769m = null;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final FieldType f40770n = null;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final FieldType f40771o = null;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final FieldType f40772p = null;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final FieldType f40773q = null;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final FieldType f40774r = null;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final FieldType f40775s = null;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final FieldType f40776t = null;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ FieldType[] f40777u = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final JavaType f40778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f40779b;

        /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.WireFormat$FieldType$1, reason: invalid class name */
        final enum AnonymousClass1 extends FieldType {
            /* synthetic */ AnonymousClass1(String r3, int r4, JavaType r5, int r6, i0 r7) {
                this(r3, r4, r5, r6);
            }

            private AnonymousClass1(String r7, int r8, JavaType r9, int r10) {
                super(r7, r8, r9, r10, null);
            }
        }

        /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.WireFormat$FieldType$2, reason: invalid class name */
        final enum AnonymousClass2 extends FieldType {
            /* synthetic */ AnonymousClass2(String r3, int r4, JavaType r5, int r6, i0 r7) {
                this(r3, r4, r5, r6);
            }

            private AnonymousClass2(String r7, int r8, JavaType r9, int r10) {
                super(r7, r8, r9, r10, null);
            }
        }

        /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.WireFormat$FieldType$3, reason: invalid class name */
        final enum AnonymousClass3 extends FieldType {
            /* synthetic */ AnonymousClass3(String r3, int r4, JavaType r5, int r6, i0 r7) {
                this(r3, r4, r5, r6);
            }

            private AnonymousClass3(String r7, int r8, JavaType r9, int r10) {
                super(r7, r8, r9, r10, null);
            }
        }

        /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.WireFormat$FieldType$4, reason: invalid class name */
        final enum AnonymousClass4 extends FieldType {
            /* synthetic */ AnonymousClass4(String r3, int r4, JavaType r5, int r6, i0 r7) {
                this(r3, r4, r5, r6);
            }

            private AnonymousClass4(String r7, int r8, JavaType r9, int r10) {
                super(r7, r8, r9, r10, null);
            }
        }

        static {
            f40759c = new FieldType("DOUBLE", 0, JavaType.f40783e, 1);
            f40760d = new FieldType("FLOAT", 1, JavaType.f40782d, 5);
            JavaType r3 = JavaType.f40781c;
            f40761e = new FieldType("INT64", 2, r3, 0);
            f40762f = new FieldType("UINT64", 3, r3, 0);
            JavaType r4 = JavaType.f40780b;
            f40763g = new FieldType("INT32", 4, r4, 0);
            f40764h = new FieldType("FIXED64", 5, r3, 1);
            f40765i = new FieldType("FIXED32", 6, r4, 5);
            f40766j = new FieldType("BOOL", 7, JavaType.f40784f, 0);
            String r10 = "STRING";
            int r11 = 8;
            f40767k = new AnonymousClass1(r10, r11, JavaType.f40785g, 2, null);
            JavaType r13 = JavaType.f40788j;
            String r12 = "GROUP";
            int r14 = 9;
            f40768l = new AnonymousClass2(r12, r14, r13, 3, null);
            String r15 = "MESSAGE";
            int r16 = 10;
            f40769m = new AnonymousClass3(r15, r16, r13, 2, null);
            String r17 = "BYTES";
            int r18 = 11;
            f40770n = new AnonymousClass4(r17, r18, JavaType.f40786h, 2, null);
            f40771o = new FieldType("UINT32", 12, r4, 0);
            f40772p = new FieldType("ENUM", 13, JavaType.f40787i, 0);
            f40773q = new FieldType("SFIXED32", 14, r4, 5);
            f40774r = new FieldType("SFIXED64", 15, r3, 1);
            f40775s = new FieldType("SINT32", 16, r4, 0);
            f40776t = new FieldType("SINT64", 17, r3, 0);
            f40777u = d();
        }

        /* synthetic */ FieldType(String r3, int r4, JavaType r5, int r6, i0 r7) {
            this(r3, r4, r5, r6);
        }

        private static /* synthetic */ FieldType[] d() {
            return new FieldType[]{f40759c, f40760d, f40761e, f40762f, f40763g, f40764h, f40765i, f40766j, f40767k, f40768l, f40769m, f40770n, f40771o, f40772p, f40773q, f40774r, f40775s, f40776t};
        }

        public static FieldType valueOf(String r3) {
            return (FieldType) java.lang.Enum.valueOf(FieldType.class, r3);
        }

        public static FieldType[] values() {
            return (FieldType[]) f40777u.clone();
        }

        public JavaType h() {
            return this.f40778a;
        }

        public int i() {
            return this.f40779b;
        }

        private FieldType(String r3, int r4, JavaType r5, int r6) {
            super(r3, r4);
            this.f40778a = r5;
            this.f40779b = r6;
        }
    }

    public static final enum JavaType extends java.lang.Enum<JavaType> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final JavaType f40780b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final JavaType f40781c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final JavaType f40782d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final JavaType f40783e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final JavaType f40784f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final JavaType f40785g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final JavaType f40786h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final JavaType f40787i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final JavaType f40788j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final /* synthetic */ JavaType[] f40789k = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f40790a;

        static {
            f40780b = new JavaType("INT", 0, 0);
            f40781c = new JavaType("LONG", 1, 0L);
            f40782d = new JavaType("FLOAT", 2, Float.valueOf(0.0f));
            f40783e = new JavaType("DOUBLE", 3, Double.valueOf(0.0d));
            f40784f = new JavaType("BOOLEAN", 4, Boolean.FALSE);
            f40785g = new JavaType("STRING", 5, "");
            f40786h = new JavaType("BYTE_STRING", 6, ByteString.f40052b);
            f40787i = new JavaType("ENUM", 7, null);
            f40788j = new JavaType("MESSAGE", 8, null);
            f40789k = d();
        }

        private JavaType(String r3, int r4, Object r5) {
            super(r3, r4);
            this.f40790a = r5;
        }

        private static /* synthetic */ JavaType[] d() {
            return new JavaType[]{f40780b, f40781c, f40782d, f40783e, f40784f, f40785g, f40786h, f40787i, f40788j};
        }

        public static JavaType valueOf(String r3) {
            return (JavaType) java.lang.Enum.valueOf(JavaType.class, r3);
        }

        public static JavaType[] values() {
            return (JavaType[]) f40789k.clone();
        }
    }

    static final enum Utf8Validation extends java.lang.Enum<Utf8Validation> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Utf8Validation f40791a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Utf8Validation f40792b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Utf8Validation f40793c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ Utf8Validation[] f40794d = null;

        static {
            f40791a = new Utf8Validation("LOOSE", 0);
            f40792b = new Utf8Validation("STRICT", 1);
            f40793c = new Utf8Validation("LAZY", 2);
            f40794d = d();
        }

        private Utf8Validation(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ Utf8Validation[] d() {
            return new Utf8Validation[]{f40791a, f40792b, f40793c};
        }

        public static Utf8Validation valueOf(String r3) {
            return (Utf8Validation) java.lang.Enum.valueOf(Utf8Validation.class, r3);
        }

        public static Utf8Validation[] values() {
            return (Utf8Validation[]) f40794d.clone();
        }
    }

    static {
        f40755a = c(1, 3);
        f40756b = c(1, 4);
        f40757c = c(2, 0);
        f40758d = c(3, 2);
    }

    public static int a(int r3) {
        return r3 >>> 3;
    }

    public static int b(int r3) {
        return r3 & 7;
    }

    static int c(int r3, int r4) {
        return (r3 << 3) | r4;
    }
}
