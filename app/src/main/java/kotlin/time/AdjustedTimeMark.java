package kotlin.time;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\t\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\u0004¨\u0006\u000e"}, d2 = {"Lkotlin/time/AdjustedTimeMark;", "Lkotlin/time/TimeMark;", "Lkotlin/time/Duration;", "d", "()J", "a", "Lkotlin/time/TimeMark;", "getMark", "()Lkotlin/time/TimeMark;", "mark", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "getAdjustment-UwyO8pc", "adjustment", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class AdjustedTimeMark implements TimeMark {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TimeMark f90990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f90991b;

    @Override // kotlin.time.TimeMark
    public long d() {
        return Duration.S(this.f90990a.d(), this.f90991b);
    }
}
