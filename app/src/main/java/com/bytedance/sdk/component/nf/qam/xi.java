package com.bytedance.sdk.component.nf.qam;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class xi {
    private String nf;
    private String qam;

    private xi(String r3) {
        this.qam = r3;
    }

    public static xi qam(String r3) {
        return new xi(r3);
    }

    public String qam() {
        return this.qam;
    }

    public Charset qam(Charset r6) {
        String r3 = this.nf;     // Catch: IllegalArgumentException -> L6
        if (r3 == null) goto L8;
        return Charset.forName(r3);
    L8:
        return r6;
    L6:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X4=", "duspnAKIcNeF", "WOYshxC5fQ==", 28);
        return r6;
    }
}
