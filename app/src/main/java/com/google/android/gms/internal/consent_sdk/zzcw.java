package com.google.android.gms.internal.consent_sdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcw {
    @Nullable
    public static zzcu zza(Context r3, String r4) {
        if (TextUtils.isEmpty(r4) == true) goto L21;
        String[] r5 = r4.split("/", -1);
        int r6 = r5.length;
        if (r6 != 1) goto L9;
        String r7 = String.valueOf(r3.getPackageName());
        String r8 = r5[0];
        String r9 = r7.concat("_preferences");
    L12:
        if (TextUtils.isEmpty(r9) == false) goto L14;
        return null;
    L14:
        if (TextUtils.isEmpty(r8) == false) goto L16;
        return null;
    L16:
        return new zzcu(r9, r8);
    L9:
        if (r6 != 2) goto L17;
        r9 = r5[0];
        r8 = r5[1];
        goto L12
    L17:
        return null;
    L21:
        return null;
    }

    public static void zzb(Context r3, Set r4) {
        zzcv r5 = new zzcv(r3);
        Iterator r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L9;
        String r7 = (String) r6.next();
        zzcu r8 = zza(r3, r7);
        if (r8 == null) goto L7;
        zzcv.zza(r5, r8.zza).remove(r8.zzb);
        goto L4
    L7:
        Log.d("UserMessagingPlatform", "clearKeys: unable to process key: ".concat(String.valueOf(r7)));
        goto L4
    L9:
        r5.zzc();
    }
}
