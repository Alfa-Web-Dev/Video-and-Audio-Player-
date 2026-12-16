package kotlin.reflect.jvm.internal.impl.types;

/* JADX INFO: loaded from: classes7.dex */
public final enum Variance extends Enum<Variance> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Variance f90370e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Variance f90371f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Variance f90372g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ Variance[] f90373h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f90374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f90375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f90376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f90377d;

    static {
        f90370e = new Variance("INVARIANT", 0, "", true, true, 0);
        f90371f = new Variance("IN_VARIANCE", 1, "in", true, false, -1);
        f90372g = new Variance("OUT_VARIANCE", 2, "out", false, true, 1);
        f90373h = d();
    }

    private Variance(String r3, int r4, String r5, boolean r6, boolean r7, int r8) {
        super(r3, r4);
        this.f90374a = r5;
        this.f90375b = r6;
        this.f90376c = r7;
        this.f90377d = r8;
    }

    private static final /* synthetic */ Variance[] d() {
        return new Variance[]{f90370e, f90371f, f90372g};
    }

    public static Variance valueOf(String r3) {
        return (Variance) Enum.valueOf(Variance.class, r3);
    }

    public static Variance[] values() {
        return (Variance[]) f90373h.clone();
    }

    public final boolean h() {
        return this.f90376c;
    }

    public final String i() {
        return this.f90374a;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f90374a;
    }
}
