package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
public final enum AnnotationArgumentsRenderingPolicy extends Enum<AnnotationArgumentsRenderingPolicy> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AnnotationArgumentsRenderingPolicy f89548c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AnnotationArgumentsRenderingPolicy f89549d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AnnotationArgumentsRenderingPolicy f89550e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AnnotationArgumentsRenderingPolicy[] f89551f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f89552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f89553b;

    static {
        String r3 = "NO_ARGUMENTS";
        int r4 = 0;
        boolean r5 = false;
        boolean r6 = false;
        f89548c = new AnnotationArgumentsRenderingPolicy(r3, r4, r5, r6, 3, null);
        String r7 = "UNLESS_EMPTY";
        int r8 = 1;
        boolean r9 = true;
        boolean r10 = false;
        f89549d = new AnnotationArgumentsRenderingPolicy(r7, r8, r9, r10, 2, null);
        f89550e = new AnnotationArgumentsRenderingPolicy("ALWAYS_PARENTHESIZED", 2, true, true);
        f89551f = d();
    }

    private AnnotationArgumentsRenderingPolicy(String r3, int r4, boolean r5, boolean r6) {
        super(r3, r4);
        this.f89552a = r5;
        this.f89553b = r6;
    }

    private static final /* synthetic */ AnnotationArgumentsRenderingPolicy[] d() {
        return new AnnotationArgumentsRenderingPolicy[]{f89548c, f89549d, f89550e};
    }

    public static AnnotationArgumentsRenderingPolicy valueOf(String r3) {
        return (AnnotationArgumentsRenderingPolicy) Enum.valueOf(AnnotationArgumentsRenderingPolicy.class, r3);
    }

    public static AnnotationArgumentsRenderingPolicy[] values() {
        return (AnnotationArgumentsRenderingPolicy[]) f89551f.clone();
    }

    public final boolean h() {
        return this.f89552a;
    }

    public final boolean i() {
        return this.f89553b;
    }

    /* synthetic */ AnnotationArgumentsRenderingPolicy(String r3, int r4, boolean r5, boolean r6, int r7, DefaultConstructorMarker r8) {
        if ((r7 & 1) == 0) goto L6;
        r5 = false;
    L6:
        if ((r7 & 2) == 0) goto L8;
        r6 = false;
    L8:
        this(r3, r4, r5, r6);
    }
}
