package androidx.media3.common.util;

import android.app.Notification;
import android.app.Service;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class y {
    public static /* bridge */ /* synthetic */ void a(Service r3, int r4, Notification r5, int r6) {
        r3.startForeground(r4, r5, r6);
    }
}
