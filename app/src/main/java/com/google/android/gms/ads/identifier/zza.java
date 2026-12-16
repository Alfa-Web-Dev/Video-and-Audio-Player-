package com.google.android.gms.ads.identifier;

import android.net.Uri;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zza extends Thread {
    final /* synthetic */ Map zza;

    zza(AdvertisingIdClient r3, Map r4) {
        this.zza = r4;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Map r3 = this.zza;
        Uri.Builder r4 = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps").buildUpon();
        Iterator r5 = r3.keySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        String r6 = (String) r5.next();
        r4.appendQueryParameter(r6, (String) r3.get(r6));
        goto L4
    L6:
        zzc.zza(r4.build().toString());
    }
}
