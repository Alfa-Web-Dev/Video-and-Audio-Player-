package com.bytedance.sdk.openadsdk.sh.qam.qam;

import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xi extends nih<JSONObject> {
    private static final AtomicInteger qam = null;
    private com.bytedance.sdk.openadsdk.sh.qam nf;

    static {
        qam = new AtomicInteger(0);
    }

    public xi(final com.bytedance.sdk.openadsdk.sh.qam r3) {
        super(r3.qam, new AnonymousClass1(r3));
        qam(r3.qgq() ? 1 : 0);
        this.nf = r3;
    }

    static /* synthetic */ AtomicInteger xi() {
        return qam;
    }

    public String qgq() {
        com.bytedance.sdk.openadsdk.sh.qam r3 = this.nf;
        if (r3 != null) goto L5;
        return null;
    L5:
        return r3.wc();
    }

    @Override // com.bytedance.qam.qam
    public byte[] sh() {
        JSONObject r3 = lej();
        if (r3 == null) goto L8;
        String r4 = r3.toString();
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.getBytes(StandardCharsets.UTF_8);
    L8:
        return null;
    }

    @Override // com.bytedance.qam.qam
    public String toString() {
        com.bytedance.sdk.openadsdk.sh.qam r3 = this.nf;
        if (r3 == null) goto L7;
        return r3.wc();
    L7:
        return super.toString();
    }

    public xi(String r3, JSONObject r4) {
        super(r3, r4);
    }
}
