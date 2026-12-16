package com.fasterxml.jackson.core;

/* JADX INFO: loaded from: classes3.dex */
public final enum JsonEncoding extends Enum<JsonEncoding> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final JsonEncoding f31753c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final JsonEncoding f31754d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final JsonEncoding f31755e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final JsonEncoding f31756f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final JsonEncoding f31757g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ JsonEncoding[] f31758h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final String f31759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final boolean f31760b;

    static {
        JsonEncoding r3 = new JsonEncoding("UTF8", 0, "UTF-8", false);
        f31753c = r3;
        JsonEncoding r4 = new JsonEncoding("UTF16_BE", 1, "UTF-16BE", true);
        f31754d = r4;
        JsonEncoding r5 = new JsonEncoding("UTF16_LE", 2, "UTF-16LE", false);
        f31755e = r5;
        JsonEncoding r6 = new JsonEncoding("UTF32_BE", 3, "UTF-32BE", true);
        f31756f = r6;
        JsonEncoding r7 = new JsonEncoding("UTF32_LE", 4, "UTF-32LE", false);
        f31757g = r7;
        f31758h = new JsonEncoding[]{r3, r4, r5, r6, r7};
    }

    private JsonEncoding(String r3, int r4, String r5, boolean r6) {
        super(r3, r4);
        this.f31759a = r5;
        this.f31760b = r6;
    }

    public static JsonEncoding valueOf(String r3) {
        return (JsonEncoding) Enum.valueOf(JsonEncoding.class, r3);
    }

    public static JsonEncoding[] values() {
        return (JsonEncoding[]) f31758h.clone();
    }

    public String d() {
        return this.f31759a;
    }

    public boolean h() {
        return this.f31760b;
    }
}
