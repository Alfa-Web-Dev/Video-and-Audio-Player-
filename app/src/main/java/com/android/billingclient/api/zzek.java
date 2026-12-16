package com.android.billingclient.api;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzek {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f23778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BillingResult f23779b;

    public zzek(BillingResult r3, @Nullable List r4) {
        this.f23778a = r4;
        this.f23779b = r3;
    }

    public final BillingResult zza() {
        return this.f23779b;
    }

    @Nullable
    public final List zzb() {
        return this.f23778a;
    }
}
