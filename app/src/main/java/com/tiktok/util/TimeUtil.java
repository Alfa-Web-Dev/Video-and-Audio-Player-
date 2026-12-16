package com.tiktok.util;

import android.annotation.SuppressLint;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes6.dex */
public class TimeUtil {

    @SuppressLint({"ConstantLocale"})
    private static final DateFormat sFormate = null;
    private static final SimpleDateFormat sdf = null;

    static {
        sFormate = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault());
        sdf = new SimpleDateFormat("yyyy-MM-dd");
    }

    public TimeUtil() {
    }

    public static String dateStr(int r3) {
        Calendar r4 = Calendar.getInstance();     // Catch: Throwable -> L7
        if (r3 == 0) goto L5;
        r4.add(5, r3);     // Catch: Throwable -> L7
    L5:
        return sdf.format(r4.getTime());
    L7:
        return "";
    }

    public static String getISO8601Timestamp(Date r3) {
        TimeZone r4 = TimeZone.getTimeZone("UTC");     // Catch: Throwable -> L4
        DateFormat r5 = sFormate;     // Catch: Throwable -> L4
        r5.setTimeZone(r4);     // Catch: Throwable -> L4
        return r5.format(r3);
    L4:
        return "";
    }

    public static boolean isNowAfter(String r3, int r4) {
        return dateStr(-r4).equals(r3);
    L5:
        return false;
    }

    public static String getISO8601Timestamp() {
        return getISO8601Timestamp(new Date());
    L4:
        return "";
    }
}
