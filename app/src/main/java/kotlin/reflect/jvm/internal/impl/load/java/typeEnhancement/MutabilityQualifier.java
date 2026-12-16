package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

/* JADX INFO: loaded from: classes7.dex */
public final enum MutabilityQualifier extends Enum<MutabilityQualifier> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MutabilityQualifier f88326a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final MutabilityQualifier f88327b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ MutabilityQualifier[] f88328c = null;

    static {
        f88326a = new MutabilityQualifier("READ_ONLY", 0);
        f88327b = new MutabilityQualifier("MUTABLE", 1);
        f88328c = d();
    }

    private MutabilityQualifier(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ MutabilityQualifier[] d() {
        return new MutabilityQualifier[]{f88326a, f88327b};
    }

    public static MutabilityQualifier valueOf(String r3) {
        return (MutabilityQualifier) Enum.valueOf(MutabilityQualifier.class, r3);
    }

    public static MutabilityQualifier[] values() {
        return (MutabilityQualifier[]) f88328c.clone();
    }
}
