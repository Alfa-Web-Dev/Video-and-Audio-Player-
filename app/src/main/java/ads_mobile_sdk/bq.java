package ads_mobile_sdk;

import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes.dex */
public final enum bq extends Enum {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final bq f1457i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final bq f1458j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final bq f1459k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ bq[] f1460l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1468h;

    static {
        bq r3 = new bq("SMALL", 0, 44, 2, false, 0, 12, 32, 16);
        f1457i = r3;
        bq r4 = new bq("MEDIUM", 1, 40, 4, true, 8, 8, 40, 16);
        f1458j = r4;
        bq r5 = new bq("LARGE", 2, 48, 8, true, 12, 12, 40, 24);
        f1459k = r5;
        bq[] r6 = {r3, r4, r5};
        f1460l = r6;
        EnumEntriesKt.a(r6);
    }

    public bq(String r3, int r4, int r5, int r6, boolean r7, int r8, int r9, int r10, int r11) {
        super(r3, r4);
        this.f1461a = r5;
        this.f1462b = r6;
        this.f1463c = r7;
        this.f1464d = r8;
        this.f1465e = r9;
        this.f1466f = r10;
        this.f1467g = r11;
        if (r7 == false) goto L5;
        int r12 = (r8 + 20) + r9;
    L6:
        this.f1468h = ((r5 + r12) + r10) + r11;
        return;
    L5:
        r12 = 12;
        goto L6
    }

    public static bq[] values() {
        return (bq[]) f1460l.clone();
    }

    public final int d() {
        return this.f1462b;
    }

    public final int e() {
        return this.f1466f;
    }

    public final int f() {
        return this.f1461a;
    }
}
