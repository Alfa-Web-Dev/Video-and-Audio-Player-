package com.rocks.music.selected;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/rocks/music/selected/SelectVideoFilters;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "e", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum SelectVideoFilters extends Enum<SelectVideoFilters> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SelectVideoFilters f67825a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final SelectVideoFilters f67826b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final SelectVideoFilters f67827c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final SelectVideoFilters f67828d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SelectVideoFilters f67829e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ SelectVideoFilters[] f67830f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f67831g = null;

    static {
        f67825a = new SelectVideoFilters("All_Videos", 0);
        f67826b = new SelectVideoFilters("Folders", 1);
        f67827c = new SelectVideoFilters("Favorite_Videos", 2);
        f67828d = new SelectVideoFilters("Short_Videos", 3);
        f67829e = new SelectVideoFilters("Folder_Videos", 4);
        SelectVideoFilters[] r3 = d();
        f67830f = r3;
        f67831g = EnumEntriesKt.a(r3);
    }

    private SelectVideoFilters(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ SelectVideoFilters[] d() {
        return new SelectVideoFilters[]{f67825a, f67826b, f67827c, f67828d, f67829e};
    }

    public static EnumEntries h() {
        return f67831g;
    }

    public static SelectVideoFilters valueOf(String r3) {
        return (SelectVideoFilters) Enum.valueOf(SelectVideoFilters.class, r3);
    }

    public static SelectVideoFilters[] values() {
        return (SelectVideoFilters[]) f67830f.clone();
    }
}
