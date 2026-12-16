package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class QuantizerCelebi {
    private QuantizerCelebi() {
    }

    public static Map<Integer, Integer> quantize(int[] r5, int r6) {
        Set<Integer> r3 = new QuantizerWu().quantize(r5, r6).colorToCount.keySet();
        int[] r4 = new int[r3.size()];
        Iterator<Integer> r7 = r3.iterator();
        int r8 = 0;
    L4:
        if (r7.hasNext() == false) goto L7;
        r4[r8] = r7.next().intValue();
        r8 = r8 + 1;
        goto L4
    L7:
        return QuantizerWsmeans.quantize(r5, r4, r6);
    }
}
