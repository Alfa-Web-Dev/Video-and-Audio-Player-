package com.android.billingclient.api;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@zzc
@KeepForSdk
public final class AlternativeBillingOnlyReportingDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23406a;

    AlternativeBillingOnlyReportingDetails(String r3) {
        this.f23406a = new JSONObject(r3).optString("externalTransactionToken");
    }

    @NonNull
    public String getExternalTransactionToken() {
        return this.f23406a;
    }
}
