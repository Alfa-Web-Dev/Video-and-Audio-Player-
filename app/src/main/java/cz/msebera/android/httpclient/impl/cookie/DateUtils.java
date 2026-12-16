package cz.msebera.android.httpclient.impl.cookie;

import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class DateUtils {
    public static final TimeZone GMT = null;
    public static final String PATTERN_ASCTIME = "EEE MMM d HH:mm:ss yyyy";
    public static final String PATTERN_RFC1036 = "EEE, dd-MMM-yy HH:mm:ss zzz";
    public static final String PATTERN_RFC1123 = "EEE, dd MMM yyyy HH:mm:ss zzz";

    static {
        GMT = TimeZone.getTimeZone("GMT");
    }

    private DateUtils() {
    }

    public static String formatDate(Date r3) {
        return cz.msebera.android.httpclient.client.utils.DateUtils.formatDate(r3);
    }

    public static Date parseDate(String r3) throws DateParseException {
        return parseDate(r3, null, null);
    }

    public static String formatDate(Date r3, String r4) {
        return cz.msebera.android.httpclient.client.utils.DateUtils.formatDate(r3, r4);
    }

    public static Date parseDate(String r3, String[] r4) throws DateParseException {
        return parseDate(r3, r4, null);
    }

    public static Date parseDate(String r3, String[] r4, Date r5) throws DateParseException {
        Date r6 = cz.msebera.android.httpclient.client.utils.DateUtils.parseDate(r3, r4, r5);
        if (r6 == null) goto L6;
        return r6;
    L6:
        throw new DateParseException("Unable to parse the date " + r3);
    }
}
