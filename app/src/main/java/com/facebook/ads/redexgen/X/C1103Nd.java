package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1103Nd {
    public Map<String, String> A00;
    public final Map<String, String> A01;

    public C1103Nd() {
        this.A01 = new HashMap();
    }

    public final synchronized Map<String, String> A00() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 != null) goto L6;
        this.A00 = Collections.unmodifiableMap(new HashMap(this.A01));     // Catch: Throwable -> L9
    L6:
        Map<String, String> r3 = this.A00;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r3;
    }

    public final synchronized void A01(String r3, String r4) {
        monitor-enter(this);
        this.A00 = null;     // Catch: Throwable -> L7
        this.A01.put(r3, r4);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
