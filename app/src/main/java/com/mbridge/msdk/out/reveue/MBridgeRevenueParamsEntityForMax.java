package com.mbridge.msdk.out.reveue;

import android.text.TextUtils;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes5.dex */
public class MBridgeRevenueParamsEntityForMax extends MBridgeRevenueParamsEntity {
    public MBridgeRevenueParamsEntityForMax(String r3, String r4) {
        super(r3, r4);
        setMediationName("Max");
    }

    @Override // com.mbridge.msdk.out.reveue.MBridgeRevenueParamsEntity
    public void setDspInfo(String r3, String r4) {
        super.setDspInfo(r3, r4);
    }

    public void setMaxAdInfo(String r8, String r9) {
        if (TextUtils.isEmpty(r8) == true) goto L9;
        JSONObject r5 = new JSONObject(r8.replace("MediatedAd", "").replace("=", ":").replace(" ", ""));     // Catch: Exception -> L6
        setAdType(r5.optString(IjkMediaMeta.IJKM_KEY_FORMAT));     // Catch: Exception -> L6
        setMediationUnitId(r5.optString(HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID));     // Catch: Exception -> L6
        setNetworkName(r5.optString("networkName"));     // Catch: Exception -> L6
    L6:
        e = move-exception;
        e.printStackTrace();
    L9:
        if (TextUtils.isEmpty(r9) == false) goto L37;
    L33:
        setSourceData(r8, r9);
        return;
    L37:
        JSONArray r3 = new JSONObject(r9.replace("MaxAdWaterfallInfo", "").replace("MaxResponseInfo", "").replace("MaxMediatedNetworkInfo", "").replace("Bundle", "").replace("=", ":").replace(" ", "")).optJSONArray("networkResponses");     // Catch: Exception -> L27
        if (r3 == null) goto L33;
        int r4 = 0;
    L14:
        if (r4 >= r3.length()) goto L33;
        JSONObject r6 = r3.getJSONObject(r4);     // Catch: Exception -> L27
        if (r6.optString("adLoadState", "").equals("AD_LOADED") == true) goto L17;
        r4 = r4 + 1;
        goto L14
    L17:
        setBidType(Boolean.valueOf(r6.optBoolean("isBidding", false)));     // Catch: Exception -> L27
        JSONArray r7 = r6.optJSONArray("credentials");     // Catch: Exception -> L27
        if (r7 == null) goto L33;
        if (r7.length() <= 0) goto L33;
        JSONObject r10 = r7.optJSONObject(0);     // Catch: Exception -> L27
        if (r10 == null) goto L33;
        JSONObject r11 = new JSONObject();     // Catch: Exception -> L27
        Iterator<String> r12 = r10.keys();     // Catch: Exception -> L27
    L25:
        if (r12.hasNext() == false) goto L29;
        String r13 = r12.next();     // Catch: Exception -> L27
        r11.put(r13, r10.get(r13) + "");     // Catch: Exception -> L27
        goto L25
    L29:
        setNetworkInfo(r11);     // Catch: Exception -> L27
    L27:
        e = move-exception;
        e.printStackTrace();
        goto L33
    }

    public void setMaxRevenueInfo(String r3, Double r4) {
        setRevenue(r4 + "");
        setPrecision(r3 + "");
    }
}
