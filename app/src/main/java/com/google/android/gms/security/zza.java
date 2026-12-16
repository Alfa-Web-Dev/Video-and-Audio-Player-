package com.google.android.gms.security;

import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;

/* JADX INFO: loaded from: classes4.dex */
final class zza extends AsyncTask {
    final /* synthetic */ Context zza;
    final /* synthetic */ ProviderInstaller.ProviderInstallListener zzb;

    zza(Context r3, ProviderInstaller.ProviderInstallListener r4) {
        this.zza = r3;
        this.zzb = r4;
    }

    @Override // android.os.AsyncTask
    protected final /* bridge */ /* synthetic */ Object doInBackground(Object[] r3) {
        Void[] r4 = (Void[]) r3;
        ProviderInstaller.installIfNeeded(this.zza);     // Catch: GooglePlayServicesNotAvailableException -> L6 GooglePlayServicesRepairableException -> L8
    L5:
        return 0;
    L6:
        e = move-exception;
        return Integer.valueOf(e.errorCode);
    L8:
        e = move-exception;
        return Integer.valueOf(e.getConnectionStatusCode());
    }

    @Override // android.os.AsyncTask
    protected final /* bridge */ /* synthetic */ void onPostExecute(Object r5) {
        Integer r6 = (Integer) r5;
        if (r6.intValue() != 0) goto L6;
        this.zzb.onProviderInstalled();
        return;
    L6:
        Context r3 = this.zza;
        String r4 = ProviderInstaller.PROVIDER_NAME;
        int r7 = r6.intValue();
        Intent r8 = ProviderInstaller.zza().getErrorResolutionIntent(r3, r7, "pi");
        this.zzb.onProviderInstallFailed(r6.intValue(), r8);
    }
}
