package cz.msebera.android.httpclient.entity.mime;

/* JADX INFO: loaded from: classes6.dex */
public final enum HttpMultipartMode extends Enum<HttpMultipartMode> {
    private static final /* synthetic */ HttpMultipartMode[] $VALUES = null;
    public static final HttpMultipartMode BROWSER_COMPATIBLE = null;
    public static final HttpMultipartMode RFC6532 = null;
    public static final HttpMultipartMode STRICT = null;

    static {
        HttpMultipartMode r3 = new HttpMultipartMode("STRICT", 0);
        STRICT = r3;
        HttpMultipartMode r4 = new HttpMultipartMode("BROWSER_COMPATIBLE", 1);
        BROWSER_COMPATIBLE = r4;
        HttpMultipartMode r5 = new HttpMultipartMode("RFC6532", 2);
        RFC6532 = r5;
        $VALUES = new HttpMultipartMode[]{r3, r4, r5};
    }

    private HttpMultipartMode(String r3, int r4) {
        super(r3, r4);
    }

    public static HttpMultipartMode valueOf(String r3) {
        return (HttpMultipartMode) Enum.valueOf(HttpMultipartMode.class, r3);
    }

    public static HttpMultipartMode[] values() {
        return (HttpMultipartMode[]) $VALUES.clone();
    }
}
