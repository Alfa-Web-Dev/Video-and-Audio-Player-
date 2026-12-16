package org.chromium.net.internal.com.google.protobuf;

/* JADX INFO: loaded from: classes7.dex */
public final enum zzda extends Enum {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final zzda f98487c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final zzda f98488d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final zzda f98489e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final zzda f98490f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final zzda f98491g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final zzda f98492h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final zzda f98493i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final zzda f98494j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final zzda f98495k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final zzda f98496l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final zzda f98497m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final zzda f98498n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final zzda f98499o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final zzda f98500p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final zzda f98501q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final zzda f98502r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final zzda f98503s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final zzda f98504t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ zzda[] f98505u = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzdb f98506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f98507b;

    static {
        zzda r3 = new zzda("DOUBLE", 0, zzdb.f98511d, 1);
        f98487c = r3;
        zzda r4 = new zzda("FLOAT", 1, zzdb.f98510c, 5);
        f98488d = r4;
        zzdb r5 = zzdb.f98509b;
        zzda r6 = new zzda("INT64", 2, r5, 0);
        f98489e = r6;
        zzda r7 = new zzda("UINT64", 3, r5, 0);
        f98490f = r7;
        zzdb r11 = zzdb.f98508a;
        zzda r9 = new zzda("INT32", 4, r11, 0);
        f98491g = r9;
        zzda r12 = new zzda("FIXED64", 5, r5, 1);
        f98492h = r12;
        zzda r8 = new zzda("FIXED32", 6, r11, 5);
        f98493i = r8;
        zzda r14 = new zzda("BOOL", 7, zzdb.f98512e, 0);
        f98494j = r14;
        zzda r10 = new zzda("STRING", 8, zzdb.f98513f, 2);
        f98495k = r10;
        zzdb r13 = zzdb.f98516i;
        zzda r15 = new zzda("GROUP", 9, r13, 3);
        f98496l = r15;
        zzda r16 = new zzda("MESSAGE", 10, r13, 2);
        f98497m = r16;
        zzda r17 = new zzda("BYTES", 11, zzdb.f98514g, 2);
        f98498n = r17;
        zzda r18 = new zzda("UINT32", 12, r11, 0);
        f98499o = r18;
        zzda r19 = new zzda("ENUM", 13, zzdb.f98515h, 0);
        f98500p = r19;
        zzda r110 = new zzda("SFIXED32", 14, r11, 5);
        f98501q = r110;
        zzda r20 = new zzda("SFIXED64", 15, r5, 1);
        f98502r = r20;
        zzda r21 = new zzda("SINT32", 16, r11, 0);
        f98503s = r21;
        zzda r22 = new zzda("SINT64", 17, r5, 0);
        f98504t = r22;
        f98505u = new zzda[]{r3, r4, r6, r7, r9, r12, r8, r14, r10, r15, r16, r17, r18, r19, r110, r20, r21, r22};
    }

    private zzda(String r3, int r4, zzdb r5, int r6) {
        super(r3, r4);
        this.f98506a = r5;
        this.f98507b = r6;
    }

    public static zzda[] values() {
        return (zzda[]) f98505u.clone();
    }

    public final zzdb d() {
        return this.f98506a;
    }

    public final int zza() {
        return this.f98507b;
    }
}
