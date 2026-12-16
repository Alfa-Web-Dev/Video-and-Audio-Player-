package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: loaded from: classes3.dex */
public final class zzah {
    private static final Uri zza = null;

    static {
        zza = new Uri.Builder().scheme(HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT).authority("com.google.android.gms.chimera").build();
    }

    static Intent zza(Context r5, zzn r6) throws zzaf {
        String r3 = r6.zza();
        if (r3 == null) goto L5;
        Intent r4 = null;
        if (r6.zzd() == false) goto L34;
        Bundle r7 = new Bundle();
        r7.putString("serviceActionBundleKey", r3);
        ContentProviderClient r8 = r5.getContentResolver().acquireUnstableContentProviderClient(zza);     // Catch: IllegalArgumentException -> L13 RemoteException -> L15
        if (r8 == null) goto L21;
        Bundle r9 = r8.call("serviceIntentCall", null, r7);     // Catch: Throwable -> L17
        r8.release();     // Catch: IllegalArgumentException -> L13 RemoteException -> L15
    L23:
        if (r9 == null) goto L30;
        Intent r10 = (Intent) r9.getParcelable("serviceResponseIntentKey");
        if (r10 == null) goto L28;
        r4 = r10;
        goto L30
    L28:
        PendingIntent r11 = (PendingIntent) r9.getParcelable("serviceMissingResolutionIntentKey");
        if (r11 == null) goto L30;
        StringBuilder r12 = new StringBuilder(r3.length() + 72);
        r12.append("Dynamic lookup for intent failed for action ");
        r12.append(r3);
        r12.append(" but has possible resolution");
        Log.w("ServiceBindIntentUtils", r12.toString());
        throw new zzaf(new ConnectionResult(25, r11));
    L30:
        if (r4 != null) goto L34;
        Log.w("ServiceBindIntentUtils", "Dynamic lookup for intent failed for action: ".concat(r3));
    L17:
        th = move-exception;
        r8.release();     // Catch: IllegalArgumentException -> L13 RemoteException -> L15
        throw th;     // Catch: IllegalArgumentException -> L13 RemoteException -> L15
    L21:
        throw new RemoteException("Failed to acquire ContentProviderClient");     // Catch: IllegalArgumentException -> L13 RemoteException -> L15
    L15:
        e = e;
    L22:
        Log.w("ServiceBindIntentUtils", "Dynamic intent resolution failed: ".concat(e.toString()));
        r9 = null;
    L13:
        e = e;
    L34:
        if (r4 == null) goto L36;
        return r4;
    L36:
        return new Intent(r3).setPackage(r6.zzb());
    L5:
        return new Intent().setComponent(r6.zzc());
    }
}
