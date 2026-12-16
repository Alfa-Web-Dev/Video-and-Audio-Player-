package kotlin.reflect.jvm.internal.impl.load.java;

/* JADX INFO: loaded from: classes7.dex */
public final enum AnnotationQualifierApplicabilityType extends Enum<AnnotationQualifierApplicabilityType> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AnnotationQualifierApplicabilityType f87865b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AnnotationQualifierApplicabilityType f87866c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AnnotationQualifierApplicabilityType f87867d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AnnotationQualifierApplicabilityType f87868e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AnnotationQualifierApplicabilityType f87869f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AnnotationQualifierApplicabilityType f87870g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ AnnotationQualifierApplicabilityType[] f87871h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f87872a;

    static {
        f87865b = new AnnotationQualifierApplicabilityType("METHOD_RETURN_TYPE", 0, "METHOD");
        f87866c = new AnnotationQualifierApplicabilityType("VALUE_PARAMETER", 1, "PARAMETER");
        f87867d = new AnnotationQualifierApplicabilityType("FIELD", 2, "FIELD");
        f87868e = new AnnotationQualifierApplicabilityType("TYPE_USE", 3, "TYPE_USE");
        f87869f = new AnnotationQualifierApplicabilityType("TYPE_PARAMETER_BOUNDS", 4, "TYPE_USE");
        f87870g = new AnnotationQualifierApplicabilityType("TYPE_PARAMETER", 5, "TYPE_PARAMETER");
        f87871h = d();
    }

    private AnnotationQualifierApplicabilityType(String r3, int r4, String r5) {
        super(r3, r4);
        this.f87872a = r5;
    }

    private static final /* synthetic */ AnnotationQualifierApplicabilityType[] d() {
        return new AnnotationQualifierApplicabilityType[]{f87865b, f87866c, f87867d, f87868e, f87869f, f87870g};
    }

    public static AnnotationQualifierApplicabilityType valueOf(String r3) {
        return (AnnotationQualifierApplicabilityType) Enum.valueOf(AnnotationQualifierApplicabilityType.class, r3);
    }

    public static AnnotationQualifierApplicabilityType[] values() {
        return (AnnotationQualifierApplicabilityType[]) f87871h.clone();
    }

    public final String h() {
        return this.f87872a;
    }
}
