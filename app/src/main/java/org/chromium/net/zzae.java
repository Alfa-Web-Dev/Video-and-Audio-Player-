package org.chromium.net;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import internal.J.N;

/* JADX INFO: loaded from: classes7.dex */
final class zzae extends BroadcastReceiver {
    /* synthetic */ zzae(X509UtilIA r3) {
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r3, Intent r4) {
        if (Build.VERSION.SDK_INT < 26) goto L18;
        if ("android.security.action.TRUST_STORE_CHANGED".equals(r4.getAction()) == false) goto L8;
    L20:
        X509Util.m478$$Nest$sfgetsCertVerifier().b();
        N.M6C2IQIc();
        return;
    L8:
        if ("android.security.action.KEYCHAIN_CHANGED".equals(r4.getAction()) == false) goto L12;
        N.MJdorYDE();
        return;
    L12:
        if ("android.security.action.KEY_ACCESS_CHANGED".equals(r4.getAction()) == true) goto L14;
        return;
    L14:
        if (r4.getBooleanExtra("android.security.extra.KEY_ACCESSIBLE", false) == true) goto L23;
        N.MJdorYDE();
        return;
    L23:
        return;
    L18:
        if ("android.security.STORAGE_CHANGED".equals(r4.getAction()) == false) goto L24;
        N.MJdorYDE();
        goto L20
    }
}
