package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

/* JADX INFO: loaded from: classes7.dex */
public final enum JavaTypeFlexibility extends Enum<JavaTypeFlexibility> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JavaTypeFlexibility f88275a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final JavaTypeFlexibility f88276b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final JavaTypeFlexibility f88277c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ JavaTypeFlexibility[] f88278d = null;

    static {
        f88275a = new JavaTypeFlexibility("INFLEXIBLE", 0);
        f88276b = new JavaTypeFlexibility("FLEXIBLE_UPPER_BOUND", 1);
        f88277c = new JavaTypeFlexibility("FLEXIBLE_LOWER_BOUND", 2);
        f88278d = d();
    }

    private JavaTypeFlexibility(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ JavaTypeFlexibility[] d() {
        return new JavaTypeFlexibility[]{f88275a, f88276b, f88277c};
    }

    public static JavaTypeFlexibility valueOf(String r3) {
        return (JavaTypeFlexibility) Enum.valueOf(JavaTypeFlexibility.class, r3);
    }

    public static JavaTypeFlexibility[] values() {
        return (JavaTypeFlexibility[]) f88278d.clone();
    }
}
