package kotlin.reflect.jvm.internal.impl.load.java.structure;

/* JADX INFO: loaded from: classes7.dex */
public final enum LightClassOriginKind extends Enum<LightClassOriginKind> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LightClassOriginKind f88300a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LightClassOriginKind f88301b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ LightClassOriginKind[] f88302c = null;

    static {
        f88300a = new LightClassOriginKind("SOURCE", 0);
        f88301b = new LightClassOriginKind("BINARY", 1);
        f88302c = d();
    }

    private LightClassOriginKind(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ LightClassOriginKind[] d() {
        return new LightClassOriginKind[]{f88300a, f88301b};
    }

    public static LightClassOriginKind valueOf(String r3) {
        return (LightClassOriginKind) Enum.valueOf(LightClassOriginKind.class, r3);
    }

    public static LightClassOriginKind[] values() {
        return (LightClassOriginKind[]) f88302c.clone();
    }
}
