package com.bytedance.sdk.component.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class xb extends Handler {
    protected WeakReference<qam> qam;

    public interface qam {
        void qam(Message r3);
    }

    public xb(qam r3) {
        if (r3 == null) goto L6;
        this.qam = new WeakReference(r3);
        return;
    }

    @Override // android.os.Handler
    public void handleMessage(Message r3) {
        WeakReference<qam> r4 = this.qam;
        if (r4 == null) goto L9;
        qam r5 = r4.get();
        if (r5 == null) goto L10;
        if (r3 == null) goto L11;
        r5.qam(r3);
        return;
    L11:
        return;
    L10:
        return;
    }

    public xb(Looper r3, qam r4) {
        super(r3);
        if (r4 == null) goto L6;
        this.qam = new WeakReference(r4);
        return;
    }
}
