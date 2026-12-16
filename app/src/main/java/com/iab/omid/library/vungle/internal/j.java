package com.iab.omid.library.vungle.internal;

import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class j {
    private static Map<String, String> a(Uri r4) {
        HashMap r3 = new HashMap();
        Iterator<String> r5 = r4.getQueryParameterNames().iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        String r6 = r5.next();
        r3.put(r6, r4.getQueryParameter(r6));
        goto L4
    L6:
        return r3;
    }

    public static void b(Uri r4) {
        String r3 = r4.getQueryParameter("method");     // Catch: Exception -> L7
        if (TextUtils.isEmpty(r3) == false) goto L10;
        com.iab.omid.library.vungle.utils.d.b("OmidNativeUrlHandler failed to handle url [" + r4.toString() + "] as 'method' not available");     // Catch: Exception -> L7
        return;
    L10:
        if (r3.hashCode() == (-1407254715)) goto L13;
    L16:
        com.iab.omid.library.vungle.utils.d.b("Unknown method in OmidNativeUrlHandler.handle :" + r3);     // Catch: Exception -> L7
        return;
    L13:
        if (r3.equals("attest") == false) goto L16;
        a(a(r4));     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        StringBuilder r5 = l.a("OmidNativeUrlHandler failed to handle url [");
        r5.append(r4.toString());
        r5.append("]");
        com.iab.omid.library.vungle.utils.d.a(r5.toString(), e);
    }

    private static void a(Map<String, String> r3) {
        String r4 = r3.get("mechanism");     // Catch: Exception -> L4
        com.iab.omid.library.vungle.attestation.e.a(g.b().a().getApplicationContext(), r4, new com.iab.omid.library.vungle.attestation.a(r3));     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.iab.omid.library.vungle.utils.d.a("Error processing attestation request in OmidNativeUrlHandler", e);
    }
}
