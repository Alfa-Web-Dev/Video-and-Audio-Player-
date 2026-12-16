package com.rocks.photosgallery.fragments;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/rocks/photosgallery/fragments/PhotoAction;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "e", "f", "g", "photosgallery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum PhotoAction extends Enum<PhotoAction> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PhotoAction f72703a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PhotoAction f72704b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final PhotoAction f72705c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final PhotoAction f72706d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final PhotoAction f72707e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final PhotoAction f72708f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final PhotoAction f72709g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ PhotoAction[] f72710h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f72711i = null;

    static {
        f72703a = new PhotoAction("VIEW_ALL", 0);
        f72704b = new PhotoAction("HIDE_FOLDER", 1);
        f72705c = new PhotoAction("SHARE_FOLDER", 2);
        f72706d = new PhotoAction("DELETE_FOLDER", 3);
        f72707e = new PhotoAction("FIND_DUPLICATE", 4);
        f72708f = new PhotoAction("RENAME_FOLDER", 5);
        f72709g = new PhotoAction("FETCHDATA", 6);
        PhotoAction[] r3 = d();
        f72710h = r3;
        f72711i = EnumEntriesKt.a(r3);
    }

    private PhotoAction(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ PhotoAction[] d() {
        return new PhotoAction[]{f72703a, f72704b, f72705c, f72706d, f72707e, f72708f, f72709g};
    }

    public static PhotoAction valueOf(String r3) {
        return (PhotoAction) Enum.valueOf(PhotoAction.class, r3);
    }

    public static PhotoAction[] values() {
        return (PhotoAction[]) f72710h.clone();
    }
}
