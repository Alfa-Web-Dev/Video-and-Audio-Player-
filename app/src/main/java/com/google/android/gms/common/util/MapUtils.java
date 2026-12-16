package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class MapUtils {
    public MapUtils() {
    }

    @KeepForSdk
    public static void writeStringMapToJson(@NonNull StringBuilder r4, @NonNull HashMap<String, String> r5) {
        r4.append("{");
        Iterator<String> r3 = r5.keySet().iterator();
        boolean r6 = true;
    L4:
        if (r3.hasNext() == false) goto L13;
        String r7 = r3.next();
        if (r6 == true) goto L8;
        r4.append(",");
    L8:
        String r8 = r5.get(r7);
        r4.append("\"");
        r4.append(r7);
        r4.append("\":");
        if (r8 != null) goto L12;
        r4.append("null");
    L11:
        r6 = false;
        goto L4
    L12:
        r4.append("\"");
        r4.append(r8);
        r4.append("\"");
        goto L11
    L13:
        r4.append("}");
    }
}
