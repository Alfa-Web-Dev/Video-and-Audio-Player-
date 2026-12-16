package org.apache.http.impl.cookie;

import java.lang.ref.SoftReference;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.apache.http.annotation.Immutable;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public final class DateUtils {
    private static final String[] DEFAULT_PATTERNS = null;
    private static final Date DEFAULT_TWO_DIGIT_YEAR_START = null;
    public static final TimeZone GMT = null;
    public static final String PATTERN_ASCTIME = "EEE MMM d HH:mm:ss yyyy";
    public static final String PATTERN_RFC1036 = "EEEE, dd-MMM-yy HH:mm:ss zzz";
    public static final String PATTERN_RFC1123 = "EEE, dd MMM yyyy HH:mm:ss zzz";

    static final class DateFormatHolder {
        private static final ThreadLocal<SoftReference<Map<String, SimpleDateFormat>>> THREADLOCAL_FORMATS = null;

        static {
            THREADLOCAL_FORMATS = new AnonymousClass1();
        }

        DateFormatHolder() {
        }

        public static SimpleDateFormat formatFor(String r3) {
            ThreadLocal<SoftReference<Map<String, SimpleDateFormat>>> r4 = THREADLOCAL_FORMATS;
            Map<String, SimpleDateFormat> r5 = r4.get().get();
            if (r5 != null) goto L5;
            r5 = new HashMap();
            r4.set(new SoftReference(r5));
        L5:
            SimpleDateFormat r6 = r5.get(r3);
            if (r6 != null) goto L9;
            SimpleDateFormat r7 = new SimpleDateFormat(r3, Locale.US);
            r7.setTimeZone(TimeZone.getTimeZone("GMT"));
            r5.put(r3, r7);
            return r7;
        L9:
            return r6;
        }
    }

    static {
        DEFAULT_PATTERNS = new String[]{PATTERN_RFC1036, "EEE, dd MMM yyyy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy"};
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

    public static String formatDate(Date r3) {
        return formatDate(r3, "EEE, dd MMM yyyy HH:mm:ss zzz");
    }

    public static Date parseDate(String r3) throws DateParseException {
        return parseDate(r3, null, null);
    }

    public static String formatDate(Date r3, String r4) {
        if (r3 == null) goto L9;
        if (r4 == null) goto L7;
        return DateFormatHolder.formatFor(r4).format(r3);
    L7:
        throw new IllegalArgumentException("pattern is null");
    L9:
        throw new IllegalArgumentException("date is null");
    }

    public static Date parseDate(String r3, String[] r4) throws DateParseException {
        return parseDate(r3, r4, null);
    }

    public static Date parseDate(String r3, String[] r4, Date r5) throws DateParseException {
        if (r3 == null) goto L23;
        if (r4 != null) goto L5;
        r4 = DEFAULT_PATTERNS;
    L5:
        if (r5 != null) goto L8;
        r5 = DEFAULT_TWO_DIGIT_YEAR_START;
    L8:
        if (r3.length() > 1) goto L10;
    L14:
        int r6 = r4.length;
        int r7 = 0;
    L15:
        if (r7 >= r6) goto L21;
        SimpleDateFormat r8 = DateFormatHolder.formatFor(r4[r7]);
        r8.set2DigitYearStart(r5);
        return r8.parse(r3);
    L19:
        r7 = r7 + 1;
        goto L15
    L21:
        throw new DateParseException("Unable to parse the date " + r3);
    L10:
        if (r3.startsWith("'") == false) goto L14;
        if (r3.endsWith("'") == false) goto L14;
        r3 = r3.substring(1, r3.length() - 1);
        goto L14
    L23:
        throw new IllegalArgumentException("dateValue is null");
    }
}
