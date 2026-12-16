package com.inmobi.media;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Kf {
    public static final boolean a(Context r3, String r4) {
        Intrinsics.h(r4, "permission");
        if (r3 != null) goto L11;
        return false;
    L11:
        if (r3.checkCallingOrSelfPermission(r4) != 0) goto L9;
        return true;
    L9:
        return false;
    }
}
