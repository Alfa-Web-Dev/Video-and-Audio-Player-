package com.facebook.ads.redexgen.X;

import com.facebook.ads.androidx.media3.exoplayer.drm.DrmSessionEventListener;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1207Rp {
    public final int A00;
    public final C1194Rc A01;
    public final CopyOnWriteArrayList<DrmSessionEventListener.EventDispatcher.ListenerAndHandler> A02;

    public C1207Rp() {
        this(new CopyOnWriteArrayList(), 0, null);
    }

    public C1207Rp(CopyOnWriteArrayList<DrmSessionEventListener.EventDispatcher.ListenerAndHandler> listenerAndHandlers, int r3, C1194Rc r4) {
        this.A02 = listenerAndHandlers;
        this.A00 = r3;
        this.A01 = r4;
    }

    public final C1207Rp A00(int r3, C1194Rc r4) {
        return new C1207Rp(this.A02, r3, r4);
    }
}
