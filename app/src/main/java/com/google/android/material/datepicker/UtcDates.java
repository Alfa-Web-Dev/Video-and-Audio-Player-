package com.google.android.material.datepicker;

import android.annotation.TargetApi;
import android.content.res.Resources;
import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.R;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
class UtcDates {
    static final String UTC = "UTC";
    static AtomicReference<TimeSource> timeSourceRef;

    static {
        timeSourceRef = new AtomicReference();
    }

    private UtcDates() {
    }

    static long canonicalYearMonthDay(long r3) {
        Calendar r4 = getUtcCalendar();
        r4.setTimeInMillis(r3);
        return getDayCopy(r4).getTimeInMillis();
    }

    private static int findCharactersInDateFormatPattern(@NonNull String r3, @NonNull String r4, int r5, int r6) {
    L2:
        if (r6 < 0) goto L17;
        if (r6 >= r3.length()) goto L17;
        if (r4.indexOf(r3.charAt(r6)) != (-1)) goto L17;
        if (r3.charAt(r6) != '\'') goto L16;
    L9:
        r6 = r6 + r5;
        if (r6 < 0) goto L16;
        if (r6 >= r3.length()) goto L16;
        if (r3.charAt(r6) != '\'') goto L9;
    L16:
        r6 = r6 + r5;
    L17:
        return r6;
    }

    @TargetApi(24)
    static DateFormat getAbbrMonthDayFormat(Locale r3) {
        return getAndroidFormat("MMMd", r3);
    }

    @TargetApi(24)
    private static DateFormat getAndroidFormat(String r3, Locale r4) {
        DateFormat r5 = DateFormat.getInstanceForSkeleton(r3, r4);
        r5.setTimeZone(getUtcAndroidTimeZone());
        r5.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
        return r5;
    }

    @NonNull
    static String getDatePatternAsInputFormat(@NonNull String r3) {
        return r3.replaceAll("[^dMy/\\-.]", "").replaceAll("d{1,2}", "dd").replaceAll("M{1,2}", "MM").replaceAll("y{1,4}", "yyyy").replaceAll("\\.$", "").replaceAll("My", "M/y");
    }

    static Calendar getDayCopy(Calendar r4) {
        Calendar r5 = getUtcCalendarOf(r4);
        Calendar r3 = getUtcCalendar();
        r3.set(r5.get(1), r5.get(2), r5.get(5));
        return r3;
    }

    static SimpleDateFormat getDefaultTextInputFormat() {
        SimpleDateFormat r3 = new SimpleDateFormat(getDatePatternAsInputFormat(((SimpleDateFormat) java.text.DateFormat.getDateInstance(3, Locale.getDefault())).toPattern()), Locale.getDefault());
        r3.setTimeZone(getTimeZone());
        r3.setLenient(false);
        return r3;
    }

    static String getDefaultTextInputHint(Resources r6, SimpleDateFormat r7) {
        String r8 = r7.toPattern();
        String r3 = r6.getString(R.string.mtrl_picker_text_input_year_abbr);
        String r4 = r6.getString(R.string.mtrl_picker_text_input_month_abbr);
        String r9 = r6.getString(R.string.mtrl_picker_text_input_day_abbr);
        if (Locale.getDefault().getLanguage().equals(Locale.KOREAN.getLanguage()) == false) goto L6;
        r8 = r8.replaceAll("d+", "d").replaceAll("M+", "M").replaceAll("y+", "y");
    L6:
        return r8.replace("d", r9).replace("M", r4).replace("y", r3);
    }

    private static java.text.DateFormat getFormat(int r3, Locale r4) {
        java.text.DateFormat r5 = java.text.DateFormat.getDateInstance(r3, r4);
        r5.setTimeZone(getTimeZone());
        return r5;
    }

    static java.text.DateFormat getFullFormat() {
        return getFullFormat(Locale.getDefault());
    }

