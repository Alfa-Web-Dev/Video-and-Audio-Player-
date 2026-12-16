package cz.msebera.android.httpclient.protocol;

import androidx.webkit.ProxyConfig;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.util.Args;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.SAFE)
public class UriPatternMatcher<T> {
    private final Map<String, T> map;

    public UriPatternMatcher() {
        this.map = new LinkedHashMap();
    }

    public synchronized Set<Map.Entry<String, T>> entrySet() {
        monitor-enter(this);
        HashSet r3 = new HashSet(this.map.entrySet());     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Deprecated
    public synchronized Map<String, T> getObjects() {
        monitor-enter(this);
        Map<String, T> r3 = this.map;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized T lookup(String r7) {
        monitor-enter(this);
        Args.notNull(r7, "Request path");     // Catch: Throwable -> L18
        T r3 = this.map.get(r7);     // Catch: Throwable -> L18
        if (r3 != null) goto L22;
        Iterator<String> r4 = this.map.keySet().iterator();     // Catch: Throwable -> L18
        String r5 = null;
    L6:
        if (r4.hasNext() == false) goto L22;
        String r6 = r4.next();     // Catch: Throwable -> L18
        if (matchUriRequestPattern(r6, r7) == false) goto L6;
        if (r5 == null) goto L20;
        if (r5.length() < r6.length()) goto L20;
        if (r5.length() != r6.length()) goto L6;
        if (r6.endsWith(ProxyConfig.MATCH_ALL_SCHEMES) == false) goto L6;
    L20:
        r3 = this.map.get(r6);     // Catch: Throwable -> L18
        r5 = r6;
    L22:
        monitor-exit(this);
        return r3;
    L18:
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

    public synchronized void register(String r3, T r4) {
        monitor-enter(this);
        Args.notNull(r3, "URI request pattern");     // Catch: Throwable -> L6
        this.map.put(r3, r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Deprecated
    public synchronized void setHandlers(Map<String, T> r3) {
        monitor-enter(this);
        Args.notNull(r3, "Map of handlers");     // Catch: Throwable -> L6
        this.map.clear();     // Catch: Throwable -> L6
        this.map.putAll(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Deprecated
    public synchronized void setObjects(Map<String, T> r3) {
        monitor-enter(this);
        Args.notNull(r3, "Map of handlers");     // Catch: Throwable -> L6
        this.map.clear();     // Catch: Throwable -> L6
        this.map.putAll(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public String toString() {
        return this.map.toString();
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
