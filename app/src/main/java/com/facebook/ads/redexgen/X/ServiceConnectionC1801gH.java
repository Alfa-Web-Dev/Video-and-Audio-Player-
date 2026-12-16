package com.facebook.ads.redexgen.X;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Messenger;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ServiceConnectionC1801gH implements ServiceConnection {
    public final /* synthetic */ HandlerC1802gI A00;

    public ServiceConnectionC1801gH(HandlerC1802gI r3) {
        this.A00 = r3;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName r3, IBinder r4) {
        HandlerC1802gI.A03(this.A00).removeCallbacks(HandlerC1802gI.A08(this.A00));
        HandlerC1802gI.A03(this.A00).removeCallbacks(HandlerC1802gI.A09(this.A00));
        HandlerC1802gI.A02(this.A00, 0);
        HandlerC1802gI.A05(this.A00, new Messenger(r4));
        if (AbstractC2208my.A0F(HandlerC1802gI.A07(this.A00)) == false) goto L6;
        HandlerC1802gI.A0D(this.A00, HandlerC1802gI.A04(this.A00));
        return;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName r3) {
        this.A00.A0J();
        HandlerC1802gI.A0H(this.A00, AbstractC2208my.A0D(HandlerC1802gI.A07(this.A00)));
    }
}
