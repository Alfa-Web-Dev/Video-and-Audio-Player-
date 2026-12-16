package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum wc0 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final wc0 f17538b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final wc0 f17539c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final wc0 f17540d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final wc0 f17541e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final wc0 f17542f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final wc0 f17543g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ wc0[] f17544h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17545a;

    static {
        wc0 r3 = new wc0("UNDEFINED", 0, 0);
        f17538b = r3;
        wc0 r4 = new wc0("BROWSER_INITIATED", 1, 1);
        f17539c = r4;
        wc0 r5 = new wc0("RENDERER_INITIATED_WITHOUT_USER_GESTURE", 2, 2);
        f17540d = r5;
        wc0 r6 = new wc0("RENDERER_INITIATED_WITH_USER_GESTURE", 3, 3);
        f17541e = r6;
        wc0 r7 = new wc0("COPY_PASTE_USER_INITIATED", 4, 4);
        f17542f = r7;
        wc0 r8 = new wc0("NOTIFICATION_INITIATED", 5, 5);
        f17543g = r8;
        f17544h = new wc0[]{r3, r4, r5, r6, r7, r8};
    }

    public wc0(String r3, int r4, int r5) {
        super(r3, r4);
        this.f17545a = r5;
    }

    public static wc0[] values() {
        return (wc0[]) f17544h.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f17545a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(wc0.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f17545a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
