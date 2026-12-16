package com.android.billingclient.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@zze
public final class BillingChoiceInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f23408b;

    BillingChoiceInfo(String r3, String r4) {
        this.f23407a = r3;
        this.f23408b = r4;
    }

    @NonNull
    public String getPlayBillingChoiceImageUrl() {
        return this.f23407a;
    }

    @Nullable
    public String getPlayBillingLoyaltyInfo() {
        return this.f23408b;
    }
}
