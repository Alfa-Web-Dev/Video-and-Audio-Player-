package com.example.common_player.activity;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class c {
    public static /* bridge */ /* synthetic */ Intent a(CommonPlayerMainActivity r3, BroadcastReceiver r4, IntentFilter r5, int r6) {
        return r3.registerReceiver(r4, r5, r6);
    }
}
