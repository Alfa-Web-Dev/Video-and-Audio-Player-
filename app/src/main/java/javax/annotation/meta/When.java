package javax.annotation.meta;

/* JADX INFO: loaded from: classes7.dex */
public final enum When extends Enum<When> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final When f86022a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final When f86023b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final When f86024c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final When f86025d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ When[] f86026e = null;

    static {
        When r3 = new When("ALWAYS", 0);
        f86022a = r3;
        When r4 = new When("UNKNOWN", 1);
        f86023b = r4;
        When r5 = new When("MAYBE", 2);
        f86024c = r5;
        When r6 = new When("NEVER", 3);
        f86025d = r6;
        f86026e = new When[]{r3, r4, r5, r6};
    }

    private When(String r3, int r4) {
        super(r3, r4);
    }

    public static When valueOf(String r3) {
        return (When) Enum.valueOf(When.class, r3);
    }

    public static When[] values() {
        return (When[]) f86026e.clone();
    }
}
