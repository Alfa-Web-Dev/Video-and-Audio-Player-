package com.google.android.gms.cast.internal;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class zzd extends zzp {
    private final List zzb;

    public zzd(String r3, String r4, @Nullable String r5) {
        super(r3, "MediaControlChannel", null);
        this.zzb = Collections.synchronizedList(new ArrayList());
    }

    protected final List zza() {
        return this.zzb;
    }

    protected final void zzb() {
        List r3 = this.zzb;
        monitor-enter(r3);
        Iterator r4 = this.zzb.iterator();     // Catch: Throwable -> L8
    L6:
        if (r4.hasNext() == false) goto L10;
        ((zzav) r4.next()).zzc(2002);     // Catch: Throwable -> L8
        goto L6
    L10:
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    protected final void zzc(zzav r3) {
        this.zzb.add(r3);
    }
}
