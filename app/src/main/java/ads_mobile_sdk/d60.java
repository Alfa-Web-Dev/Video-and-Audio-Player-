package ads_mobile_sdk;

import com.rocks.smartplaylist.data.SmartPlaylistEntity;

/* JADX INFO: loaded from: classes.dex */
public final enum d60 extends Enum {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d60 f2543b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d60 f2544c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d60 f2545d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d60 f2546e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ d60[] f2547f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2548a;

    static {
        d60 r3 = new d60(0, "DEFINED_BY_JAVASCRIPT", "definedByJavaScript");
        f2543b = r3;
        d60 r4 = new d60(1, "HTML_DISPLAY", "htmlDisplay");
        f2544c = r4;
        d60 r5 = new d60(2, "NATIVE_DISPLAY", "nativeDisplay");
        f2545d = r5;
        d60 r6 = new d60(3, SmartPlaylistEntity.FIXED_TYPE_VIDEO, "video");
        f2546e = r6;
        f2547f = new d60[]{r3, r4, r5, r6, new d60(4, "AUDIO", "audio")};
    }

    public d60(int r3, String r4, String r5) {
        super(r4, r3);
        this.f2548a = r5;
    }

    public static d60[] values() {
        return (d60[]) f2547f.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f2548a;
    }
}
