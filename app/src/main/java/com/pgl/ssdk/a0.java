package com.pgl.ssdk;

import android.os.HandlerThread;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public class a0 extends a3 implements a1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HandlerThread f58592b;

    a0(HandlerThread r3, a3.a r4) {
        super(r3.getLooper(), r4);
        this.f58592b = r3;
    }

    public void a(a3.a r3) {
        this.f58595a = new WeakReference(r3);
    }

    public void a(String r3) {
        HandlerThread r4 = this.f58592b;
        if (r4 == null) goto L6;
        r4.setName(r3);
        return;
    }
}
