package com.bytedance.sdk.openadsdk.oe.qam;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class qgq extends com.bytedance.sdk.component.qam.sh<JSONObject, JSONObject> {
    private JSONObject qam;

    public qgq(JSONObject r3) {
        this.qam = r3;
    }

    @Override // com.bytedance.sdk.component.qam.sh
    public /* bridge */ /* synthetic */ JSONObject qam(String r3, JSONObject r4, com.bytedance.sdk.component.qam.jdl r5) throws Exception {
        return qam2(r3, r4, r5);
    }

    public static void qam(com.bytedance.sdk.component.qam.qi r3, JSONObject r4) {
        r3.qam("getData", new qgq(r4));
    }

    /* JADX INFO: renamed from: qam, reason: avoid collision after fix types in other method */
    public JSONObject qam2(String r3, JSONObject r4, com.bytedance.sdk.component.qam.jdl r5) throws Exception {
        return com.bytedance.sdk.openadsdk.core.xi.nf.lej.qam(this.qam, r4);
    }
}
