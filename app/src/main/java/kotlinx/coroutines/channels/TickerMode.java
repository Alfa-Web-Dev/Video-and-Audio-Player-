package kotlinx.coroutines.channels;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.ObsoleteCoroutinesApi;

/* JADX INFO: loaded from: classes7.dex */
@ObsoleteCoroutinesApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lkotlinx/coroutines/channels/TickerMode;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum TickerMode extends Enum<TickerMode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TickerMode f91565a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final TickerMode f91566b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ TickerMode[] f91567c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f91568d = null;

    static {
        f91565a = new TickerMode("FIXED_PERIOD", 0);
        f91566b = new TickerMode("FIXED_DELAY", 1);
        TickerMode[] r3 = d();
        f91567c = r3;
        f91568d = EnumEntriesKt.a(r3);
    }

    private TickerMode(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ TickerMode[] d() {
        return new TickerMode[]{f91565a, f91566b};
    }

    public static TickerMode valueOf(String r3) {
        return (TickerMode) Enum.valueOf(TickerMode.class, r3);
    }

    public static TickerMode[] values() {
        return (TickerMode[]) f91567c.clone();
    }
}
