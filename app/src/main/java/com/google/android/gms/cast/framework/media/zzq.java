package com.google.android.gms.cast.framework.media;

import java.util.TimerTask;

/* JADX INFO: loaded from: classes3.dex */
final class zzq extends TimerTask {
    final /* synthetic */ MediaQueue zza;

    zzq(MediaQueue r3) {
        this.zza = r3;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        MediaQueue.zzj(this.zza);
    }
}
