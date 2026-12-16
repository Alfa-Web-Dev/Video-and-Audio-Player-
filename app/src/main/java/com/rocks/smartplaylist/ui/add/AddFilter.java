package com.rocks.smartplaylist.ui.add;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rocks.smartplaylist.data.SmartPlaylistEntity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/rocks/smartplaylist/ui/add/AddFilter;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "smart_playlist_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final enum AddFilter extends Enum<AddFilter> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AddFilter f73386a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AddFilter f73387b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AddFilter f73388c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AddFilter f73389d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AddFilter[] f73390e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f73391f = null;

    static {
        f73386a = new AddFilter("ALL", 0);
        f73387b = new AddFilter("VIDEOS", 1);
        f73388c = new AddFilter("FOLDERS", 2);
        f73389d = new AddFilter(SmartPlaylistEntity.FIXED_TYPE_MUSIC, 3);
        AddFilter[] r3 = d();
        f73390e = r3;
        f73391f = EnumEntriesKt.a(r3);
    }

    private AddFilter(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ AddFilter[] d() {
        return new AddFilter[]{f73386a, f73387b, f73388c, f73389d};
    }

    public static AddFilter valueOf(String r3) {
        return (AddFilter) Enum.valueOf(AddFilter.class, r3);
    }

    public static AddFilter[] values() {
        return (AddFilter[]) f73390e.clone();
    }
}
