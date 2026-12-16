package com.rocks.themelibrary;

import android.app.Activity;
import android.view.View;
import androidx.core.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
class TransitionHelper {
    private static void a(View r3, List r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        r4.add(new Pair(r3, r3.getTransitionName()));
    }

    public static Pair[] b(Activity r3, boolean r4, Pair... r5) {
        View r6 = r3.getWindow().getDecorView();
        if (r4 == false) goto L5;
        View r7 = r6.findViewById(android.R.id.statusBarBackground);
    L6:
        View r8 = r6.findViewById(android.R.id.navigationBarBackground);
        ArrayList r9 = new ArrayList(3);
        a(r7, r9);
        a(r8, r9);
        if (r5 == null) goto L14;
        if (r5.length == 1) goto L11;
    L12:
        r9.addAll(Arrays.asList(r5));
        goto L14
    L11:
        if (r5[0] != null) goto L12;
    L14:
        return (Pair[]) r9.toArray(new Pair[r9.size()]);
    L5:
        r7 = null;
        goto L6
    }
}
