package cz.msebera.android.httpclient.config;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.SAFE)
public final class Registry<I> implements Lookup<I> {
    private final Map<String, I> map;

    Registry(Map<String, I> r3) {
        this.map = new ConcurrentHashMap(r3);
    }

    @Override // cz.msebera.android.httpclient.config.Lookup
    public I lookup(String r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return this.map.get(r3.toLowerCase(Locale.ROOT));
    }

    public String toString() {
        return this.map.toString();
    }
}
