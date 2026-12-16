package kotlinx.coroutines.channels;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lkotlinx/coroutines/channels/BufferOverflow;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum BufferOverflow extends Enum<BufferOverflow> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BufferOverflow f91255a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BufferOverflow f91256b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BufferOverflow f91257c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ BufferOverflow[] f91258d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f91259e = null;

    static {
        f91255a = new BufferOverflow("SUSPEND", 0);
        f91256b = new BufferOverflow("DROP_OLDEST", 1);
        f91257c = new BufferOverflow("DROP_LATEST", 2);
        BufferOverflow[] r3 = d();
        f91258d = r3;
        f91259e = EnumEntriesKt.a(r3);
    }

    private BufferOverflow(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ BufferOverflow[] d() {
        return new BufferOverflow[]{f91255a, f91256b, f91257c};
    }

    public static BufferOverflow valueOf(String r3) {
        return (BufferOverflow) Enum.valueOf(BufferOverflow.class, r3);
    }

    public static BufferOverflow[] values() {
        return (BufferOverflow[]) f91258d.clone();
    }
}
