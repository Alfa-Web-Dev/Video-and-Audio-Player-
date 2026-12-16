package kotlin.reflect.jvm.internal.impl.renderer;

import com.rareprob.adsengine.ListAdTypeShortCode;

/* JADX INFO: loaded from: classes7.dex */
public final enum PropertyAccessorRenderingPolicy extends Enum<PropertyAccessorRenderingPolicy> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PropertyAccessorRenderingPolicy f89652a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PropertyAccessorRenderingPolicy f89653b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final PropertyAccessorRenderingPolicy f89654c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ PropertyAccessorRenderingPolicy[] f89655d = null;

    static {
        f89652a = new PropertyAccessorRenderingPolicy("PRETTY", 0);
        f89653b = new PropertyAccessorRenderingPolicy("DEBUG", 1);
        f89654c = new PropertyAccessorRenderingPolicy(ListAdTypeShortCode.NONE, 2);
        f89655d = d();
    }

    private PropertyAccessorRenderingPolicy(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ PropertyAccessorRenderingPolicy[] d() {
        return new PropertyAccessorRenderingPolicy[]{f89652a, f89653b, f89654c};
    }

    public static PropertyAccessorRenderingPolicy valueOf(String r3) {
        return (PropertyAccessorRenderingPolicy) Enum.valueOf(PropertyAccessorRenderingPolicy.class, r3);
    }

    public static PropertyAccessorRenderingPolicy[] values() {
        return (PropertyAccessorRenderingPolicy[]) f89655d.clone();
    }
}
