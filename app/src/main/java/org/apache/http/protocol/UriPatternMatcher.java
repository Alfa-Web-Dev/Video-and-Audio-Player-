package org.apache.http.protocol;

import androidx.webkit.ProxyConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class UriPatternMatcher {
    private final Map map;

    public UriPatternMatcher() {
        this.map = new HashMap();
    }

    public synchronized Object lookup(String r7) {
        monitor-enter(this);
        if (r7 == null) goto L28;
        int r3 = r7.indexOf("?");     // Catch: Throwable -> L7
        if (r3 == (-1)) goto L9;
        r7 = r7.substring(0, r3);     // Catch: Throwable -> L7
    L9:
        Object r4 = this.map.get(r7);     // Catch: Throwable -> L7
        if (r4 != null) goto L25;
        Iterator r5 = this.map.keySet().iterator();     // Catch: Throwable -> L7
        String r6 = null;
    L13:
        if (r5.hasNext() == false) goto L25;
        String r8 = (String) r5.next();     // Catch: Throwable -> L7
        if (matchUriRequestPattern(r8, r7) == false) goto L13;
        if (r6 == null) goto L23;
        if (r6.length() < r8.length()) goto L23;
        if (r6.length() != r8.length()) goto L13;
        if (r8.endsWith(ProxyConfig.MATCH_ALL_SCHEMES) == false) goto L13;
    L23:
        r4 = this.map.get(r8);     // Catch: Throwable -> L7
        r6 = r8;
    L25:
        monitor-exit(this);
        return r4;
    L28:
        throw new IllegalArgumentException("Request URI may not be null");     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        throw th;
    }

    protected boolean matchUriRequestPattern(String r5, String r6) {
        if (r5.equals(ProxyConfig.MATCH_ALL_SCHEMES) == false) goto L6;
        return true;
    L6:
        if (r5.endsWith(ProxyConfig.MATCH_ALL_SCHEMES) == false) goto L10;
        if (r6.startsWith(r5.substring(0, r5.length() - 1)) == false) goto L10;
    L13:
        return true;
    L10:
        if (r5.startsWith(ProxyConfig.MATCH_ALL_SCHEMES) == true) goto L12;
    L14:
        return false;
    L12:
        if (r6.endsWith(r5.substring(1, r5.length())) == false) goto L14;
        goto L13
    }

    public synchronized void register(String r3, Object r4) {
        monitor-enter(this);
        if (r3 == null) goto L10;
        this.map.put(r3, r4);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L10:
        throw new IllegalArgumentException("URI request pattern may not be null");     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized void setHandlers(Map r3) {
        monitor-enter(this);
        if (r3 == null) goto L10;
        this.map.clear();     // Catch: Throwable -> L7
        this.map.putAll(r3);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L10:
        throw new IllegalArgumentException("Map of handlers may not be null");     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized void setObjects(Map r3) {
        monitor-enter(this);
        if (r3 == null) goto L10;
        this.map.clear();     // Catch: Throwable -> L7
        this.map.putAll(r3);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L10:
        throw new IllegalArgumentException("Map of handlers may not be null");     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized void unregister(String r3) {
        monitor-enter(this);
        if (r3 != null) goto L12;
        monitor-exit(this);
        return;
    L12:
        this.map.remove(r3);     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
