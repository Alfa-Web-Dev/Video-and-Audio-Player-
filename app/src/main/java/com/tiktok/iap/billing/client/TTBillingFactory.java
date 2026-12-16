package com.tiktok.iap.billing.client;

import com.tiktok.iap.billing.GPBillVersions;

/* JADX INFO: loaded from: classes6.dex */
public class TTBillingFactory {
    public TTBillingFactory() {
    }

    public static IBillingProxy createBillingProxy() {
        if (GPBillVersions.getMajorVersion() != GPBillVersions.GPBillingVer.V5_V8) goto L7;
        return new V5_V8BillingProxy();
    L7:
        return new EmptyBillingProxy();
    }
}
