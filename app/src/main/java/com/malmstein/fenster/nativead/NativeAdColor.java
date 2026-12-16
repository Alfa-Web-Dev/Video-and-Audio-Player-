package com.malmstein.fenster.nativead;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/malmstein/fenster/nativead/NativeAdColor;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "e", "f", "g", "texture_library_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum NativeAdColor extends Enum<NativeAdColor> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final NativeAdColor f50804a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final NativeAdColor f50805b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final NativeAdColor f50806c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final NativeAdColor f50807d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final NativeAdColor f50808e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final NativeAdColor f50809f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final NativeAdColor f50810g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ NativeAdColor[] f50811h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f50812i = null;

    static {
        f50804a = new NativeAdColor("PURPLE", 0);
        f50805b = new NativeAdColor("ORANGE", 1);
        f50806c = new NativeAdColor("BLUE", 2);
        f50807d = new NativeAdColor("GREEN", 3);
        f50808e = new NativeAdColor("DYNAMIC", 4);
        f50809f = new NativeAdColor("COLOR_PALETTE", 5);
        f50810g = new NativeAdColor("ROTATE", 6);
        NativeAdColor[] r3 = d();
        f50811h = r3;
        f50812i = EnumEntriesKt.a(r3);
    }

    private NativeAdColor(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ NativeAdColor[] d() {
        return new NativeAdColor[]{f50804a, f50805b, f50806c, f50807d, f50808e, f50809f, f50810g};
    }

    public static NativeAdColor valueOf(String r3) {
        return (NativeAdColor) Enum.valueOf(NativeAdColor.class, r3);
    }

    public static NativeAdColor[] values() {
        return (NativeAdColor[]) f50811h.clone();
    }
}
