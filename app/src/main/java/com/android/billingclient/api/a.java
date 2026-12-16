package com.android.billingclient.api;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class a {
    public static /* bridge */ /* synthetic */ boolean a(Context r3, Intent r4, int r5, Executor r6, ServiceConnection r7) {
        return r3.bindService(r4, r5, r6, r7);
    }
}
