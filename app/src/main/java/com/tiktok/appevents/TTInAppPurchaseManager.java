package com.tiktok.appevents;

import android.text.TextUtils;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.appevents.internal.Constants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import com.tiktok.util.JSON;
import java.math.BigDecimal;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
class TTInAppPurchaseManager {
    TTInAppPurchaseManager() {
    }

    private static JSONArray getContents(TTPurchaseInfo r11) {
        JSONArray r6 = JSON.buildArr();
        JSONObject r7 = JSON.build();     // Catch: Throwable -> L12
        JSON.putObject(r7, "content_id", JSON.getString(r11.getPurchase(), "productId"));     // Catch: Throwable -> L12
        if (r11.isSubs() == false) goto L6;
        String r9 = "SUB";
    L7:
        JSON.putObject(r7, TTContentsEventConstants.Params.EVENT_PROPERTY_CONTENT_TYPE, r9);     // Catch: Throwable -> L12
        JSON.putInt(r7, "quantity", JSON.getInt(r11.getPurchase(), "quantity"));     // Catch: Throwable -> L12
        JSON.putDouble(r7, "price", getPrice(r11.getSkuDetails()));     // Catch: Throwable -> L12
        JSON.putObject(r7, "title", JSON.getString(r11.getSkuDetails(), "title"));     // Catch: Throwable -> L12
        JSON.putObject(r7, "description", JSON.getString(r11.getSkuDetails(), "description"));     // Catch: Throwable -> L12
        JSON.putObject(r7, "subscription_period", JSON.getString(r11.getSkuDetails(), Constants.GP_IAP_SUBSCRIPTION_PERIOD));     // Catch: Throwable -> L12
        JSON.putInt(r7, "subscription_period_number", JSON.getInt(r11.getSkuDetails(), "subscriptionPeriodNumber"));     // Catch: Throwable -> L12
        JSON.putObject(r7, "free_trial_period", JSON.getString(r11.getSkuDetails(), Constants.GP_IAP_FREE_TRIAL_PERIOD));     // Catch: Throwable -> L12
        JSONArray r3 = JSON.buildArr();     // Catch: Throwable -> L12
        JSONObject r4 = JSON.build();     // Catch: Throwable -> L12
        JSON.putObject(r4, "offer_id", JSON.getString(r11.getSkuDetails(), "offer_id"));     // Catch: Throwable -> L12
        JSON.putObject(r4, "type", JSON.getString(r11.getSkuDetails(), CampaignEx.JSON_KEY_OFFER_TYPE));     // Catch: Throwable -> L12
        JSON.putObject(r4, "price", JSON.getString(r11.getSkuDetails(), "price"));     // Catch: Throwable -> L12
        if (TextUtils.isEmpty(JSON.getString(r11.getSkuDetails(), Constants.GP_IAP_FREE_TRIAL_PERIOD)) == true) goto L10;
        JSON.putObject(r4, "payment_mode", "pay_as_you_go");     // Catch: Throwable -> L12
    L10:
        JSON.putArr(r3, r4);     // Catch: Throwable -> L12
        JSON.putObject(r7, "offers", r3);     // Catch: Throwable -> L12
        JSON.putArr(r6, r7);     // Catch: Throwable -> L12
        goto L11
    L6:
        r9 = "SKU";
    L11:
        return r6;
    }

    private static JSONObject getOrder(TTPurchaseInfo r4) {
        JSONObject r3 = JSON.build();
        JSON.putObject(r3, TTContentsEventConstants.Params.EVENT_PROPERTY_ORDER_ID, JSON.getString(r4.getPurchase(), "orderId"));     // Catch: Throwable -> L5
        JSON.putLong(r3, "order_time", JSON.getLong(r4.getPurchase(), Constants.GP_IAP_PURCHASE_TIME));     // Catch: Throwable -> L5
        String r5 = JSON.getString(r4.getPurchase(), "purchaseToken");     // Catch: Throwable -> L5
        JSON.putObject(r3, "order_token", JSON.getString(r4.getPurchase(), BidResponsed.KEY_TOKEN, r5));     // Catch: Throwable -> L5
        JSON.putObject(r3, "is_auto_renewing", Boolean.valueOf(JSON.getBoolean(r4.getPurchase(), Constants.GP_IAP_AUTORENEWING, false)));     // Catch: Throwable -> L5
    L4:
        return r3;
    }

    private static double getPrice(JSONObject r4) {
        return BigDecimal.valueOf(JSON.getLong(r4, Constants.GP_IAP_PRICE_AMOUNT_MICROS_V2V4, 0) / 1000000.0d).doubleValue();
    L4:
        return 0.0d;
    }

    static JSONObject getPurchaseProps(TTPurchaseInfo r5) {
        JSONObject r3 = JSON.build();     // Catch: Throwable -> L7
        if (r5.isAutoTrack() == false) goto L5;
        JSON.putObject(r3, "type", "auto");     // Catch: Throwable -> L7
    L5:
        JSON.putObject(r3, "currency", JSON.getString(r5.getSkuDetails(), Constants.GP_IAP_PRICE_CURRENCY_CODE_V2V4));     // Catch: Throwable -> L7
        JSON.putDouble(r3, "value", getPrice(r5.getSkuDetails()));     // Catch: Throwable -> L7
        JSON.putDouble(r3, TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, JSON.getInt(r5.getPurchase(), InAppPurchaseConstants.PURCHASE_STATE, 1));     // Catch: Throwable -> L7
        JSONObject r4 = JSON.build();     // Catch: Throwable -> L7
        JSON.putObject(r4, "purchase", r5.getPurchase());     // Catch: Throwable -> L7
        JSON.putObject(r4, "sku", r5.getSkuDetails());     // Catch: Throwable -> L7
        JSON.putObject(r3, "original_json", r4);     // Catch: Throwable -> L7
        JSON.putObject(r3, TTContentsEventConstants.Params.EVENT_PROPERTY_CONTENTS, getContents(r5));     // Catch: Throwable -> L7
        JSON.putObject(r3, "order", getOrder(r5));     // Catch: Throwable -> L7
        return r3;
    L7:
        return null;
    }
}
