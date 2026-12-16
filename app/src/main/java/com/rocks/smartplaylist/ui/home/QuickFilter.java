package com.rocks.smartplaylist.ui.home;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/rocks/smartplaylist/ui/home/QuickFilter;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "smart_playlist_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum QuickFilter extends Enum<QuickFilter> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final QuickFilter f73847a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final QuickFilter f73848b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ QuickFilter[] f73849c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f73850d = null;

    static {
        f73847a = new QuickFilter("RECENT", 0);
        f73848b = new QuickFilter("MOST_PLAYED", 1);
        QuickFilter[] r3 = d();
        f73849c = r3;
        f73850d = EnumEntriesKt.a(r3);
    }

    private QuickFilter(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ QuickFilter[] d() {
        return new QuickFilter[]{f73847a, f73848b};
    }

    public static QuickFilter valueOf(String r3) {
        return (QuickFilter) Enum.valueOf(QuickFilter.class, r3);
    }

    public static QuickFilter[] values() {
        return (QuickFilter[]) f73849c.clone();
    }
}
