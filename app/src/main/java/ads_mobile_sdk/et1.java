package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum et1 extends Enum<et1> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final et1 f4066d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final et1 f4067e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final et1 f4068f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final et1 f4069g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final et1 f4070h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final et1 f4071i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final et1 f4072j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final et1 f4073k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final et1 f4074l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final et1 f4075m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final /* synthetic */ et1[] f4076n = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<?> f4077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<?> f4078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f4079c;

    static {
        f4066d = new et1("VOID", 0, Void.class, Void.class, null);
        Class r4 = Integer.TYPE;
        f4067e = new et1("INT", 1, r4, Integer.class, 0);
        f4068f = new et1("LONG", 2, Long.TYPE, Long.class, 0L);
        Float r11 = Float.valueOf(0.0f);
        f4069g = new et1("FLOAT", 3, Float.TYPE, Float.class, r11);
        Double r12 = Double.valueOf(0.0d);
        f4070h = new et1("DOUBLE", 4, Double.TYPE, Double.class, r12);
        Boolean r13 = Boolean.FALSE;
        f4071i = new et1("BOOLEAN", 5, Boolean.TYPE, Boolean.class, r13);
        f4072j = new et1("STRING", 6, String.class, String.class, "");
        f4073k = new et1("BYTE_STRING", 7, ev.class, ev.class, ev.f4099b);
        f4074l = new et1("ENUM", 8, r4, Integer.class, null);
        f4075m = new et1("MESSAGE", 9, Object.class, Object.class, null);
        f4076n = d();
    }

    private et1(String r3, int r4, Class r5, Class r6, Object r7) {
        super(r3, r4);
        this.f4077a = r5;
        this.f4078b = r6;
        this.f4079c = r7;
    }

    private static /* synthetic */ et1[] d() {
        return new et1[]{f4066d, f4067e, f4068f, f4069g, f4070h, f4071i, f4072j, f4073k, f4074l, f4075m};
    }

    public static et1[] values() {
        return (et1[]) f4076n.clone();
    }

    public Class<?> e() {
        return this.f4078b;
    }
}
