package cz.msebera.android.httpclient.client.utils;

import cz.msebera.android.httpclient.util.Args;
import java.lang.ref.SoftReference;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes6.dex */
public final class DateUtils {
    private static final String[] DEFAULT_PATTERNS = null;
    private static final Date DEFAULT_TWO_DIGIT_YEAR_START = null;
    public static final TimeZone GMT = null;
    public static final String PATTERN_ASCTIME = "EEE MMM d HH:mm:ss yyyy";
    public static final String PATTERN_RFC1036 = "EEE, dd-MMM-yy HH:mm:ss zzz";
    public static final String PATTERN_RFC1123 = "EEE, dd MMM yyyy HH:mm:ss zzz";

    static final class DateFormatHolder {
        private static final ThreadLocal<SoftReference<Map<String, SimpleDateFormat>>> THREADLOCAL_FORMATS = null;

        static {
            THREADLOCAL_FORMATS = new ThreadLocal();
        }

        DateFormatHolder() {
        }

        public static void clearThreadLocal() {
            THREADLOCAL_FORMATS.remove();
        }

        public static SimpleDateFormat formatFor(String r3) {
            ThreadLocal<SoftReference<Map<String, SimpleDateFormat>>> r4 = THREADLOCAL_FORMATS;
            SoftReference<Map<String, SimpleDateFormat>> r5 = r4.get();
            if (r5 != null) goto L5;
            Map<String, SimpleDateFormat> r6 = null;
        L6:
            if (r6 != null) goto L8;
            r6 = new HashMap();
            r4.set(new SoftReference(r6));
        L8:
            SimpleDateFormat r7 = r6.get(r3);
            if (r7 != null) goto L12;
            SimpleDateFormat r8 = new SimpleDateFormat(r3, Locale.US);
            r8.setTimeZone(TimeZone.getTimeZone("GMT"));
            r6.put(r3, r8);
            return r8;
        L12:
            return r7;
        L5:
            r6 = r5.get();
            goto L6
        }
    }

    static {
        DEFAULT_PATTERNS = new String[]{"EEE, dd MMM yyyy HH:mm:ss zzz", "EEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy"};
        TimeZone r3 = TimeZone.getTimeZone("GMT");
        GMT = r3;
        Calendar r4 = Calendar.getInstance();
        r4.setTimeZone(r3);
        r4.set(2000, 0, 1, 0, 0, 0);
        r4.set(14, 0);
        DEFAULT_TWO_DIGIT_YEAR_START = r4.getTime();
    }

    private DateUtils() {
    }

    public static void clearThreadLocal() {
        DateFormatHolder.clearThreadLocal();
    }

    public static String formatDate(Date r3) {
        return formatDate(r3, "EEE, dd MMM yyyy HH:mm:ss zzz");
    }

    public static Date parseDate(String r3) {
        return parseDate(r3, null, null);
    }

    public static String formatDate(Date r3, String r4) {
        Args.notNull(r3, "Date");
        Args.notNull(r4, "Pattern");
        return DateFormatHolder.formatFor(r4).format(r3);
    }

    public static Date parseDate(String r3, String[] r4) {
        return parseDate(r3, r4, null);
    }

    public static Date parseDate(String r5, String[] r6, Date r7) {
        Args.notNull(r5, "Date value");
        if (r6 != null) goto L6;
        r6 = DEFAULT_PATTERNS;
    L6:
        if (r7 != null) goto L10;
        r7 = DEFAULT_TWO_DIGIT_YEAR_START;
    L10:
        if (r5.length() > 1) goto L12;
    L16:
        int r3 = r6.length;
        int r4 = 0;
    L17:
        if (r4 >= r3) goto L22;
        SimpleDateFormat r8 = DateFormatHolder.formatFor(r6[r4]);
        r8.set2DigitYearStart(r7);
        ParsePosition r9 = new ParsePosition(0);
        Date r10 = r8.parse(r5, r9);
        if (r9.getIndex() != 0) goto L20;
        r4 = r4 + 1;
        goto L17
    L20:
        return r10;
    L22:
        return null;
    L12:
        if (r5.startsWith("'") == false) goto L16;
        if (r5.endsWith("'") == false) goto L16;
        r5 = r5.substring(1, r5.length() - 1);
        goto L16
    }
}
