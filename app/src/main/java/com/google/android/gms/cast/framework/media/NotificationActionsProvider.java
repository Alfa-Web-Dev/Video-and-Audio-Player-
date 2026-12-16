package com.google.android.gms.cast.framework.media;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class NotificationActionsProvider {
    private final Context zza;
    private final zzg zzb;

    public NotificationActionsProvider(@NonNull Context r3) {
        this.zzb = new zzz(this, null);
        this.zza = r3.getApplicationContext();
    }

    @NonNull
    public Context getApplicationContext() {
        return this.zza;
    }

    @NonNull
    public abstract int[] getCompactViewActionIndices();

    @NonNull
    public abstract List<NotificationAction> getNotificationActions();

    public final zzg zza() {
        return this.zzb;
    }
}
