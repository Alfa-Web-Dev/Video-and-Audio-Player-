package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class TD implements ML {
    public Message A00;
    public TC A01;

    public TD() {
    }

    public /* synthetic */ TD(C1090Mq r3) {
        this();
    }

    private void A00() {
        this.A00 = null;
        this.A01 = null;
        TC.A02(this);
    }

    public final TD A01(Message r3, TC r4) {
        this.A00 = r3;
        this.A01 = r4;
        return this;
    }

    public final void A02() {
        ((Message) AbstractC1062Ln.A01(this.A00)).sendToTarget();
        A00();
    }

    public final boolean A03(Handler r3) {
        boolean success = r3.sendMessageAtFrontOfQueue((Message) AbstractC1062Ln.A01(this.A00));
        A00();
        return success;
    }
}
