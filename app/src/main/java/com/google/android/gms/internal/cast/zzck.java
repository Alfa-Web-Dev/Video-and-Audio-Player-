package com.google.android.gms.internal.cast;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.SeekBar;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.framework.CastSession;
import com.google.android.gms.cast.framework.media.RemoteMediaClient;
import com.google.android.gms.cast.framework.media.uicontroller.UIController;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: loaded from: classes3.dex */
public final class zzck extends UIController implements RemoteMediaClient.ProgressListener {
    private final SeekBar zza;
    private final long zzb;
    private final com.google.android.gms.cast.framework.media.uicontroller.zza zzc;
    private boolean zzd;
    private Boolean zze;

    @Nullable
    private Drawable zzf;

    public zzck(SeekBar r3, long r4, com.google.android.gms.cast.framework.media.uicontroller.zza r5) {
        this.zzd = true;
        this.zzf = null;
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        r3.setEnabled(false);
        this.zzf = r3.getThumb();
    }

    @Override // com.google.android.gms.cast.framework.media.uicontroller.UIController
    public final void onMediaStatusUpdated() {
        zzb();
    }

    @Override // com.google.android.gms.cast.framework.media.RemoteMediaClient.ProgressListener
    public final void onProgressUpdated(long r3, long r4) {
        zzb();
    }

    @Override // com.google.android.gms.cast.framework.media.uicontroller.UIController
    public final void onSessionConnected(CastSession r3) {
        super.onSessionConnected(r3);
        RemoteMediaClient r4 = getRemoteMediaClient();
        if (r4 == null) goto L5;
        r4.addProgressListener(this, this.zzb);
    L5:
        zzb();
    }

    @Override // com.google.android.gms.cast.framework.media.uicontroller.UIController
    public final void onSessionEnded() {
        RemoteMediaClient r3 = getRemoteMediaClient();
        if (r3 == null) goto L5;
        r3.removeProgressListener(this);
    L5:
        super.onSessionEnded();
        zzb();
    }

    public final void zza(boolean r3) {
        this.zzd = r3;
    }

    @VisibleForTesting
    final void zzb() {
        RemoteMediaClient r3 = getRemoteMediaClient();
        if (r3 != null) goto L5;
    L38:
        this.zza.setMax(this.zzc.zzb());
        this.zza.setProgress(this.zzc.zza());
        this.zza.setEnabled(false);
        return;
    L5:
        if (r3.hasMediaSession() == false) goto L38;
        if (this.zzd == false) goto L42;
        this.zza.setMax(this.zzc.zzb());
        if (r3.isLiveStream() == true) goto L13;
    L15:
        this.zza.setProgress(this.zzc.zza());
    L17:
        if (r3.isPlayingAd() == false) goto L19;
        this.zza.setEnabled(false);
    L20:
        RemoteMediaClient r4 = getRemoteMediaClient();
        if (r4 != null) goto L23;
        return;
    L23:
        if (r4.hasMediaSession() == false) goto L43;
        Boolean r5 = this.zze;
        if (r5 != null) goto L28;
    L29:
        Boolean r6 = Boolean.valueOf(r4.zzv());
        this.zze = r6;
        if (r6.booleanValue() == false) goto L36;
        Drawable r7 = this.zzf;
        if (r7 == null) goto L34;
        this.zza.setThumb(r7);
    L34:
        this.zza.setClickable(true);
        this.zza.setOnTouchListener(null);
        return;
    L36:
        this.zza.setThumb(new ColorDrawable(0));
        this.zza.setClickable(false);
        zzcj r8 = new zzcj(this);
        this.zza.setOnTouchListener(r8);
        return;
    L28:
        if (r5.booleanValue() != r4.zzv()) goto L29;
        return;
    L43:
        return;
    L19:
        this.zza.setEnabled(true);
        goto L20
    L13:
        if (this.zzc.zzm() == false) goto L15;
        this.zza.setProgress(this.zzc.zzc());
        goto L17
    }
}
