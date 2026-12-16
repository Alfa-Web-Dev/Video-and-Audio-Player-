package kotlin.time;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\b¨\u0006\u0010"}, d2 = {"Lkotlin/time/DurationUnit;", "", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "<init>", "(Ljava/lang/String;ILjava/util/concurrent/TimeUnit;)V", "a", "Ljava/util/concurrent/TimeUnit;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/util/concurrent/TimeUnit;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "e", "f", "g", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final enum DurationUnit extends Enum<DurationUnit> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final DurationUnit f91001b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final DurationUnit f91002c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final DurationUnit f91003d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final DurationUnit f91004e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final DurationUnit f91005f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final DurationUnit f91006g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final DurationUnit f91007h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ DurationUnit[] f91008i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f91009j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TimeUnit f91010a;

    static {
        f91001b = new DurationUnit("NANOSECONDS", 0, TimeUnit.NANOSECONDS);
        f91002c = new DurationUnit("MICROSECONDS", 1, TimeUnit.MICROSECONDS);
        f91003d = new DurationUnit("MILLISECONDS", 2, TimeUnit.MILLISECONDS);
        f91004e = new DurationUnit("SECONDS", 3, TimeUnit.SECONDS);
        f91005f = new DurationUnit("MINUTES", 4, TimeUnit.MINUTES);
        f91006g = new DurationUnit("HOURS", 5, TimeUnit.HOURS);
        f91007h = new DurationUnit("DAYS", 6, TimeUnit.DAYS);
        DurationUnit[] r3 = d();
        f91008i = r3;
        f91009j = EnumEntriesKt.a(r3);
    }

    private DurationUnit(String r3, int r4, TimeUnit r5) {
        super(r3, r4);
        this.f91010a = r5;
    }

    private static final /* synthetic */ DurationUnit[] d() {
        return new DurationUnit[]{f91001b, f91002c, f91003d, f91004e, f91005f, f91006g, f91007h};
    }

    public static DurationUnit valueOf(String r3) {
        return (DurationUnit) Enum.valueOf(DurationUnit.class, r3);
    }

    public static DurationUnit[] values() {
        return (DurationUnit[]) f91008i.clone();
    }

    public final TimeUnit h() {
        return this.f91010a;
    }
}
