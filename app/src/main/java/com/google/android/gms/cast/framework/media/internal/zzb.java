package com.google.android.gms.cast.framework.media.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.framework.media.ImageHints;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class zzb {
    private final Context zza;
    private final ImageHints zzb;

    @Nullable
    private Uri zzc;

    @Nullable
    private zzf zzd;
    private zzc zze;

    @Nullable
    private Bitmap zzf;
    private boolean zzg;

    @Nullable
    private zza zzh;

    public zzb(Context r4) {
        this(r4, new ImageHints(-1, 0, 0));
    }

    private final void zze() {
        zzf r3 = this.zzd;
        if (r3 == null) goto L5;
        r3.cancel(true);
        this.zzd = null;
    L5:
        this.zzc = null;
        this.zzf = null;
        this.zzg = false;
    }

    public final void zza() {
        zze();
        this.zzh = null;
    }

    public final void zzb(Bitmap r3) {
        this.zzf = r3;
        this.zzg = true;
        zza r4 = this.zzh;
        if (r4 == null) goto L5;
        r4.zza(r3);
    L5:
        this.zzd = null;
    }

    public final void zzc(zza r3) {
        this.zzh = r3;
    }

    public final boolean zzd(@Nullable Uri r13) {
        if (r13 != null) goto L7;
        zze();
        return true;
    L7:
        if (r13.equals(this.zzc) == true) goto L18;
        zze();
        this.zzc = r13;
        if (this.zzb.getWidthInPixels() != 0) goto L11;
    L14:
        this.zzd = new zzf(this.zza, 0, 0, false, 2097152, 5, 333, 10000, this);
    L15:
        zzf r3 = (zzf) Preconditions.checkNotNull(this.zzd);
        Uri r4 = (Uri) Preconditions.checkNotNull(this.zzc);
        r3.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Uri[]{r4});
        return false;
    L11:
        if (this.zzb.getHeightInPixels() == 0) goto L14;
        this.zzd = new zzf(this.zza, this.zzb.getWidthInPixels(), this.zzb.getHeightInPixels(), false, 2097152, 5, 333, 10000, this);
        goto L15
    L18:
        if (this.zzg == false) goto L20;
        return true;
    L20:
        return false;
    }

    public zzb(Context r3, @NonNull ImageHints r4) {
        this.zza = r3;
        this.zzb = r4;
        this.zze = new zzc();
        zze();
    }
}
