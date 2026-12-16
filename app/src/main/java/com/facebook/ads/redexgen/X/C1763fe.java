package com.facebook.ads.redexgen.X;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1763fe extends LinkedHashMap<String, C1762fd> {
    public C1763fe(int r3, float r4, boolean r5) {
        super(r3, r4, r5);
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry<String, C1762fd> r3) {
        if (size() <= 10) goto L6;
        return true;
    L6:
        return false;
    }
}
