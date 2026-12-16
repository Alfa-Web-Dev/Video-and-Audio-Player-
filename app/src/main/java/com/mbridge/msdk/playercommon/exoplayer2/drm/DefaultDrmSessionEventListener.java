package com.mbridge.msdk.playercommon.exoplayer2.drm;

import android.os.Handler;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public interface DefaultDrmSessionEventListener {

    public static final class EventDispatcher {
        private final CopyOnWriteArrayList<HandlerAndListener> listeners;

        private static final class HandlerAndListener {
            public final Handler handler;
            public final DefaultDrmSessionEventListener listener;

            public HandlerAndListener(Handler r3, DefaultDrmSessionEventListener r4) {
                this.handler = r3;
                this.listener = r4;
            }
        }

        public EventDispatcher() {
            this.listeners = new CopyOnWriteArrayList();
        }

        public void addListener(Handler r3, DefaultDrmSessionEventListener r4) {
            if (r3 == null) goto L5;
            if (r4 == null) goto L5;
            boolean r5 = true;
        L6:
            Assertions.checkArgument(r5);
            this.listeners.add(new HandlerAndListener(r3, r4));
            return;
        L5:
            r5 = false;
            goto L6
        }

        public void drmKeysLoaded() {
            Iterator<HandlerAndListener> r3 = this.listeners.iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            HandlerAndListener r4 = r3.next();
            final DefaultDrmSessionEventListener r5 = r4.listener;
            r4.handler.post(new AnonymousClass1(this, r5));
            goto L4
        }

        public void drmKeysRemoved() {
            Iterator<HandlerAndListener> r3 = this.listeners.iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            HandlerAndListener r4 = r3.next();
            final DefaultDrmSessionEventListener r5 = r4.listener;
            r4.handler.post(new AnonymousClass4(this, r5));
            goto L4
        }

        public void drmKeysRestored() {
            Iterator<HandlerAndListener> r3 = this.listeners.iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            HandlerAndListener r4 = r3.next();
            final DefaultDrmSessionEventListener r5 = r4.listener;
            r4.handler.post(new AnonymousClass3(this, r5));
            goto L4
        }

        public void drmSessionManagerError(final Exception r5) {
            Iterator<HandlerAndListener> r3 = this.listeners.iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            HandlerAndListener r4 = r3.next();
            final DefaultDrmSessionEventListener r6 = r4.listener;
            r4.handler.post(new AnonymousClass2(this, r6, r5));
            goto L4
        }

        public void removeListener(DefaultDrmSessionEventListener r4) {
            Iterator<HandlerAndListener> r3 = this.listeners.iterator();
        L4:
            if (r3.hasNext() == false) goto L8;
            HandlerAndListener r5 = r3.next();
            if (r5.listener != r4) goto L4;
            this.listeners.remove(r5);
            goto L4
        }
    }

    void onDrmKeysLoaded();

    void onDrmKeysRemoved();

    void onDrmKeysRestored();

    void onDrmSessionManagerError(Exception r3);
}
