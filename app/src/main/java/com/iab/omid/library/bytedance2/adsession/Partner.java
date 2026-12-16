package com.iab.omid.library.bytedance2.adsession;

import com.iab.omid.library.bytedance2.utils.g;

/* JADX INFO: loaded from: classes5.dex */
public class Partner {
    private final String name;
    private final String version;

    private Partner(String r3, String r4) {
        this.name = r3;
        this.version = r4;
    }

    public static Partner createPartner(String r3, String r4) {
        g.a(r3, "Name is null or empty");
        g.a(r4, "Version is null or empty");
        return new Partner(r3, r4);
    }

    public String getName() {
        return this.name;
    }

    public String getVersion() {
        return this.version;
    }
}
