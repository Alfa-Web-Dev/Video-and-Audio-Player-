package com.facebook.ads.redexgen.X;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class UI extends ConnectivityManager.NetworkCallback {
    public boolean A00;
    public boolean A01;
    public final /* synthetic */ UJ A02;

    public UI(UJ r3) {
        this.A02 = r3;
    }

    public /* synthetic */ UI(UJ r3, UD r4) {
        this(r3);
    }

    private void A00() {
        UJ.A00(this.A02).post(new UG(this));
    }

    private void A01() {
        UJ.A00(this.A02).post(new UH(this));
    }

    public final /* synthetic */ void A02() {
        if (UJ.A01(this.A02) == null) goto L6;
        UJ.A07(this.A02);
        return;
    }

    public final /* synthetic */ void A03() {
        if (UJ.A01(this.A02) == null) goto L6;
        UJ.A08(this.A02);
        return;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network r3) {
        A00();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onBlockedStatusChanged(Network r3, boolean r4) {
        if (r4 == true) goto L5;
        A01();
        return;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network r3, NetworkCapabilities r4) {
        boolean r5 = r4.hasCapability(16);
        boolean networkValidated = this.A01;
        if (networkValidated == false) goto L6;
        boolean networkValidated2 = this.A00;
        if (networkValidated2 != r5) goto L6;
        if (r5 == false) goto L10;
        A01();
        return;
    L10:
        return;
    L6:
        this.A01 = true;
        this.A00 = r5;
        A00();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network r3) {
        A00();
    }
}
