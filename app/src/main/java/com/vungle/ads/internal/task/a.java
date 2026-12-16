package com.vungle.ads.internal.task;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public a() {
    }

    public static e a(String r3, List r4, int r5) {
        if ((r5 & 1) == 0) goto L6;
        r3 = null;
    L6:
        if ((r5 & 2) == 0) goto L8;
        r4 = CollectionsKt.n();
    L8:
        Intrinsics.h(r4, "staleAdDirs");
        e r6 = new e("CleanupJob").h();
        Bundle r7 = new Bundle();
        if (r3 == null) goto L11;
        r7.putString("AD_ID_KEY", r3);
    L11:
        if (r3 != null) goto L13;
        r7.putStringArrayList("STALE_DIRS_KEY", new ArrayList(r4));
    L13:
        e r8 = r6.a(r7);
        if (r3 != null) goto L16;
        boolean r9 = true;
    L18:
        return r8.a(r9);
    L16:
        r9 = false;
        goto L18
    }
}
