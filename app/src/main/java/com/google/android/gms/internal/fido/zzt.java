package com.google.android.gms.internal.fido;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import com.google.android.gms.fido.u2f.U2fPendingIntent;

/* JADX INFO: loaded from: classes3.dex */
public final class zzt implements U2fPendingIntent {
    private final PendingIntent zza;

    public zzt(PendingIntent r3) {
        this.zza = r3;
    }

    @Override // com.google.android.gms.fido.u2f.U2fPendingIntent
    public final boolean hasPendingIntent() {
        if (this.zza == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.fido.u2f.U2fPendingIntent
    public final void launchPendingIntent(Activity r9, int r10) throws IntentSender.SendIntentException {
        PendingIntent r3 = this.zza;
        if (r3 == null) goto L7;
        r9.startIntentSenderForResult(r3.getIntentSender(), r10, null, 0, 0, 0);
        return;
    L7:
        throw new IllegalStateException("No PendingIntent available");
    }
}
