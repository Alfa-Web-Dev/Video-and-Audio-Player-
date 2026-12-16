package androidx.media3.exoplayer.drm;

import android.os.Handler;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.MediaSource;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface DrmSessionEventListener {

    public static class EventDispatcher {
        private final CopyOnWriteArrayList<ListenerAndHandler> listenerAndHandlers;

        @Nullable
        public final MediaSource.MediaPeriodId mediaPeriodId;
        public final int windowIndex;

        private static final class ListenerAndHandler {
            public Handler handler;
            public DrmSessionEventListener listener;

            public ListenerAndHandler(Handler r3, DrmSessionEventListener r4) {
                this.handler = r3;
                this.listener = r4;
            }
        }

        public EventDispatcher() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        public static /* synthetic */ void a(EventDispatcher r3, DrmSessionEventListener r4) {
            r4.onDrmKeysRestored(r3.windowIndex, r3.mediaPeriodId);
        }

        public static /* synthetic */ void b(EventDispatcher r3, DrmSessionEventListener r4) {
            r4.onDrmSessionReleased(r3.windowIndex, r3.mediaPeriodId);
        }

        public static /* synthetic */ void c(EventDispatcher r3, DrmSessionEventListener r4, int r5) {
            r4.onDrmSessionAcquired(r3.windowIndex, r3.mediaPeriodId, r5);
        }

        public static /* synthetic */ void d(EventDispatcher r3, DrmSessionEventListener r4, Exception r5) {
            r4.onDrmSessionManagerError(r3.windowIndex, r3.mediaPeriodId, r5);
        }

        public static /* synthetic */ void e(EventDispatcher r3, DrmSessionEventListener r4) {
            r4.onDrmKeysRemoved(r3.windowIndex, r3.mediaPeriodId);
        }

        public static /* synthetic */ void f(EventDispatcher r3, DrmSessionEventListener r4, KeyRequestInfo r5) {
            r4.onDrmKeysLoaded(r3.windowIndex, r3.mediaPeriodId);
            r4.onDrmKeysLoaded(r3.windowIndex, r3.mediaPeriodId, r5);
        }

        public void addEventListener(Handler r3, DrmSessionEventListener r4) {
            Preconditions.t(r3);
            Preconditions.t(r4);
            this.listenerAndHandlers.add(new ListenerAndHandler(r3, r4));
        }

        public void drmKeysLoaded(final KeyRequestInfo r5) {
            Iterator<ListenerAndHandler> r3 = this.listenerAndHandlers.iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            ListenerAndHandler r4 = r3.next();
            final DrmSessionEventListener r6 = r4.listener;
            Util.postOrRun(r4.handler, new l(this, r6, r5));
            goto L4
        }

        public void drmKeysRemoved() {
            Iterator<ListenerAndHandler> r3 = this.listenerAndHandlers.iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            ListenerAndHandler r4 = r3.next();
            final DrmSessionEventListener r5 = r4.listener;
            Util.postOrRun(r4.handler, new j(this, r5));
            goto L4
        }

        public void drmKeysRestored() {
            Iterator<ListenerAndHandler> r3 = this.listenerAndHandlers.iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            ListenerAndHandler r4 = r3.next();
            final DrmSessionEventListener r5 = r4.listener;
            Util.postOrRun(r4.handler, new k(this, r5));
            goto L4
        }

        public void drmSessionAcquired(final int r5) {
            Iterator<ListenerAndHandler> r3 = this.listenerAndHandlers.iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            ListenerAndHandler r4 = r3.next();
            final DrmSessionEventListener r6 = r4.listener;
            Util.postOrRun(r4.handler, new m(this, r6, r5));
            goto L4
        }

        public void drmSessionManagerError(final Exception r5) {
            Iterator<ListenerAndHandler> r3 = this.listenerAndHandlers.iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            ListenerAndHandler r4 = r3.next();
            final DrmSessionEventListener r6 = r4.listener;
            Util.postOrRun(r4.handler, new i(this, r6, r5));
            goto L4
        }

        public void drmSessionReleased() {
            Iterator<ListenerAndHandler> r3 = this.listenerAndHandlers.iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            ListenerAndHandler r4 = r3.next();
            final DrmSessionEventListener r5 = r4.listener;
            Util.postOrRun(r4.handler, new n(this, r5));
            goto L4
        }

        public void removeEventListener(DrmSessionEventListener r4) {
            Iterator<ListenerAndHandler> r3 = this.listenerAndHandlers.iterator();
        L4:
            if (r3.hasNext() == false) goto L8;
            ListenerAndHandler r5 = r3.next();
            if (r5.listener != r4) goto L4;
            this.listenerAndHandlers.remove(r5);
            goto L4
        }

        @CheckResult
        public EventDispatcher withParameters(int r3, @Nullable MediaSource.MediaPeriodId r4) {
            return new EventDispatcher(this.listenerAndHandlers, r3, r4);
        }

        private EventDispatcher(CopyOnWriteArrayList<ListenerAndHandler> r3, int r4, @Nullable MediaSource.MediaPeriodId r5) {
            this.listenerAndHandlers = r3;
            this.windowIndex = r4;
            this.mediaPeriodId = r5;
        }
    }

    @Deprecated
    default void onDrmKeysLoaded(int r3, @Nullable MediaSource.MediaPeriodId r4) {
    }

    default void onDrmKeysRemoved(int r3, @Nullable MediaSource.MediaPeriodId r4) {
    }

    default void onDrmKeysRestored(int r3, @Nullable MediaSource.MediaPeriodId r4) {
    }

    default void onDrmSessionAcquired(int r3, @Nullable MediaSource.MediaPeriodId r4, int r5) {
    }

    default void onDrmSessionManagerError(int r3, @Nullable MediaSource.MediaPeriodId r4, Exception r5) {
    }

    default void onDrmSessionReleased(int r3, @Nullable MediaSource.MediaPeriodId r4) {
    }

    default void onDrmKeysLoaded(int r3, @Nullable MediaSource.MediaPeriodId r4, KeyRequestInfo r5) {
    }
}
