package com.tiktok.iap;

import android.app.Activity;
import com.tiktok.iap.billing.client.IBillingProxy;
import com.tiktok.iap.billing.client.TTBillingFactory;
import com.tiktok.util.JSON;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class TTInAppPurchaseWrapper {
    private static final String ACT_BILLING = "ProxyBillingActivity";
    public static volatile boolean autoTrackPaymentEnable;
    public static volatile boolean autoTrackPaymentHistory;
    public static volatile int autoTrackPaymentHistoryINAPP;
    public static volatile int autoTrackPaymentHistorySUBS;
    public static volatile boolean autoTrackPaymentJson;
    public static Set<Integer> autoTrackPaymentTypes;
    public static volatile int devAutoTrack;
    public static volatile boolean hasReportedHistoryInLife;
    private static volatile IBillingProxy sBillingProxy;
    public static final ExecutorService sExecutor = null;
    private static volatile String sPreviousActivity;

    static {
        sExecutor = Executors.newSingleThreadExecutor();
        devAutoTrack = 0;
        hasReportedHistoryInLife = false;
        autoTrackPaymentEnable = true;
        autoTrackPaymentTypes = new CopyOnWriteArraySet();
        autoTrackPaymentJson = true;
        autoTrackPaymentHistory = true;
        autoTrackPaymentHistoryINAPP = 200;
        autoTrackPaymentHistorySUBS = 20;
        autoTrackPaymentTypes.add(1);
        autoTrackPaymentTypes.add(2);
    }

    public TTInAppPurchaseWrapper() {
    }

    static /* synthetic */ IBillingProxy access$000() {
        return getBillingProxy();
    }

    public static boolean canTrackINAPP() {
        if (autoTrackPaymentEnable == true) goto L5;
        return false;
    L5:
        if (autoTrackPaymentTypes.contains(1) == false) goto L9;
        return true;
    L9:
        return false;
    }

    public static boolean canTrackSUBS() {
        if (autoTrackPaymentEnable == true) goto L5;
        return false;
    L5:
        if (autoTrackPaymentTypes.contains(2) == false) goto L10;
        return true;
    L10:
        return false;
    }

    private static IBillingProxy getBillingProxy() {
        if (sBillingProxy != null) goto L16;
        monitor-enter(TTInAppPurchaseWrapper.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (sBillingProxy != null) goto L11;
        sBillingProxy = TTBillingFactory.createBillingProxy();     // Catch: Throwable -> L9
    L11:
        monitor-exit(TTInAppPurchaseWrapper.class);     // Catch: Throwable -> L9
    L16:
        return sBillingProxy;
    }

    public static void registerIapTrack() {
        if (autoTrackPaymentEnable == false) goto L9;
        sExecutor.submit(new AnonymousClass1());     // Catch: Throwable -> L6
        return;
    L9:
        return;
    }

    public static void tryReportIapEvent(Activity r3) {
        if (r3 == null) goto L28;
        if (autoTrackPaymentEnable == true) goto L8;
        return;
    L8:
        if (autoTrackPaymentHistory == false) goto L27;
        String r4 = r3.getClass().getSimpleName();     // Catch: Throwable -> L23
        if (sPreviousActivity != null) goto L12;
    L16:
        boolean r5 = false;
    L18:
        if (hasReportedHistoryInLife == false) goto L20;
        if (r5 == true) goto L20;
    L21:
        sPreviousActivity = r4;     // Catch: Throwable -> L23
        return;
    L20:
        sExecutor.submit(new AnonymousClass2());     // Catch: Throwable -> L23
        goto L21
    L12:
        if (sPreviousActivity.contains(ACT_BILLING) == false) goto L16;
        if (r4.contains(ACT_BILLING) == true) goto L16;
        r5 = true;
        goto L18
    L27:
        return;
    L29:
        return;
    }

    public static void updateConfig(JSONObject r4) {
        if (r4 != null) goto L31;
        return;
    L31:
        boolean r3 = true;
        autoTrackPaymentEnable = JSON.getBoolean(r4, "auto_track_Payment_enable", true);     // Catch: Throwable -> L28
        int r5 = 0;
        if (autoTrackPaymentEnable == true) goto L7;
    L9:
        boolean r6 = false;
    L10:
        autoTrackPaymentJson = r6;     // Catch: Throwable -> L28
        if (autoTrackPaymentEnable == true) goto L13;
    L15:
        r3 = false;
    L16:
        autoTrackPaymentHistory = r3;     // Catch: Throwable -> L28
        autoTrackPaymentHistoryINAPP = JSON.getInt(r4, "auto_track_Payment_history_inapp_size", 200);     // Catch: Throwable -> L28
        autoTrackPaymentHistorySUBS = JSON.getInt(r4, "auto_track_Payment_history_subs_size", 20);     // Catch: Throwable -> L28
        JSONArray r7 = JSON.getJsonArray(r4, "auto_track_Payment_types");     // Catch: Throwable -> L28
        if (r7 == null) goto L25;
        autoTrackPaymentTypes.clear();     // Catch: Throwable -> L28
        int r8 = r7.length();     // Catch: Throwable -> L28
    L19:
        if (r5 >= r8) goto L25;
        int r9 = r7.optInt(r5, -2);     // Catch: Throwable -> L27
        if (r9 <= 0) goto L24;
        autoTrackPaymentTypes.add(Integer.valueOf(r9));     // Catch: Throwable -> L27
    L24:
        r5 = r5 + 1;
        goto L19
    L13:
        if (JSON.getInt(r4, "auto_track_Payment_history_enable", 1) != 1) goto L15;
    L7:
        if (JSON.getInt(r4, "auto_track_Payment_json", 1) != 1) goto L9;
        r6 = true;
    L25:
        registerIapTrack();
    }
}
