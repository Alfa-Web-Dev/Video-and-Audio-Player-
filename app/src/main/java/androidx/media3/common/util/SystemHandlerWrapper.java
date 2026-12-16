package androidx.media3.common.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class SystemHandlerWrapper implements HandlerWrapper {
    private static final int MAX_POOL_SIZE = 50;

    @GuardedBy("messagePool")
    private static final List<SystemMessage> messagePool = null;
    private final Handler handler;

    /* JADX INFO: renamed from: androidx.media3.common.util.SystemHandlerWrapper$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class SystemMessage implements HandlerWrapper.Message {

        @Nullable
        private SystemHandlerWrapper handler;

        @Nullable
        private Message message;

        private SystemMessage() {
        }

        private void recycle() {
            this.message = null;
            this.handler = null;
            SystemHandlerWrapper.access$100(this);
        }

        @Override // androidx.media3.common.util.HandlerWrapper.Message
        public HandlerWrapper getTarget() {
            return (HandlerWrapper) Preconditions.t(this.handler);
        }

        public boolean sendAtFrontOfQueue(Handler r3) {
            boolean r4 = r3.sendMessageAtFrontOfQueue((Message) Preconditions.t(this.message));
            recycle();
            return r4;
        }

        @Override // androidx.media3.common.util.HandlerWrapper.Message
        public void sendToTarget() {
            ((Message) Preconditions.t(this.message)).sendToTarget();
            recycle();
        }

        @CanIgnoreReturnValue
        public SystemMessage setMessage(Message r3, SystemHandlerWrapper r4) {
            this.message = r3;
            this.handler = r4;
            return this;
        }

        /* synthetic */ SystemMessage(AnonymousClass1 r3) {
            this();
        }
    }

    static {
        messagePool = new ArrayList(50);
    }

    public SystemHandlerWrapper(Handler r3) {
        this.handler = r3;
    }

    static /* synthetic */ void access$100(SystemMessage r3) {
        recycleMessage(r3);
    }

    private static SystemMessage obtainSystemMessage() {
        List<SystemMessage> r3 = messagePool;
        monitor-enter(r3);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (r3.isEmpty() == false) goto L9;
        SystemMessage r4 = new SystemMessage(null);     // Catch: Throwable -> L7
    L10:
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L9:
        r4 = r3.remove(r3.size() - 1);     // Catch: Throwable -> L7
        goto L10
    }

    private static void recycleMessage(SystemMessage r3) {
        List<SystemMessage> r4 = messagePool;
        monitor-enter(r4);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (r4.size() >= 50) goto L9;
        r4.add(r3);     // Catch: Throwable -> L7
    L9:
        monitor-exit(r4);     // Catch: Throwable -> L7
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public Looper getLooper() {
        return this.handler.getLooper();
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public boolean hasMessages(int r3) {
        if (r3 == 0) goto L4;
        boolean r4 = true;
    L5:
        Preconditions.d(r4);
        return this.handler.hasMessages(r3);
    L4:
        r4 = false;
        goto L5
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public HandlerWrapper.Message obtainMessage(int r3) {
        return obtainSystemMessage().setMessage(this.handler.obtainMessage(r3), this);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public boolean post(Runnable r3) {
        return this.handler.post(r3);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public boolean postAtFrontOfQueue(Runnable r3) {
        return this.handler.postAtFrontOfQueue(r3);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public boolean postDelayed(Runnable r3, long r4) {
        return this.handler.postDelayed(r3, r4);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public void removeCallbacks(Runnable r3) {
        this.handler.removeCallbacks(r3);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public void removeCallbacksAndMessages(@Nullable Object r3) {
        this.handler.removeCallbacksAndMessages(r3);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public void removeMessages(int r3) {
        if (r3 == 0) goto L4;
        boolean r4 = true;
    L5:
        Preconditions.d(r4);
        this.handler.removeMessages(r3);
        return;
    L4:
        r4 = false;
        goto L5
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public boolean sendEmptyMessage(int r3) {
        return this.handler.sendEmptyMessage(r3);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public boolean sendEmptyMessageAtTime(int r3, long r4) {
        return this.handler.sendEmptyMessageAtTime(r3, r4);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public boolean sendEmptyMessageDelayed(int r4, int r5) {
        return this.handler.sendEmptyMessageDelayed(r4, r5);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public boolean sendMessageAtFrontOfQueue(HandlerWrapper.Message r3) {
        return ((SystemMessage) r3).sendAtFrontOfQueue(this.handler);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public HandlerWrapper.Message obtainMessage(int r3, @Nullable Object r4) {
        return obtainSystemMessage().setMessage(this.handler.obtainMessage(r3, r4), this);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public HandlerWrapper.Message obtainMessage(int r3, int r4, int r5) {
        return obtainSystemMessage().setMessage(this.handler.obtainMessage(r3, r4, r5), this);
    }

    @Override // androidx.media3.common.util.HandlerWrapper
    public HandlerWrapper.Message obtainMessage(int r3, int r4, int r5, @Nullable Object r6) {
        return obtainSystemMessage().setMessage(this.handler.obtainMessage(r3, r4, r5, r6), this);
    }
}
