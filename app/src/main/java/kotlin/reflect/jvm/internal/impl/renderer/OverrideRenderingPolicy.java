package kotlin.reflect.jvm.internal.impl.renderer;

/* JADX INFO: loaded from: classes7.dex */
public final enum OverrideRenderingPolicy extends Enum<OverrideRenderingPolicy> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final OverrideRenderingPolicy f89644a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final OverrideRenderingPolicy f89645b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final OverrideRenderingPolicy f89646c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ OverrideRenderingPolicy[] f89647d = null;

    static {
        f89644a = new OverrideRenderingPolicy("RENDER_OVERRIDE", 0);
        f89645b = new OverrideRenderingPolicy("RENDER_OPEN", 1);
        f89646c = new OverrideRenderingPolicy("RENDER_OPEN_OVERRIDE", 2);
        f89647d = d();
    }

    private OverrideRenderingPolicy(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ OverrideRenderingPolicy[] d() {
        return new OverrideRenderingPolicy[]{f89644a, f89645b, f89646c};
    }

    public static OverrideRenderingPolicy valueOf(String r3) {
        return (OverrideRenderingPolicy) Enum.valueOf(OverrideRenderingPolicy.class, r3);
    }

    public static OverrideRenderingPolicy[] values() {
        return (OverrideRenderingPolicy[]) f89647d.clone();
    }
}
