package kotlin.reflect.jvm.internal.impl.renderer;

import com.rareprob.adsengine.ListAdTypeShortCode;

/* JADX INFO: loaded from: classes7.dex */
public final enum ParameterNameRenderingPolicy extends Enum<ParameterNameRenderingPolicy> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ParameterNameRenderingPolicy f89648a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ParameterNameRenderingPolicy f89649b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ParameterNameRenderingPolicy f89650c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ ParameterNameRenderingPolicy[] f89651d = null;

    static {
        f89648a = new ParameterNameRenderingPolicy("ALL", 0);
        f89649b = new ParameterNameRenderingPolicy("ONLY_NON_SYNTHESIZED", 1);
        f89650c = new ParameterNameRenderingPolicy(ListAdTypeShortCode.NONE, 2);
        f89651d = d();
    }

    private ParameterNameRenderingPolicy(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ ParameterNameRenderingPolicy[] d() {
        return new ParameterNameRenderingPolicy[]{f89648a, f89649b, f89650c};
    }

    public static ParameterNameRenderingPolicy valueOf(String r3) {
        return (ParameterNameRenderingPolicy) Enum.valueOf(ParameterNameRenderingPolicy.class, r3);
    }

    public static ParameterNameRenderingPolicy[] values() {
        return (ParameterNameRenderingPolicy[]) f89651d.clone();
    }
}
