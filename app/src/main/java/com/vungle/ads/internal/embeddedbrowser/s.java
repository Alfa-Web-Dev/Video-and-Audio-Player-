package com.vungle.ads.internal.embeddedbrowser;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class s {
    public static /* synthetic */ String a(int r3) {
        if (r3 != 1) goto L7;
        return "missing";
    L7:
        if (r3 != 2) goto L11;
        return "malformed";
    L11:
        if (r3 != 3) goto L15;
        return "unsupported_scheme";
    L15:
        throw null;
    }
}
