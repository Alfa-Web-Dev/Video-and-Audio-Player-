package kotlin.reflect.jvm.internal.impl.incremental.components;

/* JADX INFO: loaded from: classes7.dex */
public final enum ScopeKind extends Enum<ScopeKind> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ScopeKind f87857a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ScopeKind f87858b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ ScopeKind[] f87859c = null;

    static {
        f87857a = new ScopeKind("PACKAGE", 0);
        f87858b = new ScopeKind("CLASSIFIER", 1);
        f87859c = d();
    }

    private ScopeKind(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ ScopeKind[] d() {
        return new ScopeKind[]{f87857a, f87858b};
    }

    public static ScopeKind valueOf(String r3) {
        return (ScopeKind) Enum.valueOf(ScopeKind.class, r3);
    }

    public static ScopeKind[] values() {
        return (ScopeKind[]) f87859c.clone();
    }
}
