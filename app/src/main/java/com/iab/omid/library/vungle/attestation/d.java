package com.iab.omid.library.vungle.attestation;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    public d() {
    }

    public b a(String r4, Context r5) {
        if (r4 != null) goto L8;
        com.iab.omid.library.vungle.utils.d.b("Cannot create mechanism: Mechanism name cannot be null");     // Catch: Exception -> L6
        return null;
    L8:
        if (r5 != null) goto L12;
        com.iab.omid.library.vungle.utils.d.b("Cannot create mechanism: Context cannot be null");     // Catch: Exception -> L6
        return null;
    L12:
        if ("FireTVFOSDAT".equals(r4) == true) goto L14;
        return null;
    L14:
        return new i(r5);
    L6:
        e = move-exception;
        com.iab.omid.library.vungle.utils.d.a("Error creating attestation mechanism: " + r4, e);
        return null;
    }
}
