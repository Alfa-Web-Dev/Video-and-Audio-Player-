package kotlin.math;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000e\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006¨\u0006\u0012"}, d2 = {"Lkotlin/math/Constants;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "D", "LN2", "c", "epsilon", "d", "taylor_2_bound", "e", "taylor_n_bound", "f", "upper_taylor_2_bound", "g", "upper_taylor_n_bound", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class Constants {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Constants f86650a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final double f86651b = 0.0d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final double f86652c = 0.0d;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final double f86653d = 0.0d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final double f86654e = 0.0d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final double f86655f = 0.0d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final double f86656g = 0.0d;

    static {
        f86650a = new Constants();
        f86651b = Math.log(2.0d);
        double r3 = Math.ulp(1.0d);
        f86652c = r3;
        double r4 = Math.sqrt(r3);
        f86653d = r4;
        double r5 = Math.sqrt(r4);
        f86654e = r5;
        double r6 = 1;
        f86655f = r6 / r4;
        f86656g = r6 / r5;
    }

    private Constants() {
    }
}
