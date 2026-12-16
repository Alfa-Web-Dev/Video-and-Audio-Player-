package com.google.android.gms.ads.identifier;

import android.util.Log;
import androidx.annotation.WorkerThread;
import androidx.mediarouter.media.MediaRouter;
import com.google.android.gms.internal.ads_identifier.zzi;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes3.dex */
public final class zzc {
    @WorkerThread
    public static final void zza(String r6) {
        zzi.zzb(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_UNSELECTED);     // Catch: RuntimeException -> L12 IOException -> L14 IndexOutOfBoundsException -> L16 Throwable -> L27
        HttpURLConnection r3 = (HttpURLConnection) new URL(r6).openConnection();     // Catch: RuntimeException -> L12 IOException -> L14 IndexOutOfBoundsException -> L16 Throwable -> L27
        int r4 = r3.getResponseCode();     // Catch: Throwable -> L18
        if (r4 >= 200) goto L7;
    L8:
        StringBuilder r5 = new StringBuilder(String.valueOf(r6).length() + 65);     // Catch: Throwable -> L18
        r5.append("Received non-success response code ");     // Catch: Throwable -> L18
        r5.append(r4);     // Catch: Throwable -> L18
        r5.append(" from pinging URL: ");     // Catch: Throwable -> L18
        r5.append(r6);     // Catch: Throwable -> L18
        Log.w("HttpUrlPinger", r5.toString());     // Catch: Throwable -> L18
    L9:
        r3.disconnect();     // Catch: RuntimeException -> L12 IOException -> L14 IndexOutOfBoundsException -> L16 Throwable -> L27
        zzi.zza();
        return;
    L7:
        if (r4 < 300) goto L9;
    L18:
        th = move-exception;
        r3.disconnect();     // Catch: RuntimeException -> L12 IOException -> L14 IndexOutOfBoundsException -> L16 Throwable -> L27
        throw th;     // Catch: RuntimeException -> L12 IOException -> L14 IndexOutOfBoundsException -> L16 Throwable -> L27
    L27:
        th = move-exception;
        zzi.zza();
        throw th;
    L14:
        e = e;
    L21:
        String r7 = e.getMessage();     // Catch: Throwable -> L27
        StringBuilder r8 = new StringBuilder((String.valueOf(r6).length() + 27) + String.valueOf(r7).length());     // Catch: Throwable -> L27
        r8.append("Error while pinging URL: ");     // Catch: Throwable -> L27
        r8.append(r6);     // Catch: Throwable -> L27
        r8.append(". ");     // Catch: Throwable -> L27
        r8.append(r7);     // Catch: Throwable -> L27
        Log.w("HttpUrlPinger", r8.toString(), e);     // Catch: Throwable -> L27
        zzi.zza();
        return;
    L16:
        e = move-exception;
        String r9 = e.getMessage();     // Catch: Throwable -> L27
        StringBuilder r10 = new StringBuilder((String.valueOf(r6).length() + 32) + String.valueOf(r9).length());     // Catch: Throwable -> L27
        r10.append("Error while parsing ping URL: ");     // Catch: Throwable -> L27
        r10.append(r6);     // Catch: Throwable -> L27
        r10.append(". ");     // Catch: Throwable -> L27
        r10.append(r9);     // Catch: Throwable -> L27
        Log.w("HttpUrlPinger", r10.toString(), e);     // Catch: Throwable -> L27
        zzi.zza();
        return;
    L12:
        e = e;
        goto L21
    }
}
