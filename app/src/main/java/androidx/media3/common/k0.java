package androidx.media3.common;

import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k0 implements ListenerSet.Event {
    public /* synthetic */ k0() {
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object r3) {
        ((Player.Listener) r3).onRenderedFirstFrame();
    }
}
