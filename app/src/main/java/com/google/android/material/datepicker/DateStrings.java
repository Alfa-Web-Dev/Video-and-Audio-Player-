package com.google.android.material.datepicker;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.core.util.Pair;
import com.google.android.material.R;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
class DateStrings {
    private DateStrings() {
    }

    static Pair<String, String> getDateRangeString(@Nullable Long r3, @Nullable Long r4) {
        return getDateRangeString(r3, r4, null);
    }

    static String getDateString(long r3) {
        return getDateString(r3, null);
    }

    static String getDayContentDescription(Context r3, long r4, boolean r5, boolean r6, boolean r7) {
        String r8 = getOptionalYearMonthDayOfWeekDay(r4);
        if (r5 == false) goto L5;
        r8 = String.format(r3.getString(R.string.mtrl_picker_today_description), new Object[]{r8});
    L5:
        if (r6 == true) goto L7;
        if (r7 == true) goto L10;
        return r8;
    L10:
        return String.format(r3.getString(R.string.mtrl_picker_end_date_description), new Object[]{r8});
    L7:
        return String.format(r3.getString(R.string.mtrl_picker_start_date_description), new Object[]{r8});
    }

    static String getMonthDay(long r3) {
        return getMonthDay(r3, Locale.getDefault());
    }

    static String getMonthDayOfWeekDay(long r3) {
        return getMonthDayOfWeekDay(r3, Locale.getDefault());
    }

    static String getOptionalYearMonthDayOfWeekDay(long r3) {
        if (isDateWithinCurrentYear(r3) == false) goto L7;
        return getMonthDayOfWeekDay(r3);
    L7:
        return getYearMonthDayOfWeekDay(r3);
    }

    static String getYearContentDescription(Context r3, int r4) {
        if (UtcDates.getTodayCalendar().get(1) != r4) goto L7;
        return String.format(r3.getString(R.string.mtrl_picker_navigate_to_current_year_description), new Object[]{Integer.valueOf(r4)});
    L7:
        return String.format(r3.getString(R.string.mtrl_picker_navigate_to_year_description), new Object[]{Integer.valueOf(r4)});
    }

    static String getYearMonth(long r3) {
        return UtcDates.getYearMonthFormat(Locale.getDefault()).format(new Date(r3));
    }

    static String getYearMonthDay(long r3) {
        return getYearMonthDay(r3, Locale.getDefault());
    }

    static String getYearMonthDayOfWeekDay(long r3) {
        return getYearMonthDayOfWeekDay(r3, Locale.getDefault());
    }

    private static boolean isDateWithinCurrentYear(long r3) {
        Calendar r4 = UtcDates.getTodayCalendar();
        Calendar r5 = UtcDates.getUtcCalendar();
        r5.setTimeInMillis(r3);
        if (r4.get(1) != r5.get(1)) goto L5;
        return true;
    L5:
        return false;
    }

    static Pair<String, String> getDateRangeString(@Nullable Long r5, @Nullable Long r6, @Nullable SimpleDateFormat r7) {
        if (r5 != null) goto L7;
        if (r6 != null) goto L7;
        return Pair.create(null, null);
    L7:
        if (r5 == null) goto L9;
        if (r6 == null) goto L12;
        Calendar r3 = UtcDates.getTodayCalendar();
        Calendar r4 = UtcDates.getUtcCalendar();
        r4.setTimeInMillis(r5.longValue());
        Calendar r8 = UtcDates.getUtcCalendar();
        r8.setTimeInMillis(r6.longValue());
        if (r7 == null) goto L18;
        Date r9 = new Date(r5.longValue());
        Date r10 = new Date(r6.longValue());
        return Pair.create(r7.format(r9), r7.format(r10));
    L18:
        if (r4.get(1) != r8.get(1)) goto L26;
        if (r4.get(1) != r3.get(1)) goto L24;
        return Pair.create(getMonthDay(r5.longValue(), Locale.getDefault()), getMonthDay(r6.longValue(), Locale.getDefault()));
    L24:
        return Pair.create(getMonthDay(r5.longValue(), Locale.getDefault()), getYearMonthDay(r6.longValue(), Locale.getDefault()));
    L26:
        return Pair.create(getYearMonthDay(r5.longValue(), Locale.getDefault()), getYearMonthDay(r6.longValue(), Locale.getDefault()));
    L12:
        return Pair.create(getDateString(r5.longValue(), r7), null);
    L9:
        return Pair.create(null, getDateString(r6.longValue(), r7));
    }

    static String getDateString(long r3, @Nullable SimpleDateFormat r4) {
        if (r4 == null) goto L6;
        return r4.format(new Date(r3));
    L6:
        if (isDateWithinCurrentYear(r3) == false) goto L10;
        return getMonthDay(r3);
    L10:
        return getYearMonthDay(r3);
    }

    static String getMonthDay(long r3, Locale r4) {
        return UtcDates.getAbbrMonthDayFormat(r4).format(new Date(r3));
    }

    static String getMonthDayOfWeekDay(long r3, Locale r4) {
        return UtcDates.getMonthWeekdayDayFormat(r4).format(new Date(r3));
    }

    static String getYearMonthDay(long r3, Locale r4) {
        return UtcDates.getYearAbbrMonthDayFormat(r4).format(new Date(r3));
    }

    static String getYearMonthDayOfWeekDay(long r3, Locale r4) {
        return UtcDates.getYearMonthWeekdayDayFormat(r4).format(new Date(r3));
    }
}
