package com.unity3d.services.banners;

/* JADX INFO: loaded from: classes6.dex */
public final enum BannerErrorCode extends Enum<BannerErrorCode> {
    private static final /* synthetic */ BannerErrorCode[] $VALUES = null;
    public static final BannerErrorCode NATIVE_ERROR = null;
    public static final BannerErrorCode NO_FILL = null;
    public static final BannerErrorCode UNKNOWN = null;
    public static final BannerErrorCode WEBVIEW_ERROR = null;

    private static /* synthetic */ BannerErrorCode[] $values() {
        return new BannerErrorCode[]{UNKNOWN, NATIVE_ERROR, WEBVIEW_ERROR, NO_FILL};
    }

    static {
        UNKNOWN = new BannerErrorCode("UNKNOWN", 0);
        NATIVE_ERROR = new BannerErrorCode("NATIVE_ERROR", 1);
        WEBVIEW_ERROR = new BannerErrorCode("WEBVIEW_ERROR", 2);
        NO_FILL = new BannerErrorCode("NO_FILL", 3);
        $VALUES = $values();
    }

    private BannerErrorCode(String r3, int r4) {
        super(r3, r4);
    }

    public static BannerErrorCode valueOf(String r3) {
        return (BannerErrorCode) Enum.valueOf(BannerErrorCode.class, r3);
    }

    public static BannerErrorCode[] values() {
        return (BannerErrorCode[]) $VALUES.clone();
    }
}
