package com.facebook.ads.redexgen.X;

import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1Z, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public abstract class C1Z {
    public static final boolean A00(char r3) {
        if (Character.isWhitespace(r3) == false) goto L5;
    L6:
        return true;
    L5:
        if (Character.isSpaceChar(r3) == true) goto L6;
        return false;
    }
}
