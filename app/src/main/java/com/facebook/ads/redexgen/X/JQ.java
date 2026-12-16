package com.facebook.ads.redexgen.X;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.os.IBinder;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.ICustomTabsService;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class JQ {
    public final PendingIntent A00;
    public final ComponentName A01;
    public final ICustomTabsCallback A02;
    public final ICustomTabsService A03;
    public final Object A04;

    public JQ(ICustomTabsService r3, ICustomTabsCallback r4, ComponentName r5, PendingIntent r6) {
        this.A04 = new Object();
        this.A03 = r3;
        this.A02 = r4;
        this.A01 = r5;
        this.A00 = r6;
    }

    public final PendingIntent A00() {
        return this.A00;
    }

    public final ComponentName A01() {
        return this.A01;
    }

    public final IBinder A02() {
        return this.A02.asBinder();
    }
}
