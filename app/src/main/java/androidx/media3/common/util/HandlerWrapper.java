package androidx.media3.common.util;

import android.os.Looper;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface HandlerWrapper {

    public interface Message {
        HandlerWrapper getTarget();

        void sendToTarget();
    }

    Looper getLooper();

    boolean hasMessages(int r3);

    Message obtainMessage(int r3);

    Message obtainMessage(int r3, int r4, int r5);

    Message obtainMessage(int r3, int r4, int r5, @Nullable Object r6);

    Message obtainMessage(int r3, @Nullable Object r4);

    boolean post(Runnable r3);

    boolean postAtFrontOfQueue(Runnable r3);

    boolean postDelayed(Runnable r3, long r4);

    void removeCallbacks(Runnable r3);

    void removeCallbacksAndMessages(@Nullable Object r3);

    void removeMessages(int r3);

    boolean sendEmptyMessage(int r3);

    boolean sendEmptyMessageAtTime(int r3, long r4);

    boolean sendEmptyMessageDelayed(int r3, int r4);

    boolean sendMessageAtFrontOfQueue(Message r3);
}
