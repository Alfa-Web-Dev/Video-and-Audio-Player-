package com.mbridge.msdk.foundation.download;

/* JADX INFO: loaded from: classes5.dex */
public final enum DownloadResourceType extends Enum<DownloadResourceType> {
    private static final /* synthetic */ DownloadResourceType[] $VALUES = null;
    public static final DownloadResourceType DOWNLOAD_RESOURCE_TYPE_APK = null;
    public static final DownloadResourceType DOWNLOAD_RESOURCE_TYPE_HTML = null;
    public static final DownloadResourceType DOWNLOAD_RESOURCE_TYPE_IMAGE = null;
    public static final DownloadResourceType DOWNLOAD_RESOURCE_TYPE_OTHER = null;
    public static final DownloadResourceType DOWNLOAD_RESOURCE_TYPE_VIDEO = null;
    public static final DownloadResourceType DOWNLOAD_RESOURCE_TYPE_ZIP = null;
    public int resourceType;

    private static /* synthetic */ DownloadResourceType[] $values() {
        return new DownloadResourceType[]{DOWNLOAD_RESOURCE_TYPE_VIDEO, DOWNLOAD_RESOURCE_TYPE_ZIP, DOWNLOAD_RESOURCE_TYPE_IMAGE, DOWNLOAD_RESOURCE_TYPE_HTML, DOWNLOAD_RESOURCE_TYPE_OTHER, DOWNLOAD_RESOURCE_TYPE_APK};
    }

    static {
        DOWNLOAD_RESOURCE_TYPE_VIDEO = new DownloadResourceType("DOWNLOAD_RESOURCE_TYPE_VIDEO", 0, 0);
        DOWNLOAD_RESOURCE_TYPE_ZIP = new DownloadResourceType("DOWNLOAD_RESOURCE_TYPE_ZIP", 1, 1);
        DOWNLOAD_RESOURCE_TYPE_IMAGE = new DownloadResourceType("DOWNLOAD_RESOURCE_TYPE_IMAGE", 2, 2);
        DOWNLOAD_RESOURCE_TYPE_HTML = new DownloadResourceType("DOWNLOAD_RESOURCE_TYPE_HTML", 3, 3);
        DOWNLOAD_RESOURCE_TYPE_OTHER = new DownloadResourceType("DOWNLOAD_RESOURCE_TYPE_OTHER", 4, 4);
        DOWNLOAD_RESOURCE_TYPE_APK = new DownloadResourceType("DOWNLOAD_RESOURCE_TYPE_APK", 5, 5);
        $VALUES = $values();
    }

    private DownloadResourceType(String r3, int r4, int r5) {
        super(r3, r4);
        this.resourceType = r5;
    }

    public static DownloadResourceType getDownloadResourceType(int r3) {
        if (r3 == 0) goto L26;
        if (r3 == 1) goto L24;
        if (r3 == 2) goto L22;
        if (r3 == 3) goto L20;
        if (r3 == 4) goto L18;
        if (r3 == 5) goto L16;
        return null;
    L16:
        return DOWNLOAD_RESOURCE_TYPE_APK;
    L18:
        return DOWNLOAD_RESOURCE_TYPE_OTHER;
    L20:
        return DOWNLOAD_RESOURCE_TYPE_HTML;
    L22:
        return DOWNLOAD_RESOURCE_TYPE_IMAGE;
    L24:
        return DOWNLOAD_RESOURCE_TYPE_ZIP;
    L26:
        return DOWNLOAD_RESOURCE_TYPE_VIDEO;
    }

    public static DownloadResourceType valueOf(String r3) {
        return (DownloadResourceType) Enum.valueOf(DownloadResourceType.class, r3);
    }

    public static DownloadResourceType[] values() {
        return (DownloadResourceType[]) $VALUES.clone();
    }
}
