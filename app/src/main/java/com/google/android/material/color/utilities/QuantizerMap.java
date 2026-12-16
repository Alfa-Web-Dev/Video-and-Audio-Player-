package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class QuantizerMap implements Quantizer {
    Map<Integer, Integer> colorToCount;

    public QuantizerMap() {
    }

    public Map<Integer, Integer> getColorToCount() {
        return this.colorToCount;
    }

    @Override // com.google.android.material.color.utilities.Quantizer
    public QuantizerResult quantize(int[] r6, int r7) {
        LinkedHashMap r8 = new LinkedHashMap();
        int r3 = r6.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L9;
        int r5 = r6[r4];
        Integer r9 = (Integer) r8.get(Integer.valueOf(r5));
        int r10 = 1;
        if (r9 == null) goto L8;
        r10 = 1 + r9.intValue();
    L8:
        r8.put(Integer.valueOf(r5), Integer.valueOf(r10));
        r4 = r4 + 1;
        goto L3
    L9:
        this.colorToCount = r8;
        return new QuantizerResult(r8);
    }
}
