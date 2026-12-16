package com.bytedance.adsdk.ugeno.qgq;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class xi extends Handler {
    private final WeakReference<qam> qam;

    public interface qam {
        void qam(Message r3);
    }

    public xi(Looper r3, qam r4) {
        super(r3);
        this.qam = new WeakReference(r4);
    }

    @Override // android.os.Handler
    public void handleMessage(Message r3) {
        qam r4 = this.qam.get();
        if (r4 == null) goto L7;
        if (r3 == null) goto L8;
        r4.qam(r3);
        return;
    L8:
        return;
    }
}
