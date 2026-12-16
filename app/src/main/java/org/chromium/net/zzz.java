package org.chromium.net;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.chromium.base.TraceEvent;

/* JADX INFO: loaded from: classes7.dex */
final class zzz extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ProxyChangeListener f98695a;

    zzz(ProxyChangeListener r3) {
        this.f98695a = r3;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r3, Intent r4) {
        TraceEvent r5 = TraceEvent.a("ProxyBroadcastReceiver#onReceive", null);
    L7:
        th = move-exception;
        if (r5 != null) goto L18;
    L17:
        throw th;
    L18:
        r5.close();     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        th.addSuppressed(th);
        goto L17
    L4:
        if ("android.intent.action.PROXY_CHANGE".equals(r4.getAction()) == false) goto L9;
        this.f98695a.updateProxyConfigFromConnectivityManager(r4);     // Catch: Throwable -> L7
    L9:
        if (r5 == null) goto L22;
        r5.close();
        return;
    }
}
