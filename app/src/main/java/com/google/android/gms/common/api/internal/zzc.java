package com.google.android.gms.common.api.internal;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import com.google.android.gms.internal.common.zzg;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzc {
    private final Map zza;
    private int zzb;

    @Nullable
    private Bundle zzc;

    zzc() {
        this.zza = Collections.synchronizedMap(new ArrayMap());
        this.zzb = 0;
    }

    @Nullable
    final LifecycleCallback zza(String r3, Class r4) {
        return (LifecycleCallback) r4.cast(this.zza.get(r3));
    }

    final void zzb(String r3, LifecycleCallback r4) {
        Map r5 = this.zza;
        if (r5.containsKey(r3) == true) goto L8;
        r5.put(r3, r4);
        if (this.zzb <= 0) goto L10;
        new zzg(Looper.getMainLooper()).post(new zzb(this, r4, r3));
        return;
    L10:
        return;
    L8:
        StringBuilder r6 = new StringBuilder(String.valueOf(r3).length() + 59);
        r6.append("LifecycleCallback with tag ");
        r6.append(r3);
        r6.append(" already added to this fragment.");
        throw new IllegalArgumentException(r6.toString());
    }

    final boolean zzc() {
        if (this.zzb <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    final boolean zzd() {
        if (this.zzb < 2) goto L6;
        return true;
    L6:
        return false;
    }

    final void zze(@Nullable Bundle r4) {
        this.zzb = 1;
        this.zzc = r4;
        Iterator r3 = this.zza.entrySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L10;
        Map.Entry r5 = (Map.Entry) r3.next();
        LifecycleCallback r6 = (LifecycleCallback) r5.getValue();
        if (r4 == null) goto L8;
        Bundle r7 = r4.getBundle((String) r5.getKey());
    L9:
        r6.onCreate(r7);
        goto L4
    L8:
        r7 = null;
        goto L9
    }

    final void zzf() {
        this.zzb = 2;
        Iterator r3 = this.zza.values().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((LifecycleCallback) r3.next()).onStart();
        goto L4
    }

    final void zzg() {
        this.zzb = 3;
        Iterator r3 = this.zza.values().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((LifecycleCallback) r3.next()).onResume();
        goto L4
    }

    final void zzh(int r3, int r4, @Nullable Intent r5) {
        Iterator r6 = this.zza.values().iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        ((LifecycleCallback) r6.next()).onActivityResult(r3, r4, r5);
        goto L4
    }

    final void zzi(Bundle r5) {
        if (r5 == null) goto L8;
        Iterator r3 = this.zza.entrySet().iterator();
    L6:
        if (r3.hasNext() == false) goto L10;
        Map.Entry r4 = (Map.Entry) r3.next();
        Bundle r6 = new Bundle();
        ((LifecycleCallback) r4.getValue()).onSaveInstanceState(r6);
        r5.putBundle((String) r4.getKey(), r6);
        goto L6
    L10:
        return;
    }

    final void zzj() {
        this.zzb = 4;
        Iterator r3 = this.zza.values().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((LifecycleCallback) r3.next()).onStop();
        goto L4
    }

    final void zzk() {
        this.zzb = 5;
        Iterator r3 = this.zza.values().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((LifecycleCallback) r3.next()).onDestroy();
        goto L4
    }

    final void zzl(String r3, @Nullable FileDescriptor r4, PrintWriter r5, @Nullable String[] r6) {
        Iterator r7 = this.zza.values().iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        ((LifecycleCallback) r7.next()).dump(r3, r4, r5, r6);
        goto L4
    }

    final /* synthetic */ int zzm() {
        return this.zzb;
    }

    final /* synthetic */ Bundle zzn() {
        return this.zzc;
    }
}
