package com.mbridge.msdk.video.dynview.error;

/* JADX INFO: loaded from: classes5.dex */
public final enum a extends Enum<a> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f57470c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f57471d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f57472e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f57473f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f57474g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f57475h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ a[] f57476i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f57477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f57478b;

    static {
        f57470c = new a("NOT_FOUND_VIEWOPTION", 0, -1, "ViewOption is null");
        f57471d = new a("NOT_FOUND_CONTEXT", 1, -2, "Context is null");
        f57472e = new a("NOT_FOUND_LAYOUTNAME", 2, -3, "layout xml name is null");
        f57473f = new a("CAMPAIGNEX_IS_NULL", 3, -4, "Campaign size only one");
        f57474g = new a("VIEW_CREATE_ERROR", 4, -5, "view create error");
        f57475h = new a("NOT_FOUND_ROOTVIEW", 5, -6, "rootview is null");
        f57476i = d();
    }

    private a(String r3, int r4, int r5, String r6) {
        super(r3, r4);
        this.f57477a = r5;
        this.f57478b = r6;
    }

    private static /* synthetic */ a[] d() {
        return new a[]{f57470c, f57471d, f57472e, f57473f, f57474g, f57475h};
    }

    public static a valueOf(String r3) {
        return (a) Enum.valueOf(a.class, r3);
    }

    public static a[] values() {
        return (a[]) f57476i.clone();
    }

    public int g() {
        return this.f57477a;
    }

    public String h() {
        return this.f57478b;
    }
}
