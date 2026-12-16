package com.mbridge.msdk.foundation.same.net;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.system.NoProGuard;
import java.net.URL;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes5.dex */
public class MBridgeHostnameVerifier implements HostnameVerifier, NoProGuard {
    private String hostName;

    public MBridgeHostnameVerifier(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L10;
        this.hostName = "";
        return;
    L10:
        this.hostName = new URL(r3).getHost();     // Catch: Exception -> L8
        return;
    L8:
        this.hostName = "";
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String r4, SSLSession r5) {
        if (TextUtils.isEmpty(r4) == true) goto L20;
        if (TextUtils.equals(r4, this.hostName) == false) goto L20;
        return true;
    L20:
        HostnameVerifier r3 = HttpsURLConnection.getDefaultHostnameVerifier();     // Catch: Exception -> L17
        if (r3 != null) goto L13;
        return false;
    L13:
        if ((r3 instanceof MBridgeHostnameVerifier) == false) goto L15;
        return false;
    L15:
        return r3.verify(r4, r5);
    L17:
        e = move-exception;
        q0.b("MBridgeHostnameVerifier", "verify failed " + e.getLocalizedMessage());
        return false;
    }

    public MBridgeHostnameVerifier(URL r3) {
        if (r3 != null) goto L5;
        String r4 = "";
    L6:
        this.hostName = r4;
        return;
    L5:
        r4 = r3.getHost();
        goto L6
    }
}
