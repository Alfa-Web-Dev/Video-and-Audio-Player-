package com.iab.omid.library.vungle.attestation;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d f46033a = null;

    static {
        f46033a = new d();
    }

    public static void a(Context r3, String r4, a r5) {
        if (r3 != null) goto L8;
        String r6 = "Attestation failed: Application Context cannot be null";
    L4:
        com.iab.omid.library.vungle.utils.d.b(r6);     // Catch: Exception -> L6
        return;
    L8:
        if (r4 != null) goto L28;
    L24:
        r6 = "Attestation failed: Mechanism name cannot be null or empty";
        goto L4
    L28:
    L6:
        e = move-exception;
        com.iab.omid.library.vungle.utils.d.a("Error during attestation with mechanism: " + r4, e);
        return;
    L10:
        if (r4.trim().isEmpty() == true) goto L24;
        if (r5 != null) goto L15;
        r6 = "Attestation failed: Attestation arguments cannot be null";
        goto L4
    L15:
        if (c.a(r3).a(r4) == true) goto L19;
        StringBuilder r7 = new StringBuilder();     // Catch: Exception -> L6
        r7.append("Mechanism not supported on this device: ");     // Catch: Exception -> L6
        r7.append(r4);     // Catch: Exception -> L6
    L17:
        com.iab.omid.library.vungle.utils.d.d(r7.toString());     // Catch: Exception -> L6
        return;
    L19:
        b r8 = f46033a.a(r4, r3);     // Catch: Exception -> L6
        if (r8 == null) goto L23;
        r8.a(r5);     // Catch: Exception -> L6
        return;
    L23:
        r7 = new StringBuilder();     // Catch: Exception -> L6
        r7.append("Failed to create mechanism: ");     // Catch: Exception -> L6
        r7.append(r4);     // Catch: Exception -> L6
        goto L17
    }
}
