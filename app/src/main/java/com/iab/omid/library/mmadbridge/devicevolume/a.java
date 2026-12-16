package com.iab.omid.library.mmadbridge.devicevolume;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public a() {
    }

    public float a(int r3, int r4) {
        if (r4 <= 0) goto L9;
        if (r3 <= 0) goto L11;
        float r5 = r3 / r4;
        if (r5 <= 1.0f) goto L8;
        return 1.0f;
    L8:
        return r5;
    L11:
        return 0.0f;
    L9:
        return 0.0f;
    }
}
