package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
public abstract enum RenderingFormat extends Enum<RenderingFormat> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RenderingFormat f89656a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final RenderingFormat f89657b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ RenderingFormat[] f89658c = null;

    static {
        final String r3 = "PLAIN";
        final int r4 = 0;
        f89656a = new PLAIN(r3, r4);
        final String r5 = "HTML";
        final int r6 = 1;
        f89657b = new HTML(r5, r6);
        f89658c = d();
    }

    public /* synthetic */ RenderingFormat(String r3, int r4, DefaultConstructorMarker r5) {
        this(r3, r4);
    }

    private static final /* synthetic */ RenderingFormat[] d() {
        return new RenderingFormat[]{f89656a, f89657b};
    }

    public static RenderingFormat valueOf(String r3) {
        return (RenderingFormat) Enum.valueOf(RenderingFormat.class, r3);
    }

    public static RenderingFormat[] values() {
        return (RenderingFormat[]) f89658c.clone();
    }

    public abstract String f(String r3);

    private RenderingFormat(String r3, int r4) {
        super(r3, r4);
    }
}
