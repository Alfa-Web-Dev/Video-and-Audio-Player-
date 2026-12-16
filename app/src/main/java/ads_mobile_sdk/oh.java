package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum oh extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final oh f11626b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final oh f11627c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final oh f11628d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final oh f11629e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final oh f11630f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final oh f11631g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final oh f11632h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final oh f11633i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final oh f11634j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final oh f11635k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final oh f11636l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final oh f11637m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final oh f11638n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final oh f11639o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ oh[] f11640p = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11641a;

    static {
        oh r3 = new oh("TRIGGER_UNSPECIFIED", 0, 0);
        f11626b = r3;
        oh r4 = new oh("NO_TRIGGER", 1, 1);
        f11627c = r4;
        oh r5 = new oh("ON_BACK_PRESSED", 2, 2);
        f11628d = r5;
        oh r6 = new oh("HANDLE_ON_BACK_PRESSED", 3, 3);
        f11629e = r6;
        oh r7 = new oh("ON_KEY_DOWN", 4, 4);
        f11630f = r7;
        oh r8 = new oh("ON_BACK_INVOKED", 5, 5);
        f11631g = r8;
        oh r9 = new oh("ON_CREATE", 6, 6);
        f11632h = r9;
        oh r10 = new oh("ON_START", 7, 7);
        f11633i = r10;
        oh r11 = new oh("ON_RESUME", 8, 8);
        f11634j = r11;
        oh r12 = new oh("ON_RESTART", 9, 9);
        f11635k = r12;
        oh r13 = new oh("ON_PAUSE", 10, 10);
        f11636l = r13;
        oh r14 = new oh("ON_STOP", 11, 11);
        f11637m = r14;
        oh r15 = new oh("ON_DESTROY", 12, 12);
        f11638n = r15;
        oh r16 = new oh("ERROR_EMPTY_STACK_TRACE", 13, 13);
        f11639o = r16;
        f11640p = new oh[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16};
    }

    public oh(String r3, int r4, int r5) {
        super(r3, r4);
        this.f11641a = r5;
    }

    public static oh a(int r3) {
        switch(r3) {
            case 0: goto L32;
            case 1: goto L30;
            case 2: goto L28;
            case 3: goto L26;
            case 4: goto L24;
            case 5: goto L22;
            case 6: goto L20;
            case 7: goto L18;
            case 8: goto L16;
            case 9: goto L14;
            case 10: goto L12;
            case 11: goto L10;
            case 12: goto L8;
            case 13: goto L6;
            default: goto L3;
        };
    L3:
        return null;
    L6:
        return f11639o;
    L8:
        return f11638n;
    L10:
        return f11637m;
    L12:
        return f11636l;
    L14:
        return f11635k;
    L16:
        return f11634j;
    L18:
        return f11633i;
    L20:
        return f11632h;
    L22:
        return f11631g;
    L24:
        return f11630f;
    L26:
        return f11629e;
    L28:
        return f11628d;
    L30:
        return f11627c;
    L32:
        return f11626b;
    }

    public static oh[] values() {
        return (oh[]) f11640p.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        return this.f11641a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(oh.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        r3.append(" number=");
        r3.append(this.f11641a);
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
