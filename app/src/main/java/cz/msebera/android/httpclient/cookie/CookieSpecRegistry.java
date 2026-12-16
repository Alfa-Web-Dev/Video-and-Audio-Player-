package cz.msebera.android.httpclient.cookie;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.config.Lookup;
import cz.msebera.android.httpclient.params.HttpParams;
import cz.msebera.android.httpclient.util.Args;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.SAFE)
@Deprecated
public final class CookieSpecRegistry implements Lookup<CookieSpecProvider> {
    private final ConcurrentHashMap<String, CookieSpecFactory> registeredSpecs;

    public CookieSpecRegistry() {
        this.registeredSpecs = new ConcurrentHashMap();
    }

    public CookieSpec getCookieSpec(String r3, HttpParams r4) throws IllegalStateException {
        Args.notNull(r3, "Name");
        CookieSpecFactory r5 = this.registeredSpecs.get(r3.toLowerCase(Locale.ENGLISH));
        if (r5 == null) goto L7;
        return r5.newInstance(r4);
    L7:
        throw new IllegalStateException("Unsupported cookie spec: " + r3);
    }

    public List<String> getSpecNames() {
        return new ArrayList(this.registeredSpecs.keySet());
    }

    @Override // cz.msebera.android.httpclient.config.Lookup
    public /* bridge */ /* synthetic */ CookieSpecProvider lookup(String r3) {
        return lookup(r3);
    }

    public void register(String r3, CookieSpecFactory r4) {
        Args.notNull(r3, "Name");
        Args.notNull(r4, "Cookie spec factory");
        this.registeredSpecs.put(r3.toLowerCase(Locale.ENGLISH), r4);
    }

    public void setItems(Map<String, CookieSpecFactory> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.registeredSpecs.clear();
        this.registeredSpecs.putAll(r3);
    }

    public void unregister(String r3) {
        Args.notNull(r3, "Id");
        this.registeredSpecs.remove(r3.toLowerCase(Locale.ENGLISH));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // cz.msebera.android.httpclient.config.Lookup
    public CookieSpecProvider lookup(final String r3) {
        return new AnonymousClass1(this, r3);
    }

    public CookieSpec getCookieSpec(String r3) throws IllegalStateException {
        return getCookieSpec(r3, null);
    }
}
