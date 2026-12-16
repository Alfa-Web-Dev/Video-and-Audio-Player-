package com.tiktok.iap.billing.model;

import com.android.billingclient.api.BillingClient;

/* JADX INFO: loaded from: classes6.dex */
public final enum TTProductType extends Enum<TTProductType> {
    private static final /* synthetic */ TTProductType[] $VALUES = null;
    public static final TTProductType IN_APP = null;
    public static final TTProductType SUBS = null;
    private String type;

    static {
        TTProductType r3 = new TTProductType("IN_APP", 0, BillingClient.ProductType.INAPP);
        IN_APP = r3;
        TTProductType r4 = new TTProductType("SUBS", 1, BillingClient.ProductType.SUBS);
        SUBS = r4;
        $VALUES = new TTProductType[]{r3, r4};
    }

    private TTProductType(String r3, int r4, String r5) {
        super(r3, r4);
        this.type = r5;
    }

    public static TTProductType valueOf(String r3) {
        return (TTProductType) Enum.valueOf(TTProductType.class, r3);
    }

    public static TTProductType[] values() {
        return (TTProductType[]) $VALUES.clone();
    }

    public String getType() {
        return this.type;
    }

    @Override // java.lang.Enum
    public String toString() {
        return String.valueOf(this.type);
    }
}
