package com.android.billingclient.api;

import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@zzl
public final class BillingConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23447a;

    private BillingConfig(String r3, String r4) {
        this.f23447a = r4;
    }

    static BillingConfig a(String r3) {
        return new BillingConfig(null, r3);
    }

    @NonNull
    public String getCountryCode() {
        return this.f23447a;
    }

    BillingConfig(String r3) {
        this.f23447a = new JSONObject(r3).optString("countryCode");
    }
}
