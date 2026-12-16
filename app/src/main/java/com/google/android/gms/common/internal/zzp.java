package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
final class zzp implements Handler.Callback {
    final /* synthetic */ zzq zza;

    /* synthetic */ zzp(zzq r3, byte[] r4) {
        java.util.Objects.requireNonNull(r3);
        this.zza = r3;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message r9) {
        int r3 = r9.what;
        if (r3 == 0) goto L25;
        if (r3 == 1) goto L7;
        return false;
    L7:
        zzq r4 = this.zza;
        HashMap r5 = r4.zzf();
        monitor-enter(r5);
        zzn r10 = (zzn) r9.obj;     // Catch: Throwable -> L16
        zzo r6 = (zzo) r4.zzf().get(r10);     // Catch: Throwable -> L16
        if (r6 != null) goto L12;
    L21:
        monitor-exit(r5);     // Catch: Throwable -> L16
        return true;
    L12:
        if (r6.zze() != 3) goto L21;
        String r7 = String.valueOf(r10);     // Catch: Throwable -> L16
        StringBuilder r8 = new StringBuilder(r7.length() + 47);     // Catch: Throwable -> L16
        r8.append("Timeout waiting for ServiceConnection callback ");     // Catch: Throwable -> L16
        r8.append(r7);     // Catch: Throwable -> L16
        Log.e("GmsClientSupervisor", r8.toString(), new Exception());     // Catch: Throwable -> L16
        ComponentName r11 = r6.zzi();     // Catch: Throwable -> L16
        if (r11 != null) goto L18;
        r11 = r10.zzc();     // Catch: Throwable -> L16
    L18:
        if (r11 != null) goto L20;
        String r12 = r10.zzb();     // Catch: Throwable -> L16
        Preconditions.checkNotNull(r12);     // Catch: Throwable -> L16
        r11 = new ComponentName(r12, "unknown");     // Catch: Throwable -> L16
    L20:
        r6.onServiceDisconnected(r11);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    L25:
        zzq r13 = this.zza;
        HashMap r14 = r13.zzf();
        monitor-enter(r14);
        zzn r15 = (zzn) r9.obj;     // Catch: Throwable -> L34
        zzo r16 = (zzo) r13.zzf().get(r15);     // Catch: Throwable -> L34
        if (r16 != null) goto L30;
    L37:
        monitor-exit(r14);     // Catch: Throwable -> L34
        return true;
    L30:
        if (r16.zzg() == false) goto L37;
        if (r16.zzd() == false) goto L36;
        r16.zza("GmsClientSupervisor");     // Catch: Throwable -> L34
    L36:
        r13.zzf().remove(r15);     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        throw th;
    }
}
