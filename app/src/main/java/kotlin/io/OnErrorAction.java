package kotlin.io;

import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/io/OnErrorAction;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final enum OnErrorAction extends Enum<OnErrorAction> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final OnErrorAction f86483a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final OnErrorAction f86484b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ OnErrorAction[] f86485c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f86486d = null;

    static {
        f86483a = new OnErrorAction(HlsMediaPlaylist.Interstitial.NAVIGATION_RESTRICTION_SKIP, 0);
        f86484b = new OnErrorAction("TERMINATE", 1);
        OnErrorAction[] r3 = d();
        f86485c = r3;
        f86486d = EnumEntriesKt.a(r3);
    }

    private OnErrorAction(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ OnErrorAction[] d() {
        return new OnErrorAction[]{f86483a, f86484b};
    }

    public static OnErrorAction valueOf(String r3) {
        return (OnErrorAction) Enum.valueOf(OnErrorAction.class, r3);
    }

    public static OnErrorAction[] values() {
        return (OnErrorAction[]) f86485c.clone();
    }
}
