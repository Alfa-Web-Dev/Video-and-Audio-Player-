package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;

/* JADX INFO: loaded from: classes7.dex */
public final enum AnnotationUseSiteTarget extends Enum<AnnotationUseSiteTarget> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AnnotationUseSiteTarget f87444b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AnnotationUseSiteTarget f87445c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AnnotationUseSiteTarget f87446d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AnnotationUseSiteTarget f87447e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AnnotationUseSiteTarget f87448f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AnnotationUseSiteTarget f87449g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AnnotationUseSiteTarget f87450h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AnnotationUseSiteTarget f87451i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AnnotationUseSiteTarget f87452j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ AnnotationUseSiteTarget[] f87453k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f87454a;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        String r3 = "FIELD";
        int r4 = 0;
        String r5 = null;
        f87444b = new AnnotationUseSiteTarget(r3, r4, r5, 1, null);
        String r6 = "FILE";
        int r7 = 1;
        String r8 = null;
        f87445c = new AnnotationUseSiteTarget(r6, r7, r8, 1, null);
        String r9 = "PROPERTY";
        int r10 = 2;
        String r11 = null;
        f87446d = new AnnotationUseSiteTarget(r9, r10, r11, 1, null);
        f87447e = new AnnotationUseSiteTarget("PROPERTY_GETTER", 3, "get");
        f87448f = new AnnotationUseSiteTarget("PROPERTY_SETTER", 4, "set");
        String r12 = "RECEIVER";
        int r13 = 5;
        Object[] r14 = 0 == true ? 1 : 0;
        f87449g = new AnnotationUseSiteTarget(r12, r13, r14, 1, null);
        f87450h = new AnnotationUseSiteTarget("CONSTRUCTOR_PARAMETER", 6, "param");
        f87451i = new AnnotationUseSiteTarget("SETTER_PARAMETER", 7, "setparam");
        f87452j = new AnnotationUseSiteTarget("PROPERTY_DELEGATE_FIELD", 8, "delegate");
        f87453k = d();
    }

    private AnnotationUseSiteTarget(String r3, int r4, String r5) {
        super(r3, r4);
        if (r5 != null) goto L5;
        r5 = CapitalizeDecapitalizeKt.f(name());
    L5:
        this.f87454a = r5;
    }

    private static final /* synthetic */ AnnotationUseSiteTarget[] d() {
        return new AnnotationUseSiteTarget[]{f87444b, f87445c, f87446d, f87447e, f87448f, f87449g, f87450h, f87451i, f87452j};
    }

    public static AnnotationUseSiteTarget valueOf(String r3) {
        return (AnnotationUseSiteTarget) Enum.valueOf(AnnotationUseSiteTarget.class, r3);
    }

    public static AnnotationUseSiteTarget[] values() {
        return (AnnotationUseSiteTarget[]) f87453k.clone();
    }

    public final String h() {
        return this.f87454a;
    }

    /* synthetic */ AnnotationUseSiteTarget(String r3, int r4, String r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 1) == 0) goto L5;
        r5 = null;
    L5:
        this(r3, r4, r5);
    }
}
