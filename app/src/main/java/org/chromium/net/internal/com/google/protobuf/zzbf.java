package org.chromium.net.internal.com.google.protobuf;

/* JADX INFO: loaded from: classes7.dex */
public final enum zzbf extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final zzbf f98402b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final zzbf f98403c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final zzbf f98404d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final zzbf f98405e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final zzbf f98406f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final zzbf f98407g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final zzbf f98408h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final zzbf f98409i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final zzbf f98410j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final zzbf f98411k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ zzbf[] f98412l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f98413a;

    static {
        zzbf r3 = new zzbf("VOID", 0, Void.class, Void.class, null);
        f98402b = r3;
        Class r4 = Integer.TYPE;
        zzbf r5 = new zzbf("INT", 1, r4, Integer.class, 0);
        f98403c = r5;
        zzbf r6 = new zzbf("LONG", 2, Long.TYPE, Long.class, 0L);
        f98404d = r6;
        Float r10 = Float.valueOf(0.0f);
        zzbf r7 = new zzbf("FLOAT", 3, Float.TYPE, Float.class, r10);
        f98405e = r7;
        Double r11 = Double.valueOf(0.0d);
        zzbf r8 = new zzbf("DOUBLE", 4, Double.TYPE, Double.class, r11);
        f98406f = r8;
        Boolean r12 = Boolean.FALSE;
        zzbf r9 = new zzbf("BOOLEAN", 5, Boolean.TYPE, Boolean.class, r12);
        f98407g = r9;
        zzbf r13 = new zzbf("STRING", 6, String.class, String.class, "");
        f98408h = r13;
        zzbf r14 = new zzbf("BYTE_STRING", 7, zzp.class, zzp.class, zzp.f98531b);
        f98409i = r14;
        zzbf r15 = new zzbf("ENUM", 8, r4, Integer.class, null);
        f98410j = r15;
        zzbf r16 = new zzbf("MESSAGE", 9, Object.class, Object.class, null);
        f98411k = r16;
        f98412l = new zzbf[]{r3, r5, r6, r7, r8, r9, r13, r14, r15, r16};
    }

    private zzbf(String r3, int r4, Class r5, Class r6, Object r7) {
        super(r3, r4);
        this.f98413a = r6;
    }

    public static zzbf[] values() {
        return (zzbf[]) f98412l.clone();
    }

    public final Class d() {
        return this.f98413a;
    }
}
