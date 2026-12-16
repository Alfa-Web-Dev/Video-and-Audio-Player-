package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.appevents.internal.Constants;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Purchase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f23633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final JSONObject f23634c;

    @zzt
    public static final class PendingPurchaseUpdate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final JSONObject f23635a;

        private PendingPurchaseUpdate(JSONObject r3) {
            this.f23635a = r3;
        }

        @NonNull
        public List<String> getProducts() {
            ArrayList r3 = new ArrayList();
            if (this.f23635a.has(InAppPurchaseConstants.PRODUCT_IDS) == false) goto L10;
            JSONArray r4 = this.f23635a.optJSONArray(InAppPurchaseConstants.PRODUCT_IDS);
            if (r4 == null) goto L10;
            int r5 = 0;
        L8:
            if (r5 >= r4.length()) goto L10;
            r3.add(r4.optString(r5));
            r5 = r5 + 1;
        L10:
            return r3;
        }

        @NonNull
        public String getPurchaseToken() {
            return this.f23635a.optString("purchaseToken");
        }

        /* synthetic */ PendingPurchaseUpdate(JSONObject r3, zzel r4) {
            this(r3);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface PurchaseState {
        public static final int PENDING = 2;
        public static final int PURCHASED = 1;
        public static final int UNSPECIFIED_STATE = 0;
    }

    public Purchase(@NonNull String r3, @NonNull String r4) throws JSONException {
        this.f23632a = r3;
        this.f23633b = r4;
        this.f23634c = new JSONObject(r3);
        com.google.android.gms.internal.play_billing.zzcf.zzk();
    }

    private final ArrayList a() {
        ArrayList r3 = new ArrayList();
        JSONObject r4 = this.f23634c;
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
        if ((r5 instanceof Purchase) == true) goto L8;
        return false;
    L8:
        Purchase r6 = (Purchase) r5;
        if (TextUtils.equals(this.f23632a, r6.getOriginalJson()) == true) goto L11;
    L13:
        return false;
    L11:
        if (TextUtils.equals(this.f23633b, r6.getSignature()) == false) goto L13;
        return true;
    }

    @Nullable
    public AccountIdentifiers getAccountIdentifiers() {
        JSONObject r3 = this.f23634c;
        String r4 = r3.optString("obfuscatedAccountId");
        String r5 = r3.optString("obfuscatedProfileId");
        if (r4 != null) goto L8;
        if (r5 != null) goto L8;
        return null;
    L8:
        return new AccountIdentifiers(r4, r5);
    }

    @NonNull
    public String getDeveloperPayload() {
        return this.f23634c.optString("developerPayload");
    }

    @Nullable
    public String getOrderId() {
        String r3 = this.f23634c.optString("orderId");
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return null;
    L6:
        return r3;
    }

    @NonNull
    public String getOriginalJson() {
        return this.f23632a;
    }

    @NonNull
    public String getPackageName() {
        return this.f23634c.optString("packageName");
    }

    @Nullable
    @zzt
    public PendingPurchaseUpdate getPendingPurchaseUpdate() {
        JSONObject r3 = this.f23634c.optJSONObject("pendingPurchaseUpdate");
        zzel r4 = null;
        if (r3 != null) goto L6;
        return null;
    L6:
        return new PendingPurchaseUpdate(r3, r4);
    }

    @NonNull
    public List<String> getProducts() {
        return a();
    }

    public int getPurchaseState() {
        if (this.f23634c.optInt(InAppPurchaseConstants.PURCHASE_STATE, 1) == 4) goto L5;
        return 1;
    L5:
        return 2;
    }

    public long getPurchaseTime() {
        return this.f23634c.optLong(Constants.GP_IAP_PURCHASE_TIME);
    }

    @NonNull
    public String getPurchaseToken() {
        JSONObject r3 = this.f23634c;
        return r3.optString(BidResponsed.KEY_TOKEN, r3.optString("purchaseToken"));
    }

    public int getQuantity() {
        return this.f23634c.optInt("quantity", 1);
    }

    @NonNull
    public String getSignature() {
        return this.f23633b;
    }

    @NonNull
    @Deprecated
    public ArrayList<String> getSkus() {
        return a();
    }

    public int hashCode() {
        return this.f23632a.hashCode();
    }

    public boolean isAcknowledged() {
        return this.f23634c.optBoolean("acknowledged", true);
    }

    public boolean isAutoRenewing() {
        return this.f23634c.optBoolean(Constants.GP_IAP_AUTORENEWING);
    }

    public boolean isSuspended() {
        return this.f23634c.optBoolean("suspended");
    }

    @NonNull
    public String toString() {
        return "Purchase. Json: ".concat(String.valueOf(this.f23632a));
    }
}
