package kotlin.time;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"", "value", "Lkotlin/time/DurationUnit;", "sourceUnit", "targetUnit", "a", "(DLkotlin/time/DurationUnit;Lkotlin/time/DurationUnit;)D", "", "c", "(JLkotlin/time/DurationUnit;Lkotlin/time/DurationUnit;)J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/time/DurationUnitKt")
class DurationUnitKt__DurationUnitJvmKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f91011a = null;

        static {
            int[] r3 = new int[TimeUnit.values().length];
            r3[TimeUnit.NANOSECONDS.ordinal()] = 1;     // Catch: NoSuchFieldError -> L12
        L21:
            r3[TimeUnit.MICROSECONDS.ordinal()] = 2;     // Catch: NoSuchFieldError -> L13
        L31:
            r3[TimeUnit.MILLISECONDS.ordinal()] = 3;     // Catch: NoSuchFieldError -> L14
        L23:
            r3[TimeUnit.SECONDS.ordinal()] = 4;     // Catch: NoSuchFieldError -> L15
        L25:
            r3[TimeUnit.MINUTES.ordinal()] = 5;     // Catch: NoSuchFieldError -> L16
        L19:
            r3[TimeUnit.HOURS.ordinal()] = 6;     // Catch: NoSuchFieldError -> L17
        L27:
            r3[TimeUnit.DAYS.ordinal()] = 7;     // Catch: NoSuchFieldError -> L18
        L10:
            f91011a = r3;
        }
    }

    public static final double a(double r6, DurationUnit r8, DurationUnit r9) {
        Intrinsics.h(r8, "sourceUnit");
        Intrinsics.h(r9, "targetUnit");
        long r3 = r9.h().convert(1, r8.h());
        if (r3 <= 0) goto L7;
        return r6 * r3;
    L7:
        return r6 / r8.h().convert(1, r9.h());
    }

    public static final long b(long r3, DurationUnit r4, DurationUnit r5) {
        Intrinsics.h(r4, "sourceUnit");
        Intrinsics.h(r5, "targetUnit");
        return r5.h().convert(r3, r4.h());
    }

    public static final long c(long r3, DurationUnit r4, DurationUnit r5) {
        Intrinsics.h(r4, "sourceUnit");
        Intrinsics.h(r5, "targetUnit");
        return r5.h().convert(r3, r4.h());
    }
}
