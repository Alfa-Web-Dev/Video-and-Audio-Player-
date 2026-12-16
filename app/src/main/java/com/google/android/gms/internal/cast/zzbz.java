package com.google.android.gms.internal.cast;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaMetadata;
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
public final class zzbz extends UIController {
    private final ImageView zza;
    private final ImageHints zzb;

    @Nullable
    private final Bitmap zzc;

    @Nullable
    private final View zzd;

    @Nullable
    private final ImagePicker zze;

    @Nullable
    private final zzby zzf;
    private final com.google.android.gms.cast.framework.media.internal.zzb zzg;

    public zzbz(ImageView r3, Context r4, ImageHints r5, int r6, @Nullable View r7, @Nullable zzby r8) {
        this.zza = r3;
        this.zzb = r5;
        this.zzf = r8;
        ImagePicker r9 = null;
        if (r6 == 0) goto L5;
        Bitmap r10 = BitmapFactory.decodeResource(r4.getResources(), r6);
    L6:
        this.zzc = r10;
        this.zzd = r7;
        CastContext r11 = CastContext.zza(r4);
        if (r11 == null) goto L12;
        CastMediaOptions r12 = r11.getCastOptions().getCastMediaOptions();
        if (r12 == null) goto L11;
        r9 = r12.getImagePicker();
    L11:
        this.zze = r9;
    L13:
        this.zzg = new com.google.android.gms.cast.framework.media.internal.zzb(r4.getApplicationContext());
        return;
    L12:
        this.zze = null;
        goto L13
    L5:
        r10 = null;
        goto L6
    }

    static /* bridge */ /* synthetic */ View zza(zzbz r3) {
        return r3.zzd;
    }

    static /* bridge */ /* synthetic */ ImageView zzb(zzbz r3) {
        return r3.zza;
    }

    static /* bridge */ /* synthetic */ zzby zzc(zzbz r3) {
        return r3.zzf;
    }

    private final void zzd() {
        View r3 = this.zzd;
        if (r3 == null) goto L5;
        r3.setVisibility(0);
        this.zza.setVisibility(4);
    L5:
        Bitmap r4 = this.zzc;
        if (r4 == null) goto L9;
        this.zza.setImageBitmap(r4);
        return;
    }

    private final void zze() {
        RemoteMediaClient r3 = getRemoteMediaClient();
        if (r3 != null) goto L5;
    L24:
        zzd();
        return;
    L5:
        if (r3.hasMediaSession() == false) goto L24;
        MediaInfo r4 = r3.getMediaInfo();
        if (r4 != null) goto L10;
        Uri r5 = null;
    L19:
        if (r5 != null) goto L22;
        zzd();
        return;
    L22:
        this.zzg.zzd(r5);
        return;
    L10:
        MediaMetadata r6 = r4.getMetadata();
        ImagePicker r7 = this.zze;
        if (r7 == null) goto L18;
        if (r6 == null) goto L18;
        WebImage r8 = r7.onPickImage(r6, this.zzb);
        if (r8 == null) goto L18;
        if (r8.getUrl() == null) goto L18;
        r5 = r8.getUrl();
    L18:
        r5 = MediaUtils.getImageUri(r4, 0);
        goto L19
    }

    @Override // com.google.android.gms.cast.framework.media.uicontroller.UIController
    public final void onMediaStatusUpdated() {
        zze();
    }

    @Override // com.google.android.gms.cast.framework.media.uicontroller.UIController
    public final void onSessionConnected(CastSession r3) {
        super.onSessionConnected(r3);
        this.zzg.zzc(new zzbx(this));
        zzd();
        zze();
    }

    @Override // com.google.android.gms.cast.framework.media.uicontroller.UIController
    public final void onSessionEnded() {
        this.zzg.zza();
        zzd();
        super.onSessionEnded();
    }
}
