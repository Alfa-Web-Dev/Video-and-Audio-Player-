package kotlin.io.path;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lkotlin/io/path/CopyActionResult;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "kotlin-stdlib-jdk7"}, k = 1, mv = {2, 2, 0}, xi = 48)
@ExperimentalPathApi
public final enum CopyActionResult extends Enum<CopyActionResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CopyActionResult f86524a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final CopyActionResult f86525b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CopyActionResult f86526c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ CopyActionResult[] f86527d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f86528e = null;

    static {
        f86524a = new CopyActionResult("CONTINUE", 0);
        f86525b = new CopyActionResult("SKIP_SUBTREE", 1);
        f86526c = new CopyActionResult("TERMINATE", 2);
        CopyActionResult[] r3 = d();
        f86527d = r3;
        f86528e = EnumEntriesKt.a(r3);
    }

    private CopyActionResult(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ CopyActionResult[] d() {
        return new CopyActionResult[]{f86524a, f86525b, f86526c};
    }

    public static CopyActionResult valueOf(String r3) {
        return (CopyActionResult) Enum.valueOf(CopyActionResult.class, r3);
    }

    public static CopyActionResult[] values() {
        return (CopyActionResult[]) f86527d.clone();
    }
}
