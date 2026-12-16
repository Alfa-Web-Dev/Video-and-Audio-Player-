package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.appevents.internal.Constants;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class PurchaseHistoryRecord {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f23637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final JSONObject f23638c;

    public PurchaseHistoryRecord(@NonNull String r3, @NonNull String r4) throws JSONException {
        this.f23636a = r3;
        this.f23637b = r4;
        this.f23638c = new JSONObject(r3);
    }

    private final ArrayList a() {
        ArrayList r3 = new ArrayList();
        JSONObject r4 = this.f23638c;
        if (r4.has(InAppPurchaseConstants.PRODUCT_IDS) == false) goto L11;
        JSONArray r5 = r4.optJSONArray(InAppPurchaseConstants.PRODUCT_IDS);
        if (r5 == null) goto L13;
        int r6 = 0;
    L8:
        if (r6 >= r5.length()) goto L13;
        r3.add(r5.optString(r6));
        r6 = r6 + 1;
    L13:
        return r3;
    L11:
        if (r4.has("productId") == false) goto L13;
        r3.add(r4.optString("productId"));
        goto L13
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof PurchaseHistoryRecord) == true) goto L8;
        return false;
    L8:
        PurchaseHistoryRecord r6 = (PurchaseHistoryRecord) r5;
        if (TextUtils.equals(this.f23636a, r6.getOriginalJson()) == true) goto L11;
    L13:
        return false;
    L11:
        if (TextUtils.equals(this.f23637b, r6.getSignature()) == false) goto L13;
        return true;
    }

    @NonNull
    public String getDeveloperPayload() {
        return this.f23638c.optString("developerPayload");
    }

    @NonNull
    public String getOriginalJson() {
        return this.f23636a;
    }

    @NonNull
    public List<String> getProducts() {
        return a();
    }

    public long getPurchaseTime() {
        return this.f23638c.optLong(Constants.GP_IAP_PURCHASE_TIME);
    }

    @NonNull
    public String getPurchaseToken() {
        JSONObject r3 = this.f23638c;
        return r3.optString(BidResponsed.KEY_TOKEN, r3.optString("purchaseToken"));
    }

    public int getQuantity() {
        return this.f23638c.optInt("quantity", 1);
    }

    @NonNull
    public String getSignature() {
        return this.f23637b;
    }

    @NonNull
    @Deprecated
    public ArrayList<String> getSkus() {
        return a();
    }

    public int hashCode() {
        return this.f23636a.hashCode();
    }

    @NonNull
    public String toString() {
        return "PurchaseHistoryRecord. Json: ".concat(String.valueOf(this.f23636a));
    }
}
