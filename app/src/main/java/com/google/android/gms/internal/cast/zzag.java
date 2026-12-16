package com.google.android.gms.internal.cast;

import android.os.Bundle;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzag {
    public static Map zza(Bundle r3, String r4) {
        Map r5 = (Map) r3.getSerializable(r4);
        if (r5 == null) goto L5;
        HashMap r6 = new HashMap();
        Iterator r7 = r5.entrySet().iterator();
    L8:
        if (r7.hasNext() == false) goto L17;
        Map.Entry r8 = (Map.Entry) r7.next();
        if (r8 == null) goto L8;
        if (r8.getKey() == null) goto L8;
        if (r8.getValue() == null) goto L8;
        r6.put((Integer) r8.getKey(), (Integer) r8.getValue());
        goto L8
    L17:
        return Collections.unmodifiableMap(r6);
    L5:
        return zzfk.zzd();
    }
}
