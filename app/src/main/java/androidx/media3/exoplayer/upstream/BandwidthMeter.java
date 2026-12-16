package androidx.media3.exoplayer.upstream;

import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.TransferListener;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface BandwidthMeter {

    public interface EventListener {

        public static final class EventDispatcher {
            private final CopyOnWriteArrayList<HandlerAndListener> listeners;

            private static final class HandlerAndListener {
                private final Handler handler;
                private final EventListener listener;
                private boolean released;

                public HandlerAndListener(Handler r3, EventListener r4) {
                    this.handler = r3;
                    this.listener = r4;
                }

                static /* synthetic */ EventListener access$000(HandlerAndListener r3) {
                    return r3.listener;
                }

                static /* synthetic */ boolean access$100(HandlerAndListener r3) {
                    return r3.released;
                }

                static /* synthetic */ Handler access$200(HandlerAndListener r3) {
                    return r3.handler;
                }

                public void release() {
                    this.released = true;
                }
            }

            public EventDispatcher() {
                this.listeners = new CopyOnWriteArrayList();
            }

            public static /* synthetic */ void a(HandlerAndListener r3, int r4, long r5, long r6) {
                HandlerAndListener.access$000(r3).onBandwidthSample(r4, r5, r6);
            }

            public void addListener(Handler r3, EventListener r4) {
                Preconditions.t(r3);
                Preconditions.t(r4);
                removeListener(r4);
                this.listeners.add(new HandlerAndListener(r3, r4));
            }

            public void bandwidthSample(int r10, long r11, long r13) {
                Iterator<HandlerAndListener> r3 = this.listeners.iterator();
            L4:
                if (r3.hasNext() == false) goto L10;
                final HandlerAndListener r4 = r3.next();
                if (HandlerAndListener.access$100(r4) == true) goto L8;
                final int r5 = r10;
                final long r6 = r11;
                final long r7 = r13;
                HandlerAndListener.access$200(r4).post(new a(r4, r5, r6, r7));
            L9:
                r10 = r5;
                r11 = r6;
                r13 = r7;
                goto L4
            L8:
                r5 = r10;
                r6 = r11;
                r7 = r13;
                goto L9
            }

            public void removeListener(EventListener r4) {
                Iterator<HandlerAndListener> r3 = this.listeners.iterator();
            L4:
                if (r3.hasNext() == false) goto L8;
                HandlerAndListener r5 = r3.next();
                if (HandlerAndListener.access$000(r5) != r4) goto L4;
                r5.release();
                this.listeners.remove(r5);
                goto L4
            }
        }

        void onBandwidthSample(int r3, long r4, long r5);
    }

    void addEventListener(Handler r3, EventListener r4);

    long getBitrateEstimate();

    default long getTimeToFirstByteEstimateUs() {
        return -9223372036854775807L;
    }

    @Nullable
    TransferListener getTransferListener();

    void removeEventListener(EventListener r3);
}
