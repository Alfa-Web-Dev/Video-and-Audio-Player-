package org.apache.http.auth;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.http.annotation.ThreadSafe;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
@ThreadSafe
public final class AuthSchemeRegistry {
    private final ConcurrentHashMap<String, AuthSchemeFactory> registeredSchemes;

    public AuthSchemeRegistry() {
        this.registeredSchemes = new ConcurrentHashMap();
    }

    public AuthScheme getAuthScheme(String r3, HttpParams r4) throws IllegalStateException {
        if (r3 == null) goto L10;
        AuthSchemeFactory r5 = this.registeredSchemes.get(r3.toLowerCase(Locale.ENGLISH));
        if (r5 == null) goto L8;
        return r5.newInstance(r4);
    L8:
        throw new IllegalStateException("Unsupported authentication scheme: " + r3);
    L10:
        throw new IllegalArgumentException("Name may not be null");
    }

    public List<String> getSchemeNames() {
        return new ArrayList(this.registeredSchemes.keySet());
    }

    public void register(String r3, AuthSchemeFactory r4) {
        if (r3 == null) goto L9;
        if (r4 == null) goto L7;
        this.registeredSchemes.put(r3.toLowerCase(Locale.ENGLISH), r4);
        return;
    L7:
        throw new IllegalArgumentException("Authentication scheme factory may not be null");
    L9:
        throw new IllegalArgumentException("Name may not be null");
    }

    public void setItems(Map<String, AuthSchemeFactory> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.registeredSchemes.clear();
        this.registeredSchemes.putAll(r3);
    }

    public void unregister(String r3) {
        if (r3 == null) goto L6;
        this.registeredSchemes.remove(r3.toLowerCase(Locale.ENGLISH));
        return;
    L6:
        throw new IllegalArgumentException("Name may not be null");
    }
}
