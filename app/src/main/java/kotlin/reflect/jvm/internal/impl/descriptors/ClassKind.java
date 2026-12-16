package kotlin.reflect.jvm.internal.impl.descriptors;

/* JADX INFO: loaded from: classes7.dex */
public final enum ClassKind extends Enum<ClassKind> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ClassKind f87352b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ClassKind f87353c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ClassKind f87354d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ClassKind f87355e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ClassKind f87356f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ClassKind f87357g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ ClassKind[] f87358h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f87359a;

    static {
        f87352b = new ClassKind("CLASS", 0, "class");
        f87353c = new ClassKind("INTERFACE", 1, "interface");
        f87354d = new ClassKind("ENUM_CLASS", 2, "enum class");
        f87355e = new ClassKind("ENUM_ENTRY", 3, null);
        f87356f = new ClassKind("ANNOTATION_CLASS", 4, "annotation class");
        f87357g = new ClassKind("OBJECT", 5, "object");
        f87358h = d();
    }

    private ClassKind(String r3, int r4, String r5) {
        super(r3, r4);
        this.f87359a = r5;
    }

    private static final /* synthetic */ ClassKind[] d() {
        return new ClassKind[]{f87352b, f87353c, f87354d, f87355e, f87356f, f87357g};
    }

    public static ClassKind valueOf(String r3) {
        return (ClassKind) Enum.valueOf(ClassKind.class, r3);
    }

    public static ClassKind[] values() {
        return (ClassKind[]) f87358h.clone();
    }

    public final boolean h() {
        if (this != f87357g) goto L5;
        return true;
    L5:
        if (this == f87355e) goto L11;
        return false;
    L11:
        return true;
    }
}
