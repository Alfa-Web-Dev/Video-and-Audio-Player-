package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

/* JADX INFO: loaded from: classes7.dex */
public final enum AnnotatedCallableKind extends Enum<AnnotatedCallableKind> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AnnotatedCallableKind f89889a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AnnotatedCallableKind f89890b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AnnotatedCallableKind f89891c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AnnotatedCallableKind f89892d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AnnotatedCallableKind[] f89893e = null;

    static {
        AnnotatedCallableKind r3 = new AnnotatedCallableKind("FUNCTION", 0);
        f89889a = r3;
        AnnotatedCallableKind r4 = new AnnotatedCallableKind("PROPERTY", 1);
        f89890b = r4;
        AnnotatedCallableKind r5 = new AnnotatedCallableKind("PROPERTY_GETTER", 2);
        f89891c = r5;
        AnnotatedCallableKind r6 = new AnnotatedCallableKind("PROPERTY_SETTER", 3);
        f89892d = r6;
        f89893e = new AnnotatedCallableKind[]{r3, r4, r5, r6};
    }

    private AnnotatedCallableKind(String r3, int r4) {
        super(r3, r4);
    }

    public static AnnotatedCallableKind valueOf(String r3) {
        return (AnnotatedCallableKind) Enum.valueOf(AnnotatedCallableKind.class, r3);
    }

    public static AnnotatedCallableKind[] values() {
        return (AnnotatedCallableKind[]) f89893e.clone();
    }
}
