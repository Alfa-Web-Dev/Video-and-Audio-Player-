package com.mbridge.msdk.dycreator.bus;

/* JADX INFO: loaded from: classes5.dex */
public final class NoSubscriberEvent {
    public final EventBus eventBus;
    public final Object originalEvent;

    public NoSubscriberEvent(EventBus r3, Object r4) {
        this.eventBus = r3;
        this.originalEvent = r4;
    }
}
