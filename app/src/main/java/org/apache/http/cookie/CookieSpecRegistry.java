package org.apache.http.cookie;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.http.annotation.ThreadSafe;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
@ThreadSafe
public final class CookieSpecRegistry {
    private final ConcurrentHashMap<String, CookieSpecFactory> registeredSpecs;

    public CookieSpecRegistry() {
        this.registeredSpecs = new ConcurrentHashMap();
    }

    public CookieSpec getCookieSpec(String r3, HttpParams r4) throws IllegalStateException {
        if (r3 == null) goto L10;
        CookieSpecFactory r5 = this.registeredSpecs.get(r3.toLowerCase(Locale.ENGLISH));
        if (r5 == null) goto L8;
        return r5.newInstance(r4);
    L8:
        throw new IllegalStateException("Unsupported cookie spec: " + r3);
    L10:
        throw new IllegalArgumentException("Name may not be null");
    }

    public List<String> getSpecNames() {
        return new ArrayList(this.registeredSpecs.keySet());
    }

    public void register(String r3, CookieSpecFactory r4) {
        if (r3 == null) goto L9;
        if (r4 == null) goto L7;
        this.registeredSpecs.put(r3.toLowerCase(Locale.ENGLISH), r4);
        return;
    L7:
        throw new IllegalArgumentException("Cookie spec factory may not be null");
    L9:
        throw new IllegalArgumentException("Name may not be null");
    }

    public void setItems(Map<String, CookieSpecFactory> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.registeredSpecs.clear();
        this.registeredSpecs.putAll(r3);
    }

    public void unregister(String r3) {
        if (r3 == null) goto L6;
        this.registeredSpecs.remove(r3.toLowerCase(Locale.ENGLISH));
        return;
    L6:
        throw new IllegalArgumentException("Id may not be null");
    }

    public CookieSpec getCookieSpec(String r3) throws IllegalStateException {
        return getCookieSpec(r3, null);
    }
}
