package kotlin.reflect;

import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lkotlin/reflect/KVariance;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final enum KVariance extends Enum<KVariance> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final KVariance f86750a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final KVariance f86751b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final KVariance f86752c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ KVariance[] f86753d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f86754e = null;

    static {
        f86750a = new KVariance("INVARIANT", 0);
        f86751b = new KVariance(HlsMediaPlaylist.Interstitial.SNAP_TYPE_IN, 1);
        f86752c = new KVariance(HlsMediaPlaylist.Interstitial.SNAP_TYPE_OUT, 2);
        KVariance[] r3 = d();
        f86753d = r3;
        f86754e = EnumEntriesKt.a(r3);
    }

    private KVariance(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ KVariance[] d() {
        return new KVariance[]{f86750a, f86751b, f86752c};
    }

    public static KVariance valueOf(String r3) {
        return (KVariance) Enum.valueOf(KVariance.class, r3);
    }

    public static KVariance[] values() {
        return (KVariance[]) f86753d.clone();
    }
}
