package com.bytedance.adsdk.qam;

import java.math.BigDecimal;
import java.math.RoundingMode;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class dvi implements rmk {
    public dvi() {
    }

    public Number nf(JSONObject r5, Object[] r6) {
        if (r6 != null) goto L5;
        return null;
    L5:
        if (r6.length < 3) goto L13;
        Number r3 = qam(r6[0]);
        int r4 = qam(r6[1], 0);
        boolean r7 = qam(r6[2], false);
        if (r3 != null) goto L11;
        return null;
    L11:
        return qam(r3, r4, r7);
    L13:
        return null;
    }

    @Override // com.bytedance.adsdk.qam.rmk
    public /* synthetic */ Object qam(JSONObject r3, Object[] r4) {
        return nf(r3, r4);
    }

    public Number qam(Number r3, int r4, boolean r5) {
        if (r3 != null) goto L5;
        return null;
    L5:
        int r6 = Math.max(r4, 0);
        BigDecimal r7 = BigDecimal.valueOf(r3.doubleValue());
        if (r5 == false) goto L8;
        BigDecimal r8 = r7.setScale(r6, RoundingMode.HALF_UP);
    L9:
        if (r6 == 0) goto L16;
        if (a.a(r8).scale() <= 0) goto L16;
        return Double.valueOf(r8.doubleValue());
    L16:
        return Long.valueOf(r8.longValue());
    L8:
        r8 = r7.setScale(r6, RoundingMode.DOWN);
        goto L9
    }

    private Number qam(Object r4) {
        if (r4 != null) goto L6;
        return null;
    L6:
        if ((r4 instanceof Number) == false) goto L10;
        return (Number) r4;
    L10:
        if ((r4 instanceof String) == true) goto L15;
    L13:
        return null;
    L15:
        return Double.valueOf(Double.parseDouble((String) r4));
    }

    private int qam(Object r3, int r4) {
        if ((r3 instanceof Number) == false) goto L7;
        return ((Number) r3).intValue();
    L7:
        if ((r3 instanceof String) == true) goto L12;
    L10:
        return r4;
    L12:
        return Integer.parseInt((String) r3);
    }

    private boolean qam(Object r3, boolean r4) {
        if ((r3 instanceof Boolean) == false) goto L7;
        return ((Boolean) r3).booleanValue();
    L7:
        if ((r3 instanceof String) == true) goto L9;
        return r4;
    L9:
        return Boolean.parseBoolean((String) r3);
    }
}
