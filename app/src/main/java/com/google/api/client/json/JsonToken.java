package com.google.api.client.json;

/* JADX INFO: loaded from: classes4.dex */
public final enum JsonToken extends Enum<JsonToken> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JsonToken f35313a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final JsonToken f35314b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final JsonToken f35315c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final JsonToken f35316d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final JsonToken f35317e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final JsonToken f35318f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final JsonToken f35319g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final JsonToken f35320h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final JsonToken f35321i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final JsonToken f35322j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final JsonToken f35323k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final JsonToken f35324l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final /* synthetic */ JsonToken[] f35325m = null;

    static {
        JsonToken r3 = new JsonToken("START_ARRAY", 0);
        f35313a = r3;
        JsonToken r4 = new JsonToken("END_ARRAY", 1);
        f35314b = r4;
        JsonToken r5 = new JsonToken("START_OBJECT", 2);
        f35315c = r5;
        JsonToken r6 = new JsonToken("END_OBJECT", 3);
        f35316d = r6;
        JsonToken r7 = new JsonToken("FIELD_NAME", 4);
        f35317e = r7;
        JsonToken r8 = new JsonToken("VALUE_STRING", 5);
        f35318f = r8;
        JsonToken r9 = new JsonToken("VALUE_NUMBER_INT", 6);
        f35319g = r9;
        JsonToken r10 = new JsonToken("VALUE_NUMBER_FLOAT", 7);
        f35320h = r10;
        JsonToken r11 = new JsonToken("VALUE_TRUE", 8);
        f35321i = r11;
        JsonToken r12 = new JsonToken("VALUE_FALSE", 9);
        f35322j = r12;
        JsonToken r13 = new JsonToken("VALUE_NULL", 10);
        f35323k = r13;
        JsonToken r14 = new JsonToken("NOT_AVAILABLE", 11);
        f35324l = r14;
        f35325m = new JsonToken[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14};
    }

    private JsonToken(String r3, int r4) {
        super(r3, r4);
    }

    public static JsonToken valueOf(String r3) {
        return (JsonToken) Enum.valueOf(JsonToken.class, r3);
    }

    public static JsonToken[] values() {
        return (JsonToken[]) f35325m.clone();
    }
}
