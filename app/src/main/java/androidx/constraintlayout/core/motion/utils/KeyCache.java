package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class KeyCache {
    HashMap<Object, HashMap<String, float[]>> mMap;

    public KeyCache() {
        this.mMap = new HashMap();
    }

    public float getFloatValue(Object r3, String r4, int r5) {
        if (this.mMap.containsKey(r3) == true) goto L5;
        return Float.NaN;
    L5:
        HashMap<String, float[]> r6 = this.mMap.get(r3);
        if (r6 != null) goto L8;
    L17:
        return Float.NaN;
    L8:
        if (r6.containsKey(r4) == false) goto L17;
        float[] r7 = r6.get(r4);
        if (r7 != null) goto L14;
        return Float.NaN;
    L14:
        if (r7.length <= r5) goto L17;
        return r7[r5];
    }

    public void setFloatValue(Object r3, String r4, int r5, float r6) {
        if (this.mMap.containsKey(r3) == true) goto L6;
        HashMap<String, float[]> r7 = new HashMap();
        float[] r8 = new float[r5 + 1];
        r8[r5] = r6;
        r7.put(r4, r8);
        this.mMap.put(r3, r7);
        return;
    L6:
        HashMap<String, float[]> r9 = this.mMap.get(r3);
        if (r9 != null) goto L10;
        r9 = new HashMap();
    L10:
        if (r9.containsKey(r4) == true) goto L13;
        float[] r10 = new float[r5 + 1];
        r10[r5] = r6;
        r9.put(r4, r10);
        this.mMap.put(r3, r9);
        return;
    L13:
        float[] r11 = r9.get(r4);
        if (r11 != null) goto L17;
        r11 = new float[0];
    L17:
        if (r11.length > r5) goto L19;
        r11 = Arrays.copyOf(r11, r5 + 1);
    L19:
        r11[r5] = r6;
        r9.put(r4, r11);
    }
}
