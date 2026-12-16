package com.android.billingclient.api;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class AccountIdentifiers {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f23403b;

    AccountIdentifiers(String r3, String r4) {
        this.f23402a = r3;
        this.f23403b = r4;
    }

    @Nullable
    public String getObfuscatedAccountId() {
        return this.f23402a;
    }

    @Nullable
    public String getObfuscatedProfileId() {
        return this.f23403b;
    }
}
