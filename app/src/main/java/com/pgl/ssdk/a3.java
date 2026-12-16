package com.pgl.ssdk;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public class a3 extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected WeakReference<a> f58595a;

    public interface a {
        void a(Message r3);
    }

    public a3(Looper r3, a r4) {
        super(r3);
        if (r4 == null) goto L6;
        this.f58595a = new WeakReference(r4);
        return;
    }

    @Override // android.os.Handler
    public void handleMessage(Message r3) {
        WeakReference<a> r4 = this.f58595a;
        if (r4 == null) goto L12;
        a r5 = r4.get();
        if (r5 == null) goto L10;
        if (r3 == null) goto L11;
        r5.a(r3);
        return;
    L11:
        return;
    L10:
        return;
    }
}
