package com.google.android.gms.cast.framework.media.uicontroller;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.framework.CastSession;
import com.google.android.gms.cast.framework.media.RemoteMediaClient;

/* JADX INFO: loaded from: classes3.dex */
public abstract class UIController {

    @Nullable
    private RemoteMediaClient zza;

    public UIController() {
    }

    @Nullable
    protected RemoteMediaClient getRemoteMediaClient() {
        return this.zza;
    }

    public void onMediaStatusUpdated() {
    }

    public void onSendingRemoteMediaRequest() {
    }

    public void onSessionConnected(@NonNull CastSession r3) {
        if (r3 == null) goto L6;
        RemoteMediaClient r4 = r3.getRemoteMediaClient();
    L4:
        this.zza = r4;
        return;
    L6:
        r4 = null;
        goto L4
    }

    public void onSessionEnded() {
        this.zza = null;
    }
}
