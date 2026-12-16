package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final enum vk2 extends Enum implements rk1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final vk2 f16938b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final vk2 f16939c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ vk2[] f16940d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16941a;

    static {
        vk2 r3 = new vk2("UNKNOWN_OS_TYPE", 0, 0);
        vk2 r4 = new vk2("ANDROID", 1, 1);
        f16938b = r4;
        vk2 r5 = new vk2("IOS", 2, 2);
        vk2 r6 = new vk2("UNRECOGNIZED", 3, -1);
        f16939c = r6;
        f16940d = new vk2[]{r3, r4, r5, r6};
    }

    public vk2(String r3, int r4, int r5) {
        super(r3, r4);
        this.f16941a = r5;
    }

    public static vk2[] values() {
        return (vk2[]) f16940d.clone();
    }

    @Override // ads_mobile_sdk.rk1.a
    public final int getNumber() {
        if (this != f16939c) goto L7;
        return rk1.a();
    L7:
        return this.f16941a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder r3 = new StringBuilder("<");
        pg.a(vk2.class, r3, '@').append(Integer.toHexString(System.identityHashCode(this)));
        if (this == f16939c) goto L5;
        r3.append(" number=");
        r3.append(getNumber());
    L5:
        r3.append(" name=");
        r3.append(name());
        r3.append('>');
        return r3.toString();
    }
}
