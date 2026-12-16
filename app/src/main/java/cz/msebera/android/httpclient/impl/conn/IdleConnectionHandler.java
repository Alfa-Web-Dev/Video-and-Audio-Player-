package cz.msebera.android.httpclient.impl.conn;

import cz.msebera.android.httpclient.HttpConnection;
import cz.msebera.android.httpclient.extras.HttpClientAndroidLog;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class IdleConnectionHandler {
    private final Map<HttpConnection, TimeValues> connectionToTimes;
    public HttpClientAndroidLog log;

    private static class TimeValues {
        private final long timeAdded;
        private final long timeExpires;

        TimeValues(long r3, long r5, TimeUnit r7) {
            this.timeAdded = r3;
            if (r5 <= 0) goto L6;
            this.timeExpires = r3 + r7.toMillis(r5);
            return;
        L6:
            this.timeExpires = Long.MAX_VALUE;
        }

        static /* synthetic */ long access$000(TimeValues r3) {
            return r3.timeExpires;
        }

        static /* synthetic */ long access$100(TimeValues r3) {
            return r3.timeAdded;
        }
    }

    public IdleConnectionHandler() {
        this.log = new HttpClientAndroidLog(getClass());
        this.connectionToTimes = new HashMap();
    }

    public void add(HttpConnection r8, long r9, TimeUnit r11) {
        long r3 = System.currentTimeMillis();
        if (this.log.isDebugEnabled() == false) goto L5;
        this.log.debug("Adding connection at: " + r3);
    L5:
        this.connectionToTimes.put(r8, new TimeValues(r3, r9, r11));
    }

    public void closeExpiredConnections() {
        long r3 = System.currentTimeMillis();
        if (this.log.isDebugEnabled() == false) goto L5;
        this.log.debug("Checking for expired connections, now: " + r3);
    L5:
        Iterator<Map.Entry<HttpConnection, TimeValues>> r4 = this.connectionToTimes.entrySet().iterator();
    L7:
        if (r4.hasNext() == false) goto L17;
        Map.Entry<HttpConnection, TimeValues> r5 = r4.next();
        HttpConnection r6 = r5.getKey();
        TimeValues r7 = r5.getValue();
        if (TimeValues.access$000(r7) > r3) goto L7;
        if (this.log.isDebugEnabled() == false) goto L18;
        this.log.debug("Closing connection, expired @: " + TimeValues.access$000(r7));
    L18:
        r6.close();     // Catch: IOException -> L15
    L15:
        e = move-exception;
        this.log.debug("I/O error closing connection", e);
        goto L7
    }

    public void closeIdleConnections(long r8) {
        long r3 = System.currentTimeMillis() - r8;
        if (this.log.isDebugEnabled() == false) goto L5;
        this.log.debug("Checking for connections, idle timeout: " + r3);
    L5:
        Iterator<Map.Entry<HttpConnection, TimeValues>> r9 = this.connectionToTimes.entrySet().iterator();
    L7:
        if (r9.hasNext() == false) goto L17;
        Map.Entry<HttpConnection, TimeValues> r10 = r9.next();
        HttpConnection r4 = r10.getKey();
        long r5 = TimeValues.access$100(r10.getValue());
        if (r5 > r3) goto L7;
        if (this.log.isDebugEnabled() == false) goto L18;
        this.log.debug("Closing idle connection, connection time: " + r5);
    L18:
        r4.close();     // Catch: IOException -> L15
    L15:
        e = move-exception;
        this.log.debug("I/O error closing connection", e);
        goto L7
    }

    public boolean remove(HttpConnection r6) {
        TimeValues r7 = this.connectionToTimes.remove(r6);
        if (r7 != null) goto L7;
        this.log.warn("Removing a connection that never existed!");
        return true;
    L7:
        if (System.currentTimeMillis() > TimeValues.access$000(r7)) goto L9;
        return true;
    L9:
        return false;
    }

    public void removeAll() {
        this.connectionToTimes.clear();
    }
}
