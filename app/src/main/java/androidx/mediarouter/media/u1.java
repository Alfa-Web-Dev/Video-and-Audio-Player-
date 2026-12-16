package androidx.mediarouter.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class u1 {
    public static /* bridge */ /* synthetic */ Intent a(Context r3, BroadcastReceiver r4, IntentFilter r5, String r6, Handler r7, int r8) {
        return r3.registerReceiver(r4, r5, r6, r7, r8);
    }
}
