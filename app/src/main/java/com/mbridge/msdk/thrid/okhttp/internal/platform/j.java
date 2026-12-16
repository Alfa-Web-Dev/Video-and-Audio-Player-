package com.mbridge.msdk.thrid.okhttp.internal.platform;

import android.net.ssl.SSLSockets;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class j {
    public static /* bridge */ /* synthetic */ boolean a(SSLSocket r3) {
        return SSLSockets.isSupportedSocket(r3);
    }
}
