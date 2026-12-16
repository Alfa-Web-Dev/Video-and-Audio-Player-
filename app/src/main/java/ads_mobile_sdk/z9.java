package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class z9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final gl2 f19751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final gl2 f19752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f19753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d60 f19754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final mc1 f19755e;

    public z9(d60 r3, mc1 r4, gl2 r5, gl2 r6, boolean r7) {
        this.f19754d = r3;
        this.f19755e = r4;
        this.f19751a = r5;
        if (r6 != null) goto L5;
        this.f19752b = gl2.f5676d;
    L6:
        this.f19753c = r7;
        return;
    L5:
        this.f19752b = r6;
        goto L6
    }

    public static z9 a(d60 r8, mc1 r9, gl2 r10, gl2 r11, boolean r12) {
        if (r8 == null) goto L30;
        if (r9 == null) goto L28;
        if (r10 == null) goto L26;
        if (r10 == gl2.f5676d) goto L24;
        if (r8 != d60.f2543b) goto L15;
        if (r10 != gl2.f5674b) goto L15;
        throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
    L15:
        if (r9 != mc1.f10192b) goto L22;
        if (r10 != gl2.f5674b) goto L22;
        throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
    L22:
        return new z9(r8, r9, r10, r11, r12);
    L24:
        throw new IllegalArgumentException("Impression owner is none");
    L26:
        throw new IllegalArgumentException("Impression owner is null");
    L28:
        throw new IllegalArgumentException("ImpressionType is null");
    L30:
        throw new IllegalArgumentException("CreativeType is null");
    }
}
