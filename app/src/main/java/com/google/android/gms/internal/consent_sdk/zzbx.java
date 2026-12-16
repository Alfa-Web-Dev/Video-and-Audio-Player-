package com.google.android.gms.internal.consent_sdk;

import android.os.Handler;
import android.webkit.WebView;
import androidx.annotation.UiThread;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@UiThread
public final class zzbx extends WebView {
    private final Handler zza;
    private final zzcd zzb;
    private boolean zzc;

    public zzbx(zzbz r3, Handler r4, zzcd r5) {
        super(r3);
        this.zzc = false;
        this.zza = r4;
        this.zzb = r5;
    }

    static /* bridge */ /* synthetic */ zzcd zza(zzbx r3) {
        return r3.zzb;
    }

    static /* bridge */ /* synthetic */ void zzb(zzbx r3, boolean r4) {
        r3.zzc = true;
    }

    static /* bridge */ /* synthetic */ boolean zze(zzbx r3) {
        return r3.zzc;
    }

    static /* bridge */ /* synthetic */ boolean zzf(zzbx r3, String r4) {
        if (r4 != null) goto L4;
        return false;
    L4:
        if (r4.startsWith("consent://") == false) goto L9;
        return true;
    L9:
        return false;
    }

    public final void zzc() {
        final zzcd r3 = this.zzb;
        Objects.requireNonNull(r3);
        Runnable r4 = new zzbu(r3);
        this.zza.post(r4);
    }

    public final void zzd(String r3, String r4) {
        final String r5 = r3 + "(" + r4 + ");";
        this.zza.post(new zzbt(this, r5));
    }
}
