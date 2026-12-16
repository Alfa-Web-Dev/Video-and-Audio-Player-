package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

/* JADX INFO: loaded from: classes7.dex */
public final enum KotlinRetention extends Enum<KotlinRetention> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final KotlinRetention f87475a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final KotlinRetention f87476b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final KotlinRetention f87477c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ KotlinRetention[] f87478d = null;

    static {
        f87475a = new KotlinRetention("RUNTIME", 0);
        f87476b = new KotlinRetention("BINARY", 1);
        f87477c = new KotlinRetention("SOURCE", 2);
        f87478d = d();
    }

    private KotlinRetention(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ KotlinRetention[] d() {
        return new KotlinRetention[]{f87475a, f87476b, f87477c};
    }

    public static KotlinRetention valueOf(String r3) {
        return (KotlinRetention) Enum.valueOf(KotlinRetention.class, r3);
    }

    public static KotlinRetention[] values() {
        return (KotlinRetention[]) f87478d.clone();
    }
}
