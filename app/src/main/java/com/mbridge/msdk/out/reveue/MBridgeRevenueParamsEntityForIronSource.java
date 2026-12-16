package com.mbridge.msdk.out.reveue;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class MBridgeRevenueParamsEntityForIronSource extends MBridgeRevenueParamsEntity {
    public MBridgeRevenueParamsEntityForIronSource(String r3, String r4) {
        super(r3, r4);
        setMediationName("IronSource");
    }

    @Override // com.mbridge.msdk.out.reveue.MBridgeRevenueParamsEntity
    public void setDspInfo(String r3, String r4) {
        super.setDspInfo(r3, r4);
    }

    public void setIronSourceImpressionDataString(String r5, String r6) {
        if (TextUtils.isEmpty(r5) == true) goto L6;
        setMediationUnitId(r5);
    L6:
        if (TextUtils.isEmpty(r6) == true) goto L15;
        String r7 = "{" + r6 + "}";
        setSourceData(r7, r7);     // Catch: Exception -> L10
        JSONObject r8 = new JSONObject(r7);     // Catch: Exception -> L10
        setNetworkName(r8.optString("adNetwork", ""));     // Catch: Exception -> L10
        JSONObject r9 = new JSONObject();     // Catch: Exception -> L10
        r9.put("instanceName", r8.optString("instanceName", ""));     // Catch: Exception -> L10
        r9.put("instanceId", r8.optString("instanceId", ""));     // Catch: Exception -> L10
        setNetworkInfo(r9);     // Catch: Exception -> L10
        setAdType(r8.optString("adUnit", ""));     // Catch: Exception -> L10
        setRevenue(r8.optString("revenue", ""));     // Catch: Exception -> L10
        setPrecision(r8.optString("precision", ""));     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        e.printStackTrace();
        return;
    }
}
