package org.apache.http.conn.scheme;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.http.HttpHost;
import org.apache.http.annotation.ThreadSafe;

/* JADX INFO: loaded from: classes7.dex */
@ThreadSafe
public final class SchemeRegistry {
    private final ConcurrentHashMap<String, Scheme> registeredSchemes;

    public SchemeRegistry() {
        this.registeredSchemes = new ConcurrentHashMap();
    }

    public final Scheme get(String r3) {
        if (r3 == null) goto L6;
        return this.registeredSchemes.get(r3);
    L6:
        throw new IllegalArgumentException("Name must not be null.");
    }

    public final Scheme getScheme(String r4) {
        Scheme r3 = get(r4);
        if (r3 == null) goto L6;
        return r3;
    L6:
        throw new IllegalStateException("Scheme '" + r4 + "' not registered.");
    }

    public final List<String> getSchemeNames() {
        return new ArrayList(this.registeredSchemes.keySet());
    }

    public final Scheme register(Scheme r3) {
        if (r3 == null) goto L6;
        return this.registeredSchemes.put(r3.getName(), r3);
    L6:
        throw new IllegalArgumentException("Scheme must not be null.");
    }

    public void setItems(Map<String, Scheme> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.registeredSchemes.clear();
        this.registeredSchemes.putAll(r3);
    }

    public final Scheme unregister(String r3) {
        if (r3 == null) goto L6;
        return this.registeredSchemes.remove(r3);
    L6:
        throw new IllegalArgumentException("Name must not be null.");
    }

    public final Scheme getScheme(HttpHost r3) {
        if (r3 == null) goto L6;
        return getScheme(r3.getSchemeName());
    L6:
        throw new IllegalArgumentException("Host must not be null.");
    }
}
