package com.mbridge.msdk.foundation.same.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.g0;

/* JADX INFO: loaded from: classes5.dex */
public class NetWorkChangeReceiver extends BroadcastReceiver {
    public NetWorkChangeReceiver() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r3, Intent r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r4.getAction()) == false) goto L6;
        return;
    L6:
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(r4.getAction()) == false) goto L11;
        g0.a().d();
        return;
    }
}
