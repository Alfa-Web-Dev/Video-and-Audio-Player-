package io.ktor.util.date;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a=\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0010\u001a\u00020\u0002*\u00020\u000f2\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\r\u0010\u0012\u001a\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0013\"\u001c\u0010\u0017\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016¨\u0006\u0018"}, d2 = {"", CampaignEx.JSON_KEY_TIMESTAMP, "Lio/ktor/util/date/GMTDate;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Long;)Lio/ktor/util/date/GMTDate;", "", "seconds", "minutes", "hours", "dayOfMonth", "Lio/ktor/util/date/Month;", "month", "year", "a", "(IIIILio/ktor/util/date/Month;I)Lio/ktor/util/date/GMTDate;", "Ljava/util/Calendar;", "e", "(Ljava/util/Calendar;Ljava/lang/Long;)Lio/ktor/util/date/GMTDate;", "d", "()J", "Ljava/util/TimeZone;", "kotlin.jvm.PlatformType", "Ljava/util/TimeZone;", "GMT_TIMEZONE", "ktor-utils"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class DateJvmKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final TimeZone f83986a = null;

    static {
        f83986a = TimeZone.getTimeZone("GMT");
    }

    public static final GMTDate a(int r3, int r4, int r5, int r6, Month r7, int r8) {
        Intrinsics.h(r7, "month");
        Calendar r9 = Calendar.getInstance(f83986a, Locale.ROOT);
        Intrinsics.e(r9);
        r9.set(1, r8);
        r9.set(2, r7.ordinal());
        r9.set(5, r6);
        r9.set(11, r5);
        r9.set(12, r4);
        r9.set(13, r3);
        r9.set(14, 0);
        return e(r9, null);
    }

    public static final GMTDate b(Long r3) {
        Calendar r4 = Calendar.getInstance(f83986a, Locale.ROOT);
        Intrinsics.e(r4);
        return e(r4, r3);
    }

    public static /* synthetic */ GMTDate c(Long r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r3 = null;
    L6:
        return b(r3);
    }

    public static final long d() {
        return System.currentTimeMillis();
    }

    public static final GMTDate e(Calendar r11, Long r12) {
        Intrinsics.h(r11, "<this>");
        if (r12 == null) goto L5;
        r11.setTimeInMillis(r12.longValue());
    L5:
        int r3 = r11.get(13);
        int r4 = r11.get(12);
        int r5 = r11.get(11);
        int r6 = (r11.get(7) + 5) % 7;
        return new GMTDate(r3, r4, r5, WeekDay.f84021b.a(r6), r11.get(5), r11.get(6), Month.f84006b.a(r11.get(2)), r11.get(1), r11.getTimeInMillis());
    }
}
