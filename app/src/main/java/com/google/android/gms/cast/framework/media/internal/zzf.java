package com.google.android.gms.cast.framework.media.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.internal.Logger;
import com.google.android.gms.internal.cast.zzaf;

/* JADX INFO: loaded from: classes3.dex */
public final class zzf extends AsyncTask {
    private static final Logger zza = null;

    @Nullable
    private final zzi zzb;
    private final zzb zzc;

    static {
        zza = new Logger("FetchBitmapTask");
    }

    public zzf(Context r12, int r13, int r14, boolean r15, long r16, int r18, int r19, int r20, zzb r21) {
        this.zzc = r21;
        this.zzb = zzaf.zze(r12.getApplicationContext(), this, new zze(this, null), r13, r14, false, 2097152, 5, 333, 10000);
    }

    static /* synthetic */ void zza(zzf r3, Object[] r4) {
        r3.publishProgress(r4);
    }

    @Override // android.os.AsyncTask
    @Nullable
    protected final /* bridge */ /* synthetic */ Object doInBackground(Object[] r5) {
        Uri[] r6 = (Uri[]) r5;
        if (r6.length != 1) goto L14;
        Uri r7 = r6[0];
        if (r7 != null) goto L7;
        return null;
    L7:
        zzi r3 = this.zzb;
        if (r3 != null) goto L15;
        return null;
    L15:
        return r3.zze(r7);
    L12:
        e = move-exception;
        zza.d(e, "Unable to call %s on %s.", new Object[]{"doFetch", zzi.class.getSimpleName()});
    L14:
        return null;
    }

    @Override // android.os.AsyncTask
    protected final /* bridge */ /* synthetic */ void onPostExecute(Object r3) {
        Bitmap r4 = (Bitmap) r3;
        zzb r5 = this.zzc;
        if (r5 == null) goto L6;
        r5.zzb(r4);
        return;
    }
}
