package com.google.android.gms.internal.play_billing;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.media3.extractor.MpegAudioUtil;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.QueryProductDetailsParams;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzc {
    public static final int zza = 0;

    static {
        zza = Runtime.getRuntime().availableProcessors();
    }

    public static int zza(Bundle r3, String r4) {
        if (r3 != null) goto L7;
        zzn(r4, "Unexpected null bundle received!");
        return 0;
    L7:
        return r3.getInt("IN_APP_MESSAGE_RESPONSE_CODE", 0);
    }

    public static int zzb(Bundle r3, String r4) {
        if (r3 != null) goto L6;
        zzn(r4, "Unexpected null bundle received!");
        return 6;
    L6:
        Object r5 = r3.get("RESPONSE_CODE");
        if (r5 != null) goto L11;
        zzm(r4, "getResponseCodeFromBundle() got null response code, assuming OK");
        return 0;
    L11:
        if ((r5 instanceof Integer) == true) goto L13;
        zzn(r4, "Unexpected type for bundle response code: ".concat(r5.getClass().getName()));
        return 6;
    L13:
        return ((Integer) r5).intValue();
    }

    public static Bundle zzc(Bundle r3, String r4, @Nullable String r5, long r6) {
        r3.putString("playBillingLibraryVersion", "9.1.0");
        if (r5 == null) goto L5;
        r3.putString("playBillingLibraryWrapperVersion", r5);
    L5:
        r3.putLong("billingClientSessionId", r6);
        return r3;
    }

    public static Bundle zzd(BillingResult r3, zzjs r4) {
        Bundle r5 = new Bundle();
        r5.putInt("RESPONSE_CODE", r3.getResponseCode());
        r5.putString("DEBUG_MESSAGE", r3.getDebugMessage());
        r5.putInt("LOG_REASON", r4.zza());
        return r5;
    }

    public static Bundle zze(BillingResult r3, zzjs r4, @Nullable String r5) {
        Bundle r6 = zzd(r3, r4);
        if (r5 == null) goto L5;
        r6.putString("ADDITIONAL_LOG_DETAILS", r5);
    L5:
        return r6;
    }

    public static Bundle zzf(BillingFlowParams r3, boolean r4, boolean r5, boolean r6, boolean r7, boolean r8, String r9, @Nullable String r10, long r11, String r12, long r13) {
        Bundle r14 = new Bundle();
        zzc(r14, "9.1.0", r10, r11);
        r14.putLong("billingClientTransactionId", r13);
        if (r3.zzb() == 0) goto L6;
        r14.putInt("prorationMode", r3.zzb());
    L6:
        if (TextUtils.isEmpty(r3.zze()) == true) goto L9;
        r14.putString("accountId", r3.zze());
    L9:
        if (TextUtils.isEmpty(r3.zzf()) == true) goto L12;
        r14.putString("obfuscatedProfileId", r3.zzf());
    L12:
        if (r3.zzt() == false) goto L15;
        r14.putBoolean("isOfferPersonalizedByDeveloper", true);
    L15:
        if (TextUtils.isEmpty(null) == true) goto L18;
        r14.putStringArrayList("skusToReplace", new ArrayList(Arrays.asList(new String[]{null})));
    L18:
        if (TextUtils.isEmpty(r3.zzh()) == true) goto L20;
        r14.putString("oldSkuPurchaseToken", r3.zzh());
    L20:
        r3.zzg();
        if (TextUtils.isEmpty(null) == true) goto L24;
        r3.zzg();
        r14.putString("oldSkuPurchaseId", null);
    L24:
        if (TextUtils.isEmpty(r3.zzi()) == true) goto L27;
        r14.putString("originalExternalTransactionId", r3.zzi());
    L27:
        if (TextUtils.isEmpty(null) == true) goto L29;
        r14.putString("paymentsPurchaseParams", null);
    L29:
        if (r4 == false) goto L32;
        if (r6 == false) goto L32;
        r14.putBoolean("enablePendingPurchases", true);
    L32:
        if (r5 == false) goto L35;
        if (r7 == false) goto L35;
        r14.putBoolean("enablePendingPurchaseForSubscriptions", true);
    L35:
        if (r8 == false) goto L37;
    L38:
        r14.putBoolean("enableAlternativeBilling", true);
    L39:
        r3.zzc();
        r3.zza();
        if (r3.getDeveloperBillingOptionParams() != null) goto L42;
    L50:
        ArrayList r15 = new ArrayList();
        Iterator r16 = r3.zzk().iterator();
    L52:
        if (r16.hasNext() == false) goto L67;
        BillingFlowParams.ProductDetailsParams r17 = (BillingFlowParams.ProductDetailsParams) r16.next();
        if (r17.getSubscriptionProductReplacementParams() == null) goto L52;
        String r18 = r17.zza().getProductId();
        BillingFlowParams.ProductDetailsParams.SubscriptionProductReplacementParams r19 = r17.getSubscriptionProductReplacementParams();
        zzek r20 = zzel.zza();
        zzeu r21 = zzev.zza();
        r21.zza(zzq(r18, BillingClient.ProductType.SUBS, r12));
        r20.zza(r21);
        zzeu r22 = zzev.zza();
        r22.zza(zzq(r19.getOldProductId(), BillingClient.ProductType.SUBS, r12));
        r20.zzb(r22);
        switch(r19.getReplacementMode()) {
            case 1: goto L64;
            case 2: goto L63;
            case 3: goto L62;
            case 4: goto L61;
            case 5: goto L60;
            case 6: goto L59;
            case 7: goto L58;
            default: goto L57;
        };
    L57:
        int r23 = 1;
    L65:
        r20.zzc(r23);
        r15.add((zzel) r20.zzi());
        goto L52
    L58:
        r23 = 9;
        goto L65
    L59:
        r23 = 8;
        goto L65
    L60:
        r23 = 7;
        goto L65
    L61:
        r23 = 6;
        goto L65
    L62:
        r23 = 4;
        goto L65
    L63:
        r23 = 3;
        goto L65
    L64:
        r23 = 2;
        goto L65
    L67:
        if (r15.isEmpty() == true) goto L69;
        zzem r24 = zzen.zza();
        r24.zza(r15);
        r14.putByteArray("subscriptionProductReplacementParamsList", ((zzen) r24.zzi()).zzQ());
    L69:
        return r14;
    L42:
        if (r3.getDeveloperBillingOptionParams().getLinkUri() == null) goto L45;
        r14.putString("developerBillingLinkUri", r3.getDeveloperBillingOptionParams().getLinkUri().toString());
    L45:
        if (r3.getDeveloperBillingOptionParams().getLaunchMode() == 0) goto L47;
        r14.putInt("developerBillingLaunchMode", r3.getDeveloperBillingOptionParams().getLaunchMode());
    L47:
        r14.putInt("developerBillingProgram", r3.getDeveloperBillingOptionParams().getBillingProgram());
        if (r3.getDeveloperBillingOptionParams().getExternalTransactionToken() == null) goto L50;
        r14.putString("externalTransactionToken", r3.getDeveloperBillingOptionParams().getExternalTransactionToken());
        goto L50
    L37:
        if (r3.getDeveloperBillingOptionParams() == null) goto L39;
        goto L38
    }

    public static Bundle zzg(String r5, @Nullable String r6, ArrayList r7, @Nullable String r8, @Nullable String r9, zza r10, long r11) {
        Bundle r12 = new Bundle();
        zzc(r12, "9.1.0", r6, r11);
        r12.putBoolean("enablePendingPurchases", true);
        r12.putString("SKU_DETAILS_RESPONSE_FORMAT", "PRODUCT_DETAILS");
        r12.putStringArrayList("PRODUCT_TYPES_TO_RETURN_MULTIPLE_OFFERS", new ArrayList(zzca.zzm(BillingClient.ProductType.SUBS, BillingClient.ProductType.INAPP)));
        r12.putStringArrayList("PRODUCT_TYPES_TO_RETURN_PREORDER_OFFERS", new ArrayList(zzca.zzl(BillingClient.ProductType.INAPP)));
        r12.putStringArrayList("PRODUCT_TYPES_TO_RETURN_RENT_OFFERS", new ArrayList(zzca.zzl(BillingClient.ProductType.INAPP)));
        r12.putBoolean("SHOULD_RETURN_UNFETCHED_PRODUCTS", true);
        if (zza.zzb(r10) == false) goto L5;
        r12.putBoolean("enablePendingPurchaseForSubscriptions", true);
    L5:
        ArrayList<String> r13 = new ArrayList();
        ArrayList<String> r14 = new ArrayList();
        ArrayList<String> r15 = new ArrayList();
        int r16 = r7.size();
        int r17 = 0;
        boolean r3 = false;
        boolean r4 = false;
    L7:
        if (r17 >= r16) goto L12;
        QueryProductDetailsParams.Product r18 = (QueryProductDetailsParams.Product) r7.get(r17);
        r13.add(null);
        r3 = r3 | (!TextUtils.isEmpty(null));
        r15.add(r18.getDynamicProductToken());
        r4 = r4 | (!TextUtils.isEmpty(r18.getDynamicProductToken()));
        if (r18.zzb().equals("first_party") == false) goto L11;
        zzbl.zzc(null, "Serialized DocId is required for constructing ExtraParams to query ProductDetails for all first party products.");
        r14.add(null);
    L11:
        r17 = r17 + 1;
        goto L7
    L12:
        if (r3 == false) goto L15;
        r12.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", r13);
    L15:
        if (r14.isEmpty() == true) goto L18;
        r12.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", r14);
    L18:
        if (TextUtils.isEmpty(null) == true) goto L20;
        r12.putString("accountName", null);
    L20:
        if (r4 == false) goto L22;
        r12.putStringArrayList("SKU_DYNAMIC_PRODUCT_TOKEN_LIST", r15);
    L22:
        return r12;
    }

    public static Bundle zzh(String r3, @Nullable String r4, long r5) {
        Bundle r6 = new Bundle();
        zzc(r6, "9.1.0", r4, r5);
        return r6;
    }

    public static BillingResult zzi(Intent r3, String r4) {
        if (r3 != null) goto L5;
        zzn("BillingHelper", "Got null intent!");
        BillingResult.Builder r5 = BillingResult.newBuilder();
        r5.setResponseCode(6);
        r5.setDebugMessage("An internal error occurred.");
        return r5.build();
    L5:
        BillingResult.Builder r6 = BillingResult.newBuilder();
        r6.setResponseCode(zzb(r3.getExtras(), r4));
        r6.setDebugMessage(zzj(r3.getExtras(), r4));
        return r6.build();
    }

    public static String zzj(Bundle r3, String r4) {
        if (r3 != null) goto L6;
        zzn(r4, "Unexpected null bundle received!");
        return "";
    L6:
        Object r5 = r3.get("DEBUG_MESSAGE");
        if (r5 != null) goto L11;
        zzm(r4, "getDebugMessageFromBundle() got null response code, assuming OK");
        return "";
    L11:
        if ((r5 instanceof String) == true) goto L13;
        zzn(r4, "Unexpected type for debug message: ".concat(r5.getClass().getName()));
        return "";
    L13:
        return (String) r5;
    }

    public static String zzk(int r3) {
        return zzb.zza(r3).toString();
    }

    @Nullable
    public static List zzl(Bundle r6, Set r7) {
        ArrayList<String> r3 = r6.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> r4 = r6.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList r5 = new ArrayList();
        if (r3 == null) goto L16;
        if (r4 == null) goto L16;
        zzm("BillingHelper", "Found purchase list of " + r3.size() + " items");
        int r8 = 0;
    L8:
        if (r8 >= r3.size()) goto L15;
        if (r8 >= r4.size()) goto L15;
        Purchase r9 = zzp(r3.get(r8), r4.get(r8), r7);
        if (r9 == null) goto L14;
        r5.add(r9);
    L14:
        r8 = r8 + 1;
    L15:
        return r5;
    L16:
        Purchase r10 = zzp(r6.getString("INAPP_PURCHASE_DATA"), r6.getString("INAPP_DATA_SIGNATURE"), r7);
        if (r10 != null) goto L20;
        zzm("BillingHelper", "Couldn't find single purchase data as well.");
        return null;
    L20:
        r5.add(r10);
        return r5;
    }

    public static void zzm(String r3, String r4) {
        if (Log.isLoggable(r3, 2) == true) goto L5;
        return;
    L5:
        if (r4.isEmpty() == true) goto L11;
        int r5 = MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND;
    L8:
        if (r4.isEmpty() == true) goto L16;
        if (r5 <= 0) goto L17;
        int r6 = Math.min(r4.length(), Math.min(4000, r5));
        Log.v(r3, r4.substring(0, r6));
        r4 = r4.substring(r6);
        r5 = r5 - r6;
        goto L8
    L17:
        return;
    L16:
        return;
    L11:
        Log.v(r3, r4);
    }

    public static void zzn(String r3, String r4) {
        if (Log.isLoggable(r3, 5) == false) goto L6;
        Log.w(r3, r4);
        return;
    }

    public static void zzo(String r3, String r4, @Nullable Throwable r5) {
        if (Log.isLoggable(r3, 5) == false) goto L13;
        if (r5 != null) goto L9;
        Log.w(r3, r4);     // Catch: Throwable -> L11
        return;
    L9:
        Log.w(r3, r4, r5);     // Catch: Throwable -> L11
        return;
    L13:
        return;
    }

    @Nullable
    private static Purchase zzp(String r3, String r4, Set r5) {
        Purchase r6 = null;
        if (r3 == null) goto L13;
        if (r4 == null) goto L13;
        Purchase r7 = new Purchase(r3, r4);     // Catch: JSONException -> L10
        r5.isEmpty();     // Catch: JSONException -> L8
        return r7;
    L8:
        e = e;
        r6 = r7;
    L11:
        zzn("BillingHelper", "Got JSONException while parsing purchase data: ".concat(e.toString()));
        return r6;
    L10:
        e = e;
    L13:
        zzm("BillingHelper", "Received a null purchase data.");
        return null;
    }

    private static String zzq(String r3, String r4, String r5) {
        return "subs:" + r5 + ":" + r3;
    }
}
