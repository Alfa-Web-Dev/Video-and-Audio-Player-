package com.airbnb.lottie;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class TextDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f22524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f22525b;

    public String a(String r3) {
        return r3;
    }

    public String b(String r3, String r4) {
        return a(r4);
    }

    public final String c(String r3, String r4) {
        if (this.f22525b == true) goto L5;
    L8:
        String r5 = b(r3, r4);
        if (this.f22525b == false) goto L11;
        this.f22524a.put(r4, r5);
    L11:
        return r5;
    L5:
        if (this.f22524a.containsKey(r4) == false) goto L8;
        return (String) this.f22524a.get(r4);
    }
}
