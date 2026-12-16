package com.iab.omid.library.bytedance2.devicevolume;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public a() {
    }

    public float a(int r3, int r4) {
        if (r4 <= 0) goto L8;
        if (r3 <= 0) goto L10;
        float r5 = r3 / r4;
        if (r5 <= 1.0f) goto L7;
        return 1.0f;
    L7:
        return r5;
    L10:
        return 0.0f;
    L8:
        return 0.0f;
    }
}
