package org.chromium.net.impl;

import android.util.Pair;
import internal.J.N;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.chromium.net.Proxy;

/* JADX INFO: loaded from: classes7.dex */
final class ProxyCallbackRequestImpl extends Proxy.HttpConnectCallback.Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f97959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f97960b;

    @Override // org.chromium.net.Proxy.HttpConnectCallback.Request, java.lang.AutoCloseable
    public final void close() {
        if (this.f97960b == false) goto L5;
        return;
    L5:
        N.MLpcvWs2(this.f97959a);
        this.f97960b = true;
    }

    @Override // org.chromium.net.Proxy.HttpConnectCallback.Request
    public final void proceed(List r4) {
        if (this.f97960b == true) goto L15;
        Objects.requireNonNull(r4);
        ArrayList r3 = new ArrayList();
        Iterator r5 = r4.iterator();
    L6:
        if (r5.hasNext() == false) goto L9;
        Pair r6 = (Pair) r5.next();
        r3.add((String) r6.first);
        r3.add((String) r6.second);
        goto L6
    L9:
        if (N.ML1ZNMN3(this.f97959a, (String[]) r3.toArray(new String[r3.size()])) == false) goto L13;
        this.f97960b = true;
        return;
    L13:
        throw new IllegalArgumentException("One of the headers is invalid");
    L15:
        throw new IllegalStateException("This request has already been consumed: either proceed or close has already been called");
    }
}
