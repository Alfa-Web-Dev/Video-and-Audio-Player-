package com.bytedance.adsdk.qam.nf.nf.qam;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class qz extends xp {
    private static final ThreadLocal<StringBuilder> sh = null;

    static {
        sh = new AnonymousClass1();
    }

    public qz() {
        super(com.bytedance.adsdk.qam.nf.sh.lej.dvi);
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.qam
    public Object qam(Map<String, JSONObject> r4) {
        Object r3 = this.qam.qam(r4);
        if (r3 != null) goto L5;
        return null;
    L5:
        Object r5 = this.nf.qam(r4);
        if (r5 != null) goto L9;
        return null;
    L9:
        if ((r3 instanceof String) == false) goto L11;
    L15:
        StringBuilder r6 = sh.get();
        r6.append(r3);
        r6.append(r5);
        String r7 = r6.toString();
        r6.setLength(0);
        return r7;
    L11:
        if ((r5 instanceof String) == true) goto L15;
        return com.bytedance.adsdk.qam.nf.jdl.qam.qgq.qam((Number) r3, (Number) r5);
    }
}
