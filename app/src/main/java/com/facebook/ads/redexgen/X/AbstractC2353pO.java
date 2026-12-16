package com.facebook.ads.redexgen.X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2353pO {
    public static Intent A00(Context r3, BroadcastReceiver r4, IntentFilter r5) {
        return r3.registerReceiver(r4, r5);
    }
}
