package kotlinx.coroutines.flow;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lkotlinx/coroutines/flow/SharingCommand;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum SharingCommand extends Enum<SharingCommand> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SharingCommand f92411a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final SharingCommand f92412b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final SharingCommand f92413c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ SharingCommand[] f92414d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f92415e = null;

    static {
        f92411a = new SharingCommand("START", 0);
        f92412b = new SharingCommand("STOP", 1);
        f92413c = new SharingCommand("STOP_AND_RESET_REPLAY_CACHE", 2);
        SharingCommand[] r3 = d();
        f92414d = r3;
        f92415e = EnumEntriesKt.a(r3);
    }

    private SharingCommand(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ SharingCommand[] d() {
        return new SharingCommand[]{f92411a, f92412b, f92413c};
    }

    public static SharingCommand valueOf(String r3) {
        return (SharingCommand) Enum.valueOf(SharingCommand.class, r3);
    }

    public static SharingCommand[] values() {
        return (SharingCommand[]) f92414d.clone();
    }
}
