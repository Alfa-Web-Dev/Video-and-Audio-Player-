package com.google.android.gms.internal.cast;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaMetadata;
import com.google.android.gms.cast.MediaQueueItem;
import com.google.android.gms.cast.framework.CastContext;
import com.google.android.gms.cast.framework.CastSession;
import com.google.android.gms.cast.framework.media.CastMediaOptions;
import com.google.android.gms.cast.framework.media.ImageHints;
import com.google.android.gms.cast.framework.media.ImagePicker;
import com.google.android.gms.cast.framework.media.MediaUtils;
import com.google.android.gms.cast.framework.media.RemoteMediaClient;
import com.google.android.gms.cast.framework.media.uicontroller.UIController;
import com.google.android.gms.common.images.WebImage;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbw extends UIController {
    private final ImageView zza;
    private final ImageHints zzb;
    private final Bitmap zzc;

    @Nullable
    private final ImagePicker zzd;
    private final com.google.android.gms.cast.framework.media.internal.zzb zze;

    public zzbw(ImageView r3, Context r4, @NonNull ImageHints r5, int r6) {
        com.google.android.gms.cast.framework.media.internal.zzb r7 = new com.google.android.gms.cast.framework.media.internal.zzb(r4.getApplicationContext());
        this.zza = r3;
        this.zzb = r5;
        this.zzc = BitmapFactory.decodeResource(r4.getResources(), r6);
        CastContext r8 = CastContext.zza(r4);
        ImagePicker r9 = null;
        if (r8 == null) goto L7;
        CastMediaOptions r10 = r8.getCastOptions().getCastMediaOptions();
        if (r10 == null) goto L7;
        r9 = r10.getImagePicker();
    L7:
        this.zzd = r9;
        this.zze = r7;
    }

    static /* bridge */ /* synthetic */ ImageView zza(zzbw r3) {
        return r3.zza;
    }

    private final void zzb() {
        RemoteMediaClient r3 = getRemoteMediaClient();
        if (r3 != null) goto L5;
    L27:
        this.zza.setImageBitmap(this.zzc);
        return;
    L5:
        if (r3.hasMediaSession() == false) goto L27;
        MediaQueueItem r4 = r3.getPreloadedItem();
        Uri r5 = null;
        if (r4 == null) goto L22;
        MediaInfo r6 = r4.getMedia();
        if (r6 == null) goto L22;
        MediaMetadata r7 = r6.getMetadata();
        ImagePicker r8 = this.zzd;
        if (r8 == null) goto L21;
        if (r7 == null) goto L21;
        WebImage r9 = r8.onPickImage(r7, this.zzb);
        if (r9 == null) goto L21;
        if (r9.getUrl() == null) goto L21;
        r5 = r9.getUrl();
    L21:
        r5 = MediaUtils.getImageUri(r6, 0);
    L22:
        if (r5 != null) goto L25;
        this.zza.setImageBitmap(this.zzc);
        return;
    L25:
        this.zze.zzd(r5);
    }

    @Override // com.google.android.gms.cast.framework.media.uicontroller.UIController
    public final void onMediaStatusUpdated() {
        zzb();
    }

    @Override // com.google.android.gms.cast.framework.media.uicontroller.UIController
    public final void onSessionConnected(CastSession r3) {
        super.onSessionConnected(r3);
        this.zze.zzc(new zzbv(this));
        this.zza.setImageBitmap(this.zzc);
        zzb();
    }

    @Override // com.google.android.gms.cast.framework.media.uicontroller.UIController
    public final void onSessionEnded() {
        this.zze.zza();
        this.zza.setImageBitmap(this.zzc);
        super.onSessionEnded();
    }
}
