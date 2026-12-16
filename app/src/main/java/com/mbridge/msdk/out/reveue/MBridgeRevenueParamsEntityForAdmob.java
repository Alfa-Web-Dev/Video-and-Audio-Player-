package com.mbridge.msdk.out.reveue;

import android.text.TextUtils;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class MBridgeRevenueParamsEntityForAdmob extends MBridgeRevenueParamsEntity {
    public MBridgeRevenueParamsEntityForAdmob(String r3, String r4) {
        super(r3, r4);
        setMediationName("Admob");
    }

    @Override // com.mbridge.msdk.out.reveue.MBridgeRevenueParamsEntity
    public void setAdType(String r3) {
        super.setAdType(r3);
    }

    public void setAdmobResponseInfo(String r7) {
    L13:
        e = move-exception;
        e.printStackTrace();
        return;
    L3:
        if (TextUtils.isEmpty(r7) == true) goto L23;
        setSourceData(r7, r7);     // Catch: Exception -> L13
        JSONObject r8 = new JSONObject(r7).optJSONObject("Loaded Adapter Response");     // Catch: Exception -> L13
        if (r8 == null) goto L24;
        JSONObject r3 = r8.optJSONObject("Credentials");     // Catch: Exception -> L13
        if (r3 == null) goto L16;
        JSONObject r4 = new JSONObject();     // Catch: Exception -> L13
        Iterator<String> r5 = r3.keys();     // Catch: Exception -> L13
    L11:
        if (r5.hasNext() == false) goto L15;
        String r6 = r5.next();     // Catch: Exception -> L13
        r4.put(r6, r3.get(r6) + "");     // Catch: Exception -> L13
        goto L11
    L15:
        setNetworkInfo(r4);     // Catch: Exception -> L13
    L16:
        setNetworkName(r8.optString("Ad Source Name"));     // Catch: Exception -> L13
        return;
    L24:
        return;
    }

    public void setAdmobRevenueInfo(int r3, long r4, String r5) {
        setRevenue(r4 + "");
        setPrecision(r3 + "");
        setCurrency(r5);
    }

    @Override // com.mbridge.msdk.out.reveue.MBridgeRevenueParamsEntity
    public void setDspInfo(String r3, String r4) {
        super.setDspInfo(r3, r4);
    }
}
