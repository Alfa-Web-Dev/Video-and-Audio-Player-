package cz.msebera.android.httpclient.auth;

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
public final class AuthSchemeRegistry implements Lookup<AuthSchemeProvider> {
    private final ConcurrentHashMap<String, AuthSchemeFactory> registeredSchemes;

    public AuthSchemeRegistry() {
        this.registeredSchemes = new ConcurrentHashMap();
    }

    public AuthScheme getAuthScheme(String r3, HttpParams r4) throws IllegalStateException {
        Args.notNull(r3, "Name");
        AuthSchemeFactory r5 = this.registeredSchemes.get(r3.toLowerCase(Locale.ENGLISH));
        if (r5 == null) goto L7;
        return r5.newInstance(r4);
    L7:
        throw new IllegalStateException("Unsupported authentication scheme: " + r3);
    }

    public List<String> getSchemeNames() {
        return new ArrayList(this.registeredSchemes.keySet());
    }

    @Override // cz.msebera.android.httpclient.config.Lookup
    public /* bridge */ /* synthetic */ AuthSchemeProvider lookup(String r3) {
        return lookup(r3);
    }

    public void register(String r3, AuthSchemeFactory r4) {
        Args.notNull(r3, "Name");
        Args.notNull(r4, "Authentication scheme factory");
        this.registeredSchemes.put(r3.toLowerCase(Locale.ENGLISH), r4);
    }

    public void setItems(Map<String, AuthSchemeFactory> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.registeredSchemes.clear();
        this.registeredSchemes.putAll(r3);
    }

    public void unregister(String r3) {
        Args.notNull(r3, "Name");
        this.registeredSchemes.remove(r3.toLowerCase(Locale.ENGLISH));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // cz.msebera.android.httpclient.config.Lookup
    public AuthSchemeProvider lookup(final String r3) {
        return new AnonymousClass1(this, r3);
    }
}
