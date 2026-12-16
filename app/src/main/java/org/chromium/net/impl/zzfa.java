package org.chromium.net.impl;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import org.chromium.net.Proxy;

/* JADX INFO: loaded from: classes7.dex */
public final class zzfa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Proxy.HttpConnectCallback f98289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f98290b;

    public zzfa(Executor r3, Proxy.HttpConnectCallback r4) {
        if (zzet.a() < 49) goto L7;
        Objects.requireNonNull(r3);
        this.f98290b = r3;
        Objects.requireNonNull(r4);
        this.f98289a = r4;
        return;
    L7:
        throw new AssertionError(String.format("This should not have been created: the Cronet API being used has an ApiLevel of %s, but ProxyCallback was added in ApiLevel %s", new Object[]{Integer.valueOf(zzet.a()), 49}));
    }

    final void a(Proxy.HttpConnectCallback.Request r3) {
        this.f98289a.onBeforeRequest(r3);
    }

    final boolean b(List r3, int r4) {
        if (this.f98289a.onResponseReceived(r3, r4) != 1) goto L5;
        return true;
    L5:
        return false;
    }
}
