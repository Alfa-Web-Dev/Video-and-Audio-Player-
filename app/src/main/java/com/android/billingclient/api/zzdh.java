package com.android.billingclient.api;

/* JADX INFO: loaded from: classes2.dex */
final class zzdh {
    static final BillingResult A = null;
    static final BillingResult B = null;
    static final BillingResult C = null;
    static final BillingResult D = null;
    static final BillingResult E = null;
    static final BillingResult F = null;
    static final BillingResult G = null;
    static final BillingResult H = null;
    static final BillingResult I = null;
    static final BillingResult J = null;
    static final BillingResult K = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final BillingResult f23727a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final BillingResult f23728b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final BillingResult f23729c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final BillingResult f23730d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final BillingResult f23731e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final BillingResult f23732f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final BillingResult f23733g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final BillingResult f23734h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final BillingResult f23735i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final BillingResult f23736j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final BillingResult f23737k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final BillingResult f23738l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final BillingResult f23739m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final BillingResult f23740n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final BillingResult f23741o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final BillingResult f23742p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final BillingResult f23743q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final BillingResult f23744r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final BillingResult f23745s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final BillingResult f23746t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final BillingResult f23747u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final BillingResult f23748v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final BillingResult f23749w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final BillingResult f23750x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final BillingResult f23751y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final BillingResult f23752z = null;

