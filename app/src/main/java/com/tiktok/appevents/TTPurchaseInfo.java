package com.tiktok.appevents;

import com.tiktok.util.JSON;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class TTPurchaseInfo {
    private String eventId;
    private boolean isAutoTrack;
    private boolean isSubs;
    private final JSONObject purchase;
    private final JSONObject skuDetails;

    public static class InvalidTTPurchaseInfoException extends Exception {
        public InvalidTTPurchaseInfoException(String r3) {
            super(r3);
        }
    }

    public TTPurchaseInfo(JSONObject r3, JSONObject r4) throws InvalidTTPurchaseInfoException {
        this.isSubs = false;
        if (isValidPurchase(r3) == false) goto L18;
        if (isValidSkuDetails(r4) == false) goto L16;
        String r5 = JSON.getString(r3, "productId");
        String r6 = JSON.getString(r4, "productId");
        if (r5 != null) goto L9;
    L13:
        this.purchase = r3;
        this.skuDetails = r4;
        return;
    L9:
        if (r5.equals(r6) == true) goto L13;
        throw new InvalidTTPurchaseInfoException("Product Id does not match");
    L16:
        throw new InvalidTTPurchaseInfoException("Not a valid skuDetails Object");
    L18:
        throw new InvalidTTPurchaseInfoException("Not a valid purchase object");
    }

    private boolean isValidPurchase(JSONObject r3) {
        if (r3.isNull("orderId") == false) goto L5;
        return false;
    L5:
        if (r3.isNull("productId") == true) goto L10;
        return true;
    L10:
        return false;
    }

    private boolean isValidSkuDetails(JSONObject r3) {
        if (r3.isNull("price") == false) goto L5;
        return false;
    L5:
        if (r3.isNull("productId") == true) goto L10;
        return true;
    L10:
        return false;
    }

    public String getEventId() {
        return this.eventId;
    }

    public JSONObject getPurchase() {
        return this.purchase;
    }

    public JSONObject getSkuDetails() {
        return this.skuDetails;
    }

    public boolean isAutoTrack() {
        return this.isAutoTrack;
    }

    public boolean isSubs() {
        return this.isSubs;
    }

    public void setAutoTrack(boolean r3) {
        this.isAutoTrack = r3;
    }

    public void setSubs(boolean r3) {
        this.isSubs = r3;
    }

    public TTPurchaseInfo(JSONObject r3, JSONObject r4, String r5) throws InvalidTTPurchaseInfoException {
        this(r3, r4);
        this.eventId = r5;
    }
}
