package com.google.android.material.datepicker;

import androidx.annotation.Nullable;
import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
class TimeSource {
    private static final TimeSource SYSTEM_TIME_SOURCE = null;

    @Nullable
    private final Long fixedTimeMs;

    @Nullable
    private final TimeZone fixedTimeZone;

    static {
        SYSTEM_TIME_SOURCE = new TimeSource(null, null);
    }

    private TimeSource(@Nullable Long r3, @Nullable TimeZone r4) {
        this.fixedTimeMs = r3;
        this.fixedTimeZone = r4;
    }

    static TimeSource fixed(long r3, @Nullable TimeZone r4) {
        return new TimeSource(Long.valueOf(r3), r4);
    }

    static TimeSource system() {
        return SYSTEM_TIME_SOURCE;
    }

    Calendar now() {
        return now(this.fixedTimeZone);
    }

    static TimeSource fixed(long r3) {
        return new TimeSource(Long.valueOf(r3), null);
    }

    Calendar now(@Nullable TimeZone r3) {
        if (r3 != null) goto L4;
        Calendar r4 = Calendar.getInstance();
    L5:
        Long r5 = this.fixedTimeMs;
        if (r5 == null) goto L8;
        r4.setTimeInMillis(r5.longValue());
    L8:
        return r4;
    L4:
        r4 = Calendar.getInstance(r3);
        goto L5
    }
}
