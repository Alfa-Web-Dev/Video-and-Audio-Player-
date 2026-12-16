package com.mbridge.msdk.out.reveue;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class MBridgeRevenueParamsEntityForTradPlus extends MBridgeRevenueParamsEntity {
    public MBridgeRevenueParamsEntityForTradPlus(String r3, String r4) {
        super(r3, r4);
        setMediationName("TradPlus");
    }

    @Override // com.mbridge.msdk.out.reveue.MBridgeRevenueParamsEntity
    public void setDspInfo(String r3, String r4) {
        super.setDspInfo(r3, r4);
    }

    public void setTradPlusAdInfo(String r8) {
        if (TextUtils.isEmpty(r8) == false) goto L15;
    L13:
        setSourceData(r8, r8);
        return;
    L15:
        String r4 = r8.replace("\"", "\\\"").replace("----------------------\n", "{\"").replaceAll("(?<!\"):(?!\")", "\":\"").replace("\n", "\",\"");     // Catch: Exception -> L7
        if (r4.endsWith("\"") == false) goto L9;
        String r3 = (r4 + "}").replace(",\"}", "}");     // Catch: Exception -> L7
    L10:
        JSONObject r5 = new JSONObject(r3);     // Catch: Exception -> L7
        setAdType(r5.optInt("placementAdType") + "");     // Catch: Exception -> L7
        setMediationUnitId(r5.optString("tpAdUnitId"));     // Catch: Exception -> L7
        setNetworkName(r5.optString("adSourceName"));     // Catch: Exception -> L7
        setBidType(Boolean.valueOf(r5.optBoolean("isBiddingNetwork", false)));     // Catch: Exception -> L7
        setRevenue(r5.optString("ecpm", ""));     // Catch: Exception -> L7
        setPrecision(r5.optString("ecpmPrecision", ""));     // Catch: Exception -> L7
        JSONObject r6 = new JSONObject();     // Catch: Exception -> L7
        r6.put("instanceName", r5.optString("adSourceName", ""));     // Catch: Exception -> L7
        r6.put("instanceId", r5.optString("adSourceId", ""));     // Catch: Exception -> L7
        setNetworkInfo(r6);     // Catch: Exception -> L7
        goto L13
    L9:
        r3 = r4 + "\"}";     // Catch: Exception -> L7
    L7:
        e = move-exception;
        e.printStackTrace();
        goto L13
    }
}
