package com.mbridge.msdk.mbsignalcommon.windvane;

import androidx.media3.common.MimeTypes;
import org.jaudiotagger.tag.id3.valuepair.ImageFormats;

/* JADX INFO: loaded from: classes5.dex */
public final enum d extends Enum<d> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f54981c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f54982d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f54983e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f54984f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f54985g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f54986h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final d f54987i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f54988j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final d f54989k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ d[] f54990l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f54991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f54992b;

    static {
        f54981c = new d("JS", 0, "js", "application/x-javascript");
        f54982d = new d("CSS", 1, "css", "text/css");
        f54983e = new d(ImageFormats.V22_JPG_FORMAT, 2, "jpg", "image/jpeg");
        f54984f = new d("JPEG", 3, "jpep", "image/jpeg");
        f54985g = new d(ImageFormats.V22_PNG_FORMAT, 4, "png", "image/png");
        f54986h = new d("WEBP", 5, "webp", MimeTypes.IMAGE_WEBP);
        f54987i = new d(ImageFormats.V22_GIF_FORMAT, 6, "gif", ImageFormats.MIME_TYPE_GIF);
        f54988j = new d("HTM", 7, "htm", "text/html");
        f54989k = new d("HTML", 8, "html", "text/html");
        f54990l = d();
    }

    private d(String r3, int r4, String r5, String r6) {
        super(r3, r4);
        this.f54991a = r5;
        this.f54992b = r6;
    }

    private static /* synthetic */ d[] d() {
        return new d[]{f54981c, f54982d, f54983e, f54984f, f54985g, f54986h, f54987i, f54988j, f54989k};
    }

    public static d valueOf(String r3) {
        return (d) Enum.valueOf(d.class, r3);
    }

    public static d[] values() {
        return (d[]) f54990l.clone();
    }

    public String g() {
        return this.f54992b;
    }

    public String h() {
        return this.f54991a;
    }
}
