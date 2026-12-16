package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.text.TextUtils;
import android.util.Log;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzao implements zzd {
    private final Application zza;
    private final zzaq zzb;
    private final zzl zzc;
    private final Executor zzd;

    public zzao(Application r3, zzaq r4, zzl r5, Executor r6) {
        this.zza = r3;
        this.zzb = r4;
        this.zzd = r6;
        this.zzc = r5;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzd
    public final Executor zza() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzd
    public final boolean zzb(String r9, JSONObject r10) {
        int r3 = r9.hashCode();
        int r4 = 0;
        if (r3 == 94746189) goto L21;
        if (r3 == 113399775) goto L8;
    L37:
        return false;
    L8:
        if (r9.equals("write") == false) goto L37;
        zzcv r5 = new zzcv(this.zza);
        Iterator<String> r11 = r10.keys();
    L11:
        if (r11.hasNext() == false) goto L16;
        String r6 = r11.next();
        Object r7 = r10.opt(r6);
        Log.d("UserMessagingPlatform", "Writing to storage: [" + r6 + "] " + String.valueOf(r7));
        if (r5.zze(r6, r7) == true) goto L14;
        Log.d("UserMessagingPlatform", "Failed writing key: ".concat(String.valueOf(r6)));
        goto L11
    L14:
        this.zzb.zzd().add(r6);
        goto L11
    L16:
        this.zzb.zzf();
        r5.zzc();
        Map r12 = r5.zzb();
        if (r12.size() <= 1) goto L19;
        this.zzc.zza(r12);
        r5.zzd();
    L19:
        return true;
    L21:
        if (r9.equals("clear") == false) goto L37;
        JSONArray r13 = r10.optJSONArray("keys");
        if (r13 != null) goto L25;
    L35:
        Log.d("UserMessagingPlatform", "Action[clear]: wrong args.".concat(String.valueOf(r10.toString())));
    L36:
        return true;
    L25:
        if (r13.length() == 0) goto L35;
        HashSet r14 = new HashSet();
        int r8 = r13.length();
    L28:
        if (r4 >= r8) goto L34;
        String r15 = r13.optString(r4);
        if (TextUtils.isEmpty(r15) == false) goto L32;
        Log.d("UserMessagingPlatform", "Action[clear]: empty key at index: " + r4);
    L33:
        r4 = r4 + 1;
        goto L28
    L32:
        r14.add(r15);
        goto L33
    L34:
        zzcw.zzb(this.zza, r14);
        goto L36
    }
}
