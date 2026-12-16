package kotlin.io.path;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/io/path/OnErrorResult;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "kotlin-stdlib-jdk7"}, k = 1, mv = {2, 2, 0}, xi = 48)
@ExperimentalPathApi
public final enum OnErrorResult extends Enum<OnErrorResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final OnErrorResult f86542a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final OnErrorResult f86543b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ OnErrorResult[] f86544c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f86545d = null;

    static {
        f86542a = new OnErrorResult("SKIP_SUBTREE", 0);
        f86543b = new OnErrorResult("TERMINATE", 1);
        OnErrorResult[] r3 = d();
        f86544c = r3;
        f86545d = EnumEntriesKt.a(r3);
    }

    private OnErrorResult(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ OnErrorResult[] d() {
        return new OnErrorResult[]{f86542a, f86543b};
    }

    public static OnErrorResult valueOf(String r3) {
        return (OnErrorResult) Enum.valueOf(OnErrorResult.class, r3);
    }

    public static OnErrorResult[] values() {
        return (OnErrorResult[]) f86544c.clone();
    }
}
