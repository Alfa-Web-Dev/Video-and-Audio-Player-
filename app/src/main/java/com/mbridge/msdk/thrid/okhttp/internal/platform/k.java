package com.mbridge.msdk.thrid.okhttp.internal.platform;

import android.net.ssl.SSLSockets;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class k {
    public static /* bridge */ /* synthetic */ void a(SSLSocket r3, boolean r4) {
        SSLSockets.setUseSessionTickets(r3, r4);
    }
}
