package androidx.media3.common.util;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class s {
    public static /* bridge */ /* synthetic */ ComponentName a(Context r3, Intent r4) {
        return r3.startForegroundService(r4);
    }
}
