package androidx.media3.effect;

import androidx.media3.effect.Frame;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
interface FrameConsumer<I extends Frame> {
    void clearOnCapacityAvailableCallback();

    boolean queueFrame(I r3);

    void setOnCapacityAvailableCallback(Executor r3, Runnable r4);
}
