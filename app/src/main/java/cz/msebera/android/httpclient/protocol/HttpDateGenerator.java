package cz.msebera.android.httpclient.protocol;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.SAFE)
public class HttpDateGenerator {
    public static final TimeZone GMT = null;
    public static final String PATTERN_RFC1123 = "EEE, dd MMM yyyy HH:mm:ss zzz";
    private long dateAsLong;
    private String dateAsText;
    private final DateFormat dateformat;

    static {
        GMT = TimeZone.getTimeZone("GMT");
    }

    public HttpDateGenerator() {
        this.dateAsLong = 0;
        this.dateAsText = null;
        SimpleDateFormat r3 = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.US);
        this.dateformat = r3;
        r3.setTimeZone(GMT);
    }

    public synchronized String getCurrentDate() {
        monitor-enter(this);
        long r3 = System.currentTimeMillis();     // Catch: Throwable -> L6
        if ((r3 - this.dateAsLong) <= 1000) goto L8;
        this.dateAsText = this.dateformat.format(new Date(r3));     // Catch: Throwable -> L6
        this.dateAsLong = r3;     // Catch: Throwable -> L6
    L8:
        String r4 = this.dateAsText;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }
}
