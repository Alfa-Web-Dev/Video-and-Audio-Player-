package com.mbridge.msdk.mbbid.out;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.click.a;
import com.mbridge.msdk.system.NoProGuard;

/* JADX INFO: loaded from: classes5.dex */
public class BidResponsed implements NoProGuard {
    public static final String KEY_BID_ID = "bid";
    public static final String KEY_CUR = "cur";
    public static final String KEY_LN = "ln";
    public static final String KEY_PRICE = "price";
    public static final String KEY_TOKEN = "token";
    public static final String KEY_WN = "wn";
    private String bidId;
    private String bidToken;
    private String cur;
    protected String ln;
    private String price;
    protected String wn;

    public BidResponsed() {
    }

    public String getBidId() {
        return this.bidId;
    }

    public String getBidToken() {
        return this.bidToken;
    }

    public String getCur() {
        return this.cur;
    }

    public String getLn() {
        return this.ln;
    }

    public String getPrice() {
        return this.price;
    }

    public String getWn() {
        return this.wn;
    }

    public void sendLossNotice(Context r8, BidLossCode r9) {
        if (TextUtils.isEmpty(this.ln) == true) goto L12;
        if (r8 == null) goto L13;
        if (r9 == null) goto L14;
        StringBuilder r3 = new StringBuilder(this.ln);
        if (this.ln.contains("?") == false) goto L9;
        r3.append("&");
    L10:
        r3.append("reason=");
        r3.append(r9.getCurrentCode());
        a.a(r8, null, "", r3.toString(), false, false);
        return;
    L9:
        r3.append("?");
        goto L10
    L14:
        return;
    L13:
        return;
    }

    public void sendWinNotice(Context r8) {
        if (TextUtils.isEmpty(this.wn) == true) goto L7;
        if (r8 == null) goto L8;
        a.a(r8, null, "", this.wn, false, false);
        return;
    L8:
        return;
    }

    protected void setBidId(String r3) {
        this.bidId = r3;
    }

    protected void setBidToken(String r3) {
        this.bidToken = r3;
    }

    protected void setCur(String r3) {
        this.cur = r3;
    }

    protected void setPrice(String r3) {
        this.price = r3;
    }
}
