package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes4.dex */
public final enum JavaType extends java.lang.Enum<JavaType> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final JavaType f40531d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final JavaType f40532e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final JavaType f40533f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final JavaType f40534g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final JavaType f40535h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final JavaType f40536i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final JavaType f40537j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final JavaType f40538k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final JavaType f40539l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final JavaType f40540m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final /* synthetic */ JavaType[] f40541n = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f40542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f40543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f40544c;

    static {
        f40531d = new JavaType("VOID", 0, Void.class, Void.class, null);
        Class r4 = Integer.TYPE;
        f40532e = new JavaType("INT", 1, r4, Integer.class, 0);
        f40533f = new JavaType("LONG", 2, Long.TYPE, Long.class, 0L);
        Float r11 = Float.valueOf(0.0f);
        f40534g = new JavaType("FLOAT", 3, Float.TYPE, Float.class, r11);
        Double r12 = Double.valueOf(0.0d);
        f40535h = new JavaType("DOUBLE", 4, Double.TYPE, Double.class, r12);
        Boolean r13 = Boolean.FALSE;
        f40536i = new JavaType("BOOLEAN", 5, Boolean.TYPE, Boolean.class, r13);
        f40537j = new JavaType("STRING", 6, String.class, String.class, "");
        f40538k = new JavaType("BYTE_STRING", 7, ByteString.class, ByteString.class, ByteString.f40052b);
        f40539l = new JavaType("ENUM", 8, r4, Integer.class, null);
        f40540m = new JavaType("MESSAGE", 9, Object.class, Object.class, null);
        f40541n = d();
    }

    private JavaType(String r3, int r4, Class r5, Class r6, Object r7) {
        super(r3, r4);
        this.f40542a = r5;
        this.f40543b = r6;
        this.f40544c = r7;
    }

    private static /* synthetic */ JavaType[] d() {
        return new JavaType[]{f40531d, f40532e, f40533f, f40534g, f40535h, f40536i, f40537j, f40538k, f40539l, f40540m};
    }

    public static JavaType valueOf(String r3) {
        return (JavaType) java.lang.Enum.valueOf(JavaType.class, r3);
    }

    public static JavaType[] values() {
        return (JavaType[]) f40541n.clone();
    }

    public Class h() {
        return this.f40543b;
    }
}