    static java.text.DateFormat getMediumFormat() {
        return getMediumFormat(Locale.getDefault());
    }

    static java.text.DateFormat getMediumNoYear() {
        return getMediumNoYear(Locale.getDefault());
    }

    @TargetApi(24)
    static DateFormat getMonthWeekdayDayFormat(Locale r3) {
        return getAndroidFormat("MMMMEEEEd", r3);
    }

    static java.text.DateFormat getNormalizedFormat(@NonNull java.text.DateFormat r3) {
        java.text.DateFormat r4 = (java.text.DateFormat) r3.clone();
        r4.setTimeZone(getTimeZone());
        return r4;
    }

    static SimpleDateFormat getSimpleFormat(String r3) {
        return getSimpleFormat(r3, Locale.getDefault());
    }

    static TimeSource getTimeSource() {
        TimeSource r3 = timeSourceRef.get();
        if (r3 == null) goto L5;
        return r3;
    L5:
        return TimeSource.system();
    }

    private static TimeZone getTimeZone() {
        return TimeZone.getTimeZone(UTC);
    }

    static Calendar getTodayCalendar() {
        Calendar r3 = getTimeSource().now();
        r3.set(11, 0);
        r3.set(12, 0);
        r3.set(13, 0);
        r3.set(14, 0);
        r3.setTimeZone(getTimeZone());
        return r3;
    }

    @TargetApi(24)
    private static android.icu.util.TimeZone getUtcAndroidTimeZone() {
        return android.icu.util.TimeZone.getTimeZone(UTC);
    }

    static Calendar getUtcCalendar() {
        return getUtcCalendarOf(null);
    }

    static Calendar getUtcCalendarOf(@Nullable Calendar r3) {
        Calendar r4 = Calendar.getInstance(getTimeZone());
        if (r3 != null) goto L6;
        r4.clear();
        return r4;
    L6:
        r4.setTimeInMillis(r3.getTimeInMillis());
        return r4;
    }

    @TargetApi(24)
    static DateFormat getYearAbbrMonthDayFormat(Locale r3) {
        return getAndroidFormat("yMMMd", r3);
    }

    @TargetApi(24)
    static DateFormat getYearMonthFormat(Locale r3) {
        return getAndroidFormat("yMMMM", r3);
    }

    @TargetApi(24)
    static DateFormat getYearMonthWeekdayDayFormat(Locale r3) {
        return getAndroidFormat("yMMMMEEEEd", r3);
    }

    @NonNull
    private static String removeYearFromDateFormatPattern(@NonNull String r5) {
        int r3 = findCharactersInDateFormatPattern(r5, "yY", 1, 0);
        if (r3 < r5.length()) goto L5;
        return r5;
    L5:
        String r4 = "EMd";
        int r6 = findCharactersInDateFormatPattern(r5, "EMd", 1, r3);
        if (r6 >= r5.length()) goto L9;
        r4 = "EMd,";
    L9:
        return r5.replace(r5.substring(findCharactersInDateFormatPattern(r5, r4, -1, r3) + 1, r6), " ").trim();
    }

    static void setTimeSource(@Nullable TimeSource r3) {
        timeSourceRef.set(r3);
    }

    static java.text.DateFormat getFullFormat(Locale r3) {
        return getFormat(0, r3);
    }

    static java.text.DateFormat getMediumFormat(Locale r3) {
        return getFormat(2, r3);
    }

    static java.text.DateFormat getMediumNoYear(Locale r3) {
        SimpleDateFormat r4 = (SimpleDateFormat) getMediumFormat(r3);
        r4.applyPattern(removeYearFromDateFormatPattern(r4.toPattern()));
        return r4;
    }

    private static SimpleDateFormat getSimpleFormat(String r3, Locale r4) {
        SimpleDateFormat r5 = new SimpleDateFormat(r3, r4);
        r5.setTimeZone(getTimeZone());
        return r5;
    }
}
