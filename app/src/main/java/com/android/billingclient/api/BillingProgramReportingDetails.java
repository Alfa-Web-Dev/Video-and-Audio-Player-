package com.android.billingclient.api;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
@zzf
public final class BillingProgramReportingDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23488b;

    BillingProgramReportingDetails(String r3, int r4) {
        this.f23487a = r3;
        this.f23488b = r4;
    }

    public int getBillingProgram() {
        return this.f23488b;
    }

    @NonNull
    public String getExternalTransactionToken() {
        return this.f23487a;
    }
}
