package com.mbridge.msdk.mbbid.common;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class BidResponsedEx extends BidResponsed {
    public static final String KEY_CID = "cid";
    public static final String KEY_MACORS = "macors";
    public static final String TAG = "BidResponsedEx";
    private String cid;

    public BidResponsedEx() {
    }

    public static String decodePrice(String r3) {
        return r3;
    }

    public static BidResponsedEx parseBidResponsedEx(JSONObject r5, String r6) {
        BidResponsedEx r7 = null;
        if (r5 != null) goto L21;
    L20:
        return r7;
    L21:
        BidResponsedEx r3 = new BidResponsedEx();     // Catch: Throwable -> L18
        r3.setBidId(r5.optString(BidResponsed.KEY_BID_ID));     // Catch: Throwable -> L13
        r3.setCur(r5.optString(BidResponsed.KEY_CUR));     // Catch: Throwable -> L13
        r3.setPrice(r5.optString("price"));     // Catch: Throwable -> L13
        r3.setCid(r5.optString("cid"));     // Catch: Throwable -> L13
        r3.setBidToken(r5.optString(BidResponsed.KEY_TOKEN));     // Catch: Throwable -> L13
        JSONObject r8 = r5.optJSONObject(KEY_MACORS);     // Catch: Throwable -> L13
        String r4 = r5.optString("ln");     // Catch: Throwable -> L13
        String r9 = r5.optString(BidResponsed.KEY_WN);     // Catch: Throwable -> L13
        if (r8 != null) goto L8;
    L15:
        r3.setLn(r4);     // Catch: Throwable -> L13
        r3.setWn(r9);     // Catch: Throwable -> L13
        return r3;
    L8:
        if (r8.length() <= 0) goto L15;
        Iterator<String> r10 = r8.keys();     // Catch: Throwable -> L13
    L11:
        if (r10.hasNext() == false) goto L15;
        String r11 = r10.next();     // Catch: Throwable -> L13
        String r12 = r8.getString(r11);     // Catch: Throwable -> L13
        r4 = replaceUrl(r4, r11, r12);     // Catch: Throwable -> L13
        r9 = replaceUrl(r9, r11, r12);     // Catch: Throwable -> L13
    L13:
        th = th;
        r7 = r3;
    L19:
        q0.b(TAG, th.getMessage());
    L18:
        th = th;
        goto L19
    }

    private static String replaceUrl(String r3, String r4, String r5) {
    L10:
        e = move-exception;
        e.printStackTrace();
    L12:
        return r3;
    L3:
        if (TextUtils.isEmpty(r3) == true) goto L12;
        if (TextUtils.isEmpty(r4) == true) goto L12;
        if (TextUtils.isEmpty(r5) == true) goto L12;
        return r3.replaceAll("\\{" + r4 + "\\}", r5);
    }

    public String getCid() {
        return this.cid;
    }

    public void setCid(String r3) {
        this.cid = r3;
    }

    public void setLn(String r3) {
        this.ln = r3;
    }

    public void setWn(String r3) {
        this.wn = r3;
    }
}
