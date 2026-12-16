package androidx.media3.exoplayer.audio;

import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j0 implements ListenerSet.Event {
    public /* synthetic */ j0() {
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object r3) {
        ((AudioOutput.Listener) r3).onOffloadDataRequest();
    }
}
