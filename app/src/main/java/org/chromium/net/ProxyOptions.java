package org.chromium.net;

import androidx.annotation.NonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public final class ProxyOptions {
    public static final int ALL_PROXIES_FAILED_BEHAVIOR_ALLOW_DIRECT = 1;
    public static final int ALL_PROXIES_FAILED_BEHAVIOR_DISALLOW_DIRECT = 0;

    @NonNull
    private final List<Proxy> mProxyList;

    @Retention(RetentionPolicy.SOURCE)
    public @interface AllProxiesFailedBehavior {
    }

    private ProxyOptions(@NonNull List<Proxy> r4) {
        Objects.requireNonNull(r4);
        if (r4.isEmpty() == true) goto L14;
        int r3 = r4.indexOf(null);
        if (r3 != (-1)) goto L7;
    L11:
        this.mProxyList = Collections.unmodifiableList(r4);
        return;
    L7:
        if (r3 == (r4.size() - 1)) goto L11;
        throw new IllegalArgumentException("Null is allowed only as the last element in the proxy list");
    L14:
        throw new IllegalArgumentException("ProxyList cannot be empty");
    }

    @NonNull
    public static ProxyOptions fromProxyList(@NonNull List<Proxy> r3, int r4) {
        Objects.requireNonNull(r3);
        if (r3.isEmpty() == true) goto L15;
        if (r3.contains(null) == true) goto L13;
        ArrayList r5 = new ArrayList(r3);
        if (r4 != 1) goto L11;
        r5.add(null);
    L11:
        return new ProxyOptions(r5);
    L13:
        throw new IllegalArgumentException("proxyList cannot contain null");
    L15:
        throw new IllegalArgumentException("proxyList cannot be empty");
    }

    @NonNull
    List<Proxy> getProxyList() {
        return this.mProxyList;
    }
}
