package com.fasterxml.jackson.core;

/* JADX INFO: loaded from: classes3.dex */
public final enum JsonToken extends Enum<JsonToken> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final JsonToken f31819d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final JsonToken f31820e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final JsonToken f31821f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final JsonToken f31822g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final JsonToken f31823h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final JsonToken f31824i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final JsonToken f31825j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final JsonToken f31826k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final JsonToken f31827l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final JsonToken f31828m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final JsonToken f31829n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final JsonToken f31830o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final JsonToken f31831p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ JsonToken[] f31832q = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f31833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final char[] f31834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final byte[] f31835c;

    static {
        JsonToken r3 = new JsonToken("NOT_AVAILABLE", 0, null);
        f31819d = r3;
        JsonToken r4 = new JsonToken("START_OBJECT", 1, "{");
        f31820e = r4;
        JsonToken r5 = new JsonToken("END_OBJECT", 2, "}");
        f31821f = r5;
        JsonToken r6 = new JsonToken("START_ARRAY", 3, "[");
        f31822g = r6;
        JsonToken r7 = new JsonToken("END_ARRAY", 4, "]");
        f31823h = r7;
        JsonToken r8 = new JsonToken("FIELD_NAME", 5, null);
        f31824i = r8;
        JsonToken r9 = new JsonToken("VALUE_EMBEDDED_OBJECT", 6, null);
        f31825j = r9;
        JsonToken r10 = new JsonToken("VALUE_STRING", 7, null);
        f31826k = r10;
        JsonToken r11 = new JsonToken("VALUE_NUMBER_INT", 8, null);
        f31827l = r11;
        JsonToken r12 = new JsonToken("VALUE_NUMBER_FLOAT", 9, null);
        f31828m = r12;
        JsonToken r13 = new JsonToken("VALUE_TRUE", 10, "true");
        f31829n = r13;
        JsonToken r14 = new JsonToken("VALUE_FALSE", 11, "false");
        f31830o = r14;
        JsonToken r15 = new JsonToken("VALUE_NULL", 12, "null");
        f31831p = r15;
        f31832q = new JsonToken[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15};
    }

    private JsonToken(String r3, int r4, String r5) {
        super(r3, r4);
        if (r5 != null) goto L6;
        this.f31833a = null;
        this.f31834b = null;
        this.f31835c = null;
        return;
    L6:
        this.f31833a = r5;
        char[] r6 = r5.toCharArray();
        this.f31834b = r6;
        int r7 = r6.length;
        this.f31835c = new byte[r7];
        int r8 = 0;
    L7:
        if (r8 >= r7) goto L9;
        this.f31835c[r8] = (byte) this.f31834b[r8];
        r8 = r8 + 1;
        goto L7
    }

    public static JsonToken valueOf(String r3) {
        return (JsonToken) Enum.valueOf(JsonToken.class, r3);
    }

    public static JsonToken[] values() {
        return (JsonToken[]) f31832q.clone();
    }

    public String d() {
        return this.f31833a;
    }
}
