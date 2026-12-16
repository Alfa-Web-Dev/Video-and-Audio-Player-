package cz.msebera.android.httpclient.conn.scheme;

import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.util.Args;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.SAFE)
@Deprecated
public final class SchemeRegistry {
    private final ConcurrentHashMap<String, Scheme> registeredSchemes;

    public SchemeRegistry() {
        this.registeredSchemes = new ConcurrentHashMap();
    }

    public final Scheme get(String r3) {
        Args.notNull(r3, "Scheme name");
        return this.registeredSchemes.get(r3);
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
        Args.notNull(r3, "Scheme");
        return this.registeredSchemes.put(r3.getName(), r3);
    }

    public void setItems(Map<String, Scheme> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.registeredSchemes.clear();
        this.registeredSchemes.putAll(r3);
    }

    public final Scheme unregister(String r3) {
        Args.notNull(r3, "Scheme name");
        return this.registeredSchemes.remove(r3);
    }

    public final Scheme getScheme(HttpHost r3) {
        Args.notNull(r3, "Host");
        return getScheme(r3.getSchemeName());
    }
}
