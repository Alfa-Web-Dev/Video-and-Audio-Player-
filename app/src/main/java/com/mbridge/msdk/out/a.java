package com.mbridge.msdk.out;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class a {
    public static /* bridge */ /* synthetic */ Intent a(Activity r3, BroadcastReceiver r4, IntentFilter r5, int r6) {
        return r3.registerReceiver(r4, r5, r6);
    }
}
