package com.facebook.ads.redexgen.X;

import com.facebook.video.heroplayer.exocustom.GlobalSystemVolumeHolder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class Xj {
    public static InterfaceC05620n<Boolean> A00;
    public static final Xj A01 = null;
    public static final List<GlobalSystemVolumeHolder.SystemVolumeMuteListener> A02 = null;

    static {
        A01 = new Xj();
        A02 = new ArrayList();
        A00 = C3f.A00;
    }

    public Xj() {
    }

    public final synchronized boolean A00() {
        monitor-enter(this);
        boolean r3 = A00.AB0().booleanValue();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }
}
