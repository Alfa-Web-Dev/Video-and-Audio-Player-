package com.rocks.music;

import android.content.ComponentName;
import android.content.ContextWrapper;
import android.content.Intent;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class o3 {
    public static /* bridge */ /* synthetic */ ComponentName a(ContextWrapper r3, Intent r4) {
        return r3.startForegroundService(r4);
    }
}
