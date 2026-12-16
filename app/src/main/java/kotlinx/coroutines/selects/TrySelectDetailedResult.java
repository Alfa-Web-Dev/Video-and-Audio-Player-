package kotlinx.coroutines.selects;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lkotlinx/coroutines/selects/TrySelectDetailedResult;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum TrySelectDetailedResult extends Enum<TrySelectDetailedResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TrySelectDetailedResult f92816a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final TrySelectDetailedResult f92817b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final TrySelectDetailedResult f92818c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final TrySelectDetailedResult f92819d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ TrySelectDetailedResult[] f92820e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f92821f = null;

    static {
        f92816a = new TrySelectDetailedResult("SUCCESSFUL", 0);
        f92817b = new TrySelectDetailedResult("REREGISTER", 1);
        f92818c = new TrySelectDetailedResult("CANCELLED", 2);
        f92819d = new TrySelectDetailedResult("ALREADY_SELECTED", 3);
        TrySelectDetailedResult[] r3 = d();
        f92820e = r3;
        f92821f = EnumEntriesKt.a(r3);
    }

    private TrySelectDetailedResult(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ TrySelectDetailedResult[] d() {
        return new TrySelectDetailedResult[]{f92816a, f92817b, f92818c, f92819d};
    }

    public static TrySelectDetailedResult valueOf(String r3) {
        return (TrySelectDetailedResult) Enum.valueOf(TrySelectDetailedResult.class, r3);
    }

    public static TrySelectDetailedResult[] values() {
        return (TrySelectDetailedResult[]) f92820e.clone();
    }
}
