package com.example.common_player.backgroundservice;

import android.app.NotificationChannel;
import android.media.AudioAttributes;
import android.net.Uri;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class b {
    public static /* bridge */ /* synthetic */ void a(NotificationChannel r3, Uri r4, AudioAttributes r5) {
        r3.setSound(r4, r5);
    }
}
