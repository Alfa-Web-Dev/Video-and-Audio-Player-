package org.chromium.net;

import ads_mobile_sdk.in4;
import android.annotation.SuppressLint;
import android.net.http.HttpEngine;
import android.os.Build;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"NewApi"})
public final class AndroidProxyOptions {
    private AndroidProxyOptions() {
    }

    public static void apply(@NonNull HttpEngine.Builder r9, @NonNull ProxyOptions r10) {
        if (areProxyApisEnabled() == false) goto L31;
        ArrayList r3 = new ArrayList();
        Iterator<Proxy> r11 = r10.getProxyList().iterator();
        int r4 = 0;
    L6:
        if (r11.hasNext() == false) goto L26;
        Proxy r5 = r11.next();
        int r6 = 1;
        if (r5 != null) goto L10;
        r4 = 1;
        goto L6
    L10:
        if (areProxyApisEnabled() == false) goto L23;
        int r7 = r5.getScheme();
        if (areProxyApisEnabled() == false) goto L21;
        if (r7 == 0) goto L18;
        if (r7 != 1) goto L17;
    L19:
        r3.add(android.net.http.Proxy.createHttpProxy(r6, r5.getHost(), r5.getPort(), r5.getExecutor(), new zzc(r5.getCallback())));
        goto L6
    L17:
        throw new AssertionError(String.format("Unknown scheme %d", new Object[]{Integer.valueOf(r7)}));
    L18:
        r6 = 0;
        goto L19
    L21:
        throw new AssertionError("AndroidProxy requires the proxy APIs to be enabled");
    L23:
        throw new AssertionError("AndroidProxy requires the proxy APIs to be enabled");
    L26:
        if (r3.isEmpty() == false) goto L28;
        return;
    L28:
        r9.setProxyOptions(android.net.http.ProxyOptions.fromProxyList(r3, r4));
        return;
    L31:
        throw new UnsupportedOperationException("Proxy APIs are not supported");
    }

    static boolean areProxyApisEnabled() {
        if (Build.VERSION.SDK_INT >= 30) goto L5;
        return false;
    L5:
        if (in4.a(31) < 22) goto L10;
        return true;
    L10:
        return false;
    }
}
