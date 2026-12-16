package com.android.billingclient.api;

import android.content.Context;
import android.content.IntentFilter;

/* JADX INFO: loaded from: classes2.dex */
final class zzz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f23784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PurchasesUpdatedListener f23785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final UserChoiceBillingListener f23786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final DeveloperProvidedBillingListener f23787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final zzdd f23788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final zzy f23789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final zzy f23790g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f23791h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.google.android.gms.internal.play_billing.zzcf f23792i;

    zzz(Context r3, PurchasesUpdatedListener r4, zzdu r5, UserChoiceBillingListener r6, DeveloperProvidedBillingListener r7, zzdd r8) {
        this.f23792i = com.google.android.gms.internal.play_billing.zzcf.zzk();
        this.f23784a = r3;
        this.f23785b = r4;
        this.f23786c = r6;
        this.f23787d = r7;
        this.f23788e = r8;
        this.f23789f = new zzy(this, true);
        this.f23790g = new zzy(this, false);
    }

    static /* bridge */ /* synthetic */ zzdd a(zzz r3) {
        return r3.f23788e;
    }

    static /* bridge */ /* synthetic */ DeveloperProvidedBillingListener b(zzz r3) {
        return r3.f23787d;
    }

    static /* bridge */ /* synthetic */ PurchasesUpdatedListener d(zzz r3) {
        return r3.f23785b;
    }

    static /* bridge */ /* synthetic */ UserChoiceBillingListener f(zzz r3) {
        return r3.f23786c;
    }

    static /* bridge */ /* synthetic */ com.google.android.gms.internal.play_billing.zzcf g(zzz r3) {
        return r3.f23792i;
    }

    final DeveloperProvidedBillingListener c() {
        return this.f23787d;
    }

    final PurchasesUpdatedListener e() {
        return this.f23785b;
    }

    final void h() {
        zzy r3 = this.f23789f;
        Context r4 = this.f23784a;
        r3.c(r4);
        this.f23790g.c(r4);
    }

    final void i(boolean r4) {
        IntentFilter r3 = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
        IntentFilter r5 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        r5.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
        this.f23791h = r4;
        zzy r6 = this.f23790g;
        Context r7 = this.f23784a;
        r6.a(r7, r5);
        if (this.f23791h == false) goto L6;
        this.f23789f.b(r7, r3, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST");
        return;
    L6:
        this.f23789f.a(r7, r3);
    }

    final void j(com.google.android.gms.internal.play_billing.zzcf r3) {
        this.f23792i = r3;
    }
}
