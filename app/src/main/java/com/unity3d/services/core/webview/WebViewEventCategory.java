package com.unity3d.services.core.webview;

/* JADX INFO: loaded from: classes6.dex */
public final enum WebViewEventCategory extends Enum<WebViewEventCategory> {
    private static final /* synthetic */ WebViewEventCategory[] $VALUES = null;
    public static final WebViewEventCategory ADUNIT = null;
    public static final WebViewEventCategory ANALYTICS = null;
    public static final WebViewEventCategory BANNER = null;
    public static final WebViewEventCategory BROADCAST = null;
    public static final WebViewEventCategory CACHE = null;
    public static final WebViewEventCategory CONNECTIVITY = null;
    public static final WebViewEventCategory DEVICEINFO = null;
    public static final WebViewEventCategory GMA = null;
    public static final WebViewEventCategory INIT_GMA = null;
    public static final WebViewEventCategory LIFECYCLE = null;
    public static final WebViewEventCategory LOAD_API = null;
    public static final WebViewEventCategory MEASUREMENTS = null;
    public static final WebViewEventCategory PERMISSIONS = null;
    public static final WebViewEventCategory PURCHASING = null;
    public static final WebViewEventCategory REQUEST = null;
    public static final WebViewEventCategory RESOLVE = null;
    public static final WebViewEventCategory STORAGE = null;
    public static final WebViewEventCategory STORE = null;
    public static final WebViewEventCategory TOKEN = null;
    public static final WebViewEventCategory TOPICS = null;
    public static final WebViewEventCategory VIDEOPLAYER = null;
    public static final WebViewEventCategory WEBPLAYER = null;

    private static /* synthetic */ WebViewEventCategory[] $values() {
        return new WebViewEventCategory[]{ADUNIT, BANNER, VIDEOPLAYER, REQUEST, RESOLVE, CACHE, CONNECTIVITY, STORAGE, BROADCAST, LIFECYCLE, DEVICEINFO, WEBPLAYER, PURCHASING, ANALYTICS, PERMISSIONS, STORE, LOAD_API, TOKEN, INIT_GMA, GMA, MEASUREMENTS, TOPICS};
    }

    static {
        ADUNIT = new WebViewEventCategory("ADUNIT", 0);
        BANNER = new WebViewEventCategory("BANNER", 1);
        VIDEOPLAYER = new WebViewEventCategory("VIDEOPLAYER", 2);
        REQUEST = new WebViewEventCategory("REQUEST", 3);
        RESOLVE = new WebViewEventCategory("RESOLVE", 4);
        CACHE = new WebViewEventCategory("CACHE", 5);
        CONNECTIVITY = new WebViewEventCategory("CONNECTIVITY", 6);
        STORAGE = new WebViewEventCategory("STORAGE", 7);
        BROADCAST = new WebViewEventCategory("BROADCAST", 8);
        LIFECYCLE = new WebViewEventCategory("LIFECYCLE", 9);
        DEVICEINFO = new WebViewEventCategory("DEVICEINFO", 10);
        WEBPLAYER = new WebViewEventCategory("WEBPLAYER", 11);
        PURCHASING = new WebViewEventCategory("PURCHASING", 12);
        ANALYTICS = new WebViewEventCategory("ANALYTICS", 13);
        PERMISSIONS = new WebViewEventCategory("PERMISSIONS", 14);
        STORE = new WebViewEventCategory("STORE", 15);
        LOAD_API = new WebViewEventCategory("LOAD_API", 16);
        TOKEN = new WebViewEventCategory("TOKEN", 17);
        INIT_GMA = new WebViewEventCategory("INIT_GMA", 18);
        GMA = new WebViewEventCategory("GMA", 19);
        MEASUREMENTS = new WebViewEventCategory("MEASUREMENTS", 20);
        TOPICS = new WebViewEventCategory("TOPICS", 21);
        $VALUES = $values();
    }

    private WebViewEventCategory(String r3, int r4) {
        super(r3, r4);
    }

    public static WebViewEventCategory valueOf(String r3) {
        return (WebViewEventCategory) Enum.valueOf(WebViewEventCategory.class, r3);
    }

    public static WebViewEventCategory[] values() {
        return (WebViewEventCategory[]) $VALUES.clone();
    }
}
