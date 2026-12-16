package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

/* JADX INFO: loaded from: classes7.dex */
public final enum NullabilityQualifier extends Enum<NullabilityQualifier> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final NullabilityQualifier f88330a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final NullabilityQualifier f88331b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final NullabilityQualifier f88332c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ NullabilityQualifier[] f88333d = null;

    static {
        f88330a = new NullabilityQualifier("FORCE_FLEXIBILITY", 0);
        f88331b = new NullabilityQualifier("NULLABLE", 1);
        f88332c = new NullabilityQualifier("NOT_NULL", 2);
        f88333d = d();
    }

    private NullabilityQualifier(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ NullabilityQualifier[] d() {
        return new NullabilityQualifier[]{f88330a, f88331b, f88332c};
    }

    public static NullabilityQualifier valueOf(String r3) {
        return (NullabilityQualifier) Enum.valueOf(NullabilityQualifier.class, r3);
    }

    public static NullabilityQualifier[] values() {
        return (NullabilityQualifier[]) f88333d.clone();
    }
}