    static {
        BillingResult.Builder r3 = BillingResult.newBuilder();
        r3.setResponseCode(3);
        r3.setDebugMessage("Google Play In-app Billing API version is less than 3");
        r3.build();
        BillingResult.Builder r4 = BillingResult.newBuilder();
        r4.setResponseCode(3);
        r4.setDebugMessage("Google Play In-app Billing API version is less than 9");
        f23727a = r4.build();
        BillingResult.Builder r5 = BillingResult.newBuilder();
        r5.setResponseCode(3);
        r5.setDebugMessage("Billing service unavailable on device.");
        f23728b = r5.build();
        BillingResult.Builder r6 = BillingResult.newBuilder();
        r6.setResponseCode(2);
        r6.setDebugMessage("Billing service unavailable on device.");
        f23729c = r6.build();
        BillingResult.Builder r7 = BillingResult.newBuilder();
        r7.setResponseCode(5);
        r7.setDebugMessage("Client is already in the process of connecting to billing service.");
        f23730d = r7.build();
        BillingResult.Builder r8 = BillingResult.newBuilder();
        r8.setResponseCode(5);
        r8.setDebugMessage("The list of SKUs can't be empty.");
        r8.build();
        BillingResult.Builder r9 = BillingResult.newBuilder();
        r9.setResponseCode(5);
        r9.setDebugMessage("SKU type can't be empty.");
        r9.build();
        BillingResult.Builder r10 = BillingResult.newBuilder();
        r10.setResponseCode(5);
        r10.setDebugMessage("Product type can't be empty.");
        f23731e = r10.build();
        BillingResult.Builder r11 = BillingResult.newBuilder();
        r11.setResponseCode(-2);
        r11.setDebugMessage("Client does not support extra params.");
        f23732f = r11.build();
        BillingResult.Builder r12 = BillingResult.newBuilder();
        r12.setResponseCode(5);
        r12.setDebugMessage("Invalid purchase token.");
        f23733g = r12.build();
        BillingResult.Builder r13 = BillingResult.newBuilder();
        r13.setResponseCode(6);
        r13.setDebugMessage("An internal error occurred.");
        f23734h = r13.build();
        BillingResult.Builder r14 = BillingResult.newBuilder();
        r14.setResponseCode(5);
        r14.setDebugMessage("SKU can't be null.");
        r14.build();
        BillingResult.Builder r15 = BillingResult.newBuilder();
        r15.setResponseCode(0);
        f23735i = r15.build();
        BillingResult.Builder r16 = BillingResult.newBuilder();
        r16.setResponseCode(-1);
        r16.setDebugMessage("Service connection is disconnected.");
        f23736j = r16.build();
        BillingResult.Builder r17 = BillingResult.newBuilder();
        r17.setResponseCode(2);
        r17.setDebugMessage("Timeout communicating with service.");
        f23737k = r17.build();
        BillingResult.Builder r18 = BillingResult.newBuilder();
        r18.setResponseCode(-2);
        r18.setDebugMessage("Client does not support subscriptions.");
        f23738l = r18.build();
        BillingResult.Builder r19 = BillingResult.newBuilder();
        r19.setResponseCode(-2);
        r19.setDebugMessage("Client does not support subscriptions update.");
        f23739m = r19.build();
        BillingResult.Builder r20 = BillingResult.newBuilder();
        r20.setResponseCode(-2);
        r20.setDebugMessage("Client does not support get purchase history.");
        r20.build();
        BillingResult.Builder r21 = BillingResult.newBuilder();
        r21.setResponseCode(-2);
        r21.setDebugMessage("Client does not support price change confirmation.");
        f23740n = r21.build();
        BillingResult.Builder r22 = BillingResult.newBuilder();
        r22.setResponseCode(-2);
        r22.setDebugMessage("Play Store version installed does not support cross selling products.");
        f23741o = r22.build();
        BillingResult.Builder r23 = BillingResult.newBuilder();
        r23.setResponseCode(-2);
        r23.setDebugMessage("Client does not support multi-item purchases.");
        f23742p = r23.build();
        BillingResult.Builder r24 = BillingResult.newBuilder();
        r24.setResponseCode(-2);
        r24.setDebugMessage("Client does not support offer_id_token.");
        f23743q = r24.build();
        BillingResult.Builder r25 = BillingResult.newBuilder();
        r25.setResponseCode(-2);
        r25.setDebugMessage("Play Store version installed does not support gift code purchase.");
        f23744r = r25.build();
        BillingResult.Builder r26 = BillingResult.newBuilder();
        r26.setResponseCode(-2);
        r26.setDebugMessage("Client does not support ProductDetails.");
        f23745s = r26.build();
        BillingResult.Builder r27 = BillingResult.newBuilder();
        r27.setResponseCode(-2);
        r27.setDebugMessage("Client does not support launching subscription management action flow.");
        r27.build();
        BillingResult.Builder r28 = BillingResult.newBuilder();
        r28.setResponseCode(-2);
        r28.setDebugMessage("Client does not support in-app messages.");
        f23746t = r28.build();
        BillingResult.Builder r29 = BillingResult.newBuilder();
        r29.setResponseCode(-2);
        r29.setDebugMessage("Client does not support user choice billing.");
        r29.build();
        BillingResult.Builder r30 = BillingResult.newBuilder();
        r30.setResponseCode(-2);
        r30.setDebugMessage("Play Store version installed does not support external offer.");
        f23747u = r30.build();
        BillingResult.Builder r31 = BillingResult.newBuilder();
        r31.setResponseCode(-2);
        r31.setDebugMessage("Play Store version installed does not support multi-item purchases with season pass in one cart.");
        f23748v = r31.build();
        BillingResult.Builder r32 = BillingResult.newBuilder();
        r32.setResponseCode(-2);
        r32.setDebugMessage("Play Store version installed does not support querying AutoPay plan purchase.");
        f23749w = r32.build();
        BillingResult.Builder r33 = BillingResult.newBuilder();
        r33.setResponseCode(-2);
        r33.setDebugMessage("Play Store version installed does not support including suspended subscriptions.");
        f23750x = r33.build();
        BillingResult.Builder r34 = BillingResult.newBuilder();
        r34.setResponseCode(5);
        r34.setDebugMessage("Unknown feature");
        f23751y = r34.build();
        BillingResult.Builder r35 = BillingResult.newBuilder();
        r35.setResponseCode(-2);
        r35.setDebugMessage("Play Store version installed does not support get billing config.");
        f23752z = r35.build();
        BillingResult.Builder r36 = BillingResult.newBuilder();
        r36.setResponseCode(-2);
        r36.setDebugMessage("Query product details with serialized docid is not supported.");
        A = r36.build();
        BillingResult.Builder r37 = BillingResult.newBuilder();
        r37.setResponseCode(-2);
        r37.setDebugMessage("Play Store version installed does not support launching external offer flow.");
        r37.build();
        BillingResult.Builder r38 = BillingResult.newBuilder();
        r38.setResponseCode(4);
        r38.setDebugMessage("Item is unavailable for purchase.");
        B = r38.build();
        BillingResult.Builder r39 = BillingResult.newBuilder();
        r39.setResponseCode(-2);
        r39.setDebugMessage("Query product details with developer specified account is not supported.");
        C = r39.build();
        BillingResult.Builder r40 = BillingResult.newBuilder();
        r40.setResponseCode(-2);
        r40.setDebugMessage("Play Store version installed does not support alternative billing only.");
        D = r40.build();
        BillingResult.Builder r41 = BillingResult.newBuilder();
        r41.setResponseCode(5);
        r41.setDebugMessage("To use this API you must specify a PurchasesUpdateListener when initializing a BillingClient.");
        E = r41.build();
        BillingResult.Builder r42 = BillingResult.newBuilder();
        r42.setResponseCode(6);
        r42.setDebugMessage("An error occurred while retrieving billing override.");
        F = r42.build();
        BillingResult.Builder r43 = BillingResult.newBuilder();
        r43.setResponseCode(-2);
        r43.setDebugMessage("Play Store version installed does not support the provided billing program.");
        G = r43.build();
        BillingResult.Builder r44 = BillingResult.newBuilder();
        r44.setResponseCode(-2);
        r44.setDebugMessage("Play Store version installed does not support launching external links.");
        H = r44.build();
        BillingResult.Builder r45 = BillingResult.newBuilder();
        r45.setResponseCode(5);
        r45.setDebugMessage("A DeveloperProvidedBillingListener must be provided when initializing the BillingClient in order to use multiple payment options for this billing program.");
        I = r45.build();
        BillingResult.Builder r46 = BillingResult.newBuilder();
        r46.setResponseCode(5);
        r46.setDebugMessage("A listener must be provided calling this method.");
        r46.build();
        BillingResult.Builder r47 = BillingResult.newBuilder();
        r47.setResponseCode(-2);
        r47.setDebugMessage("Play Store version installed does not support show billing program information dialog.");
        J = r47.build();
        BillingResult.Builder r48 = BillingResult.newBuilder();
        r48.setResponseCode(-2);
        r48.setDebugMessage("Play Store version installed does not support get billing choice info.");
        K = r48.build();
    }

    static BillingResult a(int r3, String r4) {
        BillingResult.Builder r5 = BillingResult.newBuilder();
        r5.setResponseCode(r3);
        r5.setDebugMessage(r4);
        return r5.build();
    }
}
