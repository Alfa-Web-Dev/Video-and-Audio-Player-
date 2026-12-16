package com.google.android.gms.internal.cast;

import android.content.Context;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.Cast;
import com.google.android.gms.cast.framework.CastContext;
import com.google.android.gms.cast.framework.CastSession;
import com.google.android.gms.cast.framework.R;
import com.google.android.gms.cast.framework.media.RemoteMediaClient;
import com.google.android.gms.cast.framework.media.uicontroller.UIController;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcf extends UIController {
    private final ImageView zza;
    private final String zzb;
    private final String zzc;
    private final Context zzd;

    @Nullable
    private Cast.Listener zze;

    public zzcf(ImageView r3, Context r4) {
        this.zza = r3;
        Context r5 = r4.getApplicationContext();
        this.zzd = r5;
        this.zzb = r5.getString(R.string.cast_mute);
        this.zzc = r5.getString(R.string.cast_unmute);
        r3.setEnabled(false);
        this.zze = null;
    }

    @Override // com.google.android.gms.cast.framework.media.uicontroller.UIController
    public final void onMediaStatusUpdated() {
        zza();
    }

    @Override // com.google.android.gms.cast.framework.media.uicontroller.UIController
    public final void onSendingRemoteMediaRequest() {
        this.zza.setEnabled(false);
    }

    @Override // com.google.android.gms.cast.framework.media.uicontroller.UIController
    public final void onSessionConnected(CastSession r3) {
        if (this.zze != null) goto L5;
        this.zze = new zzce(this);
    L5:
        r3.addCastListener(this.zze);
        super.onSessionConnected(r3);
        zza();
    }

    @Override // com.google.android.gms.cast.framework.media.uicontroller.UIController
    public final void onSessionEnded() {
        this.zza.setEnabled(false);
        CastSession r3 = CastContext.getSharedInstance(this.zzd).getSessionManager().getCurrentCastSession();
        if (r3 == null) goto L7;
        Cast.Listener r4 = this.zze;
        if (r4 == null) goto L7;
        r3.removeCastListener(r4);
    L7:
        super.onSessionEnded();
    }

    protected final void zza() {
        CastSession r3 = CastContext.getSharedInstance(this.zzd).getSessionManager().getCurrentCastSession();
        if (r3 != null) goto L5;
    L19:
        this.zza.setEnabled(false);
        return;
    L5:
        if (r3.isConnected() == false) goto L19;
        RemoteMediaClient r4 = getRemoteMediaClient();
        if (r4 != null) goto L9;
    L12:
        this.zza.setEnabled(false);
    L13:
        boolean r5 = r3.isMute();
        this.zza.setSelected(r5);
        ImageView r6 = this.zza;
        if (r5 == false) goto L16;
        String r7 = this.zzc;
    L17:
        r6.setContentDescription(r7);
        return;
    L16:
        r7 = this.zzb;
        goto L17
    L9:
        if (r4.hasMediaSession() == false) goto L12;
        this.zza.setEnabled(true);
        goto L13
    }
}
