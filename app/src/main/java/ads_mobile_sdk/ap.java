package ads_mobile_sdk;

import android.content.Context;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class ap {
    public static void a(Context r3, String r4, wo r5) {
        if (r3 == null) goto L27;
        if (r4 == null) goto L22;
    L17:
        e = move-exception;
        Log.e("OMIDLIB", "Error during attestation with mechanism: ".concat(r4), e);
        return;
    L6:
        if (r4.trim().isEmpty() == true) goto L23;
        yo.a(r3).getClass();     // Catch: Exception -> L17
        dy1 r6 = (dy1) yo.f19232d.get(r4);     // Catch: Exception -> L17
        if (r6 != null) goto L11;
        return;
    L11:
        if (((fu0) r6).a() == false) goto L25;
        eu0 r7 = zo.a(r3, r4);     // Catch: Exception -> L17
        if (r7 == null) goto L26;
        r7.a(r5);     // Catch: Exception -> L17
        return;
    L26:
        return;
    L25:
        return;
    L23:
        return;
    L22:
        return;
    }
}
