package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
final class c63 implements e02 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g02 f1777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f1779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1780d;

    public c63(g02 r4, String r5, Object[] r6) {
        this.f1777a = r4;
        this.f1778b = r5;
        this.f1779c = r6;
        char r7 = r5.charAt(0);
        if (r7 >= 55296) goto L6;
        this.f1780d = r7;
        return;
    L6:
        int r8 = r7 & 8191;
        int r3 = 13;
        int r9 = 1;
    L7:
        int r10 = r9 + 1;
        char r11 = r5.charAt(r9);
        if (r11 < 55296) goto L10;
        r8 = r8 | ((r11 & 8191) << r3);
        r3 = r3 + 13;
        r9 = r10;
        goto L7
    L10:
        this.f1780d = r8 | (r11 << r3);
    }

    @Override // ads_mobile_sdk.e02
    public j03 a() {
        int r3 = this.f1780d;
        if ((r3 & 1) == 0) goto L7;
        return j03.f7488a;
    L7:
        if ((r3 & 4) != 4) goto L11;
        return j03.f7490c;
    L11:
        return j03.f7489b;
    }

    @Override // ads_mobile_sdk.e02
    public g02 b() {
        return this.f1777a;
    }

    @Override // ads_mobile_sdk.e02
    public boolean c() {
        if ((this.f1780d & 2) != 2) goto L6;
        return true;
    L6:
        return false;
    }

    public Object[] d() {
        return this.f1779c;
    }

    public String e() {
        return this.f1778b;
    }
}
