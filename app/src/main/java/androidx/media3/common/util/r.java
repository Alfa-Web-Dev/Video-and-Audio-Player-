package androidx.media3.common.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class r {
    public static /* bridge */ /* synthetic */ Intent a(Context r3, BroadcastReceiver r4, IntentFilter r5, int r6) {
        return r3.registerReceiver(r4, r5, r6);
    }
}
