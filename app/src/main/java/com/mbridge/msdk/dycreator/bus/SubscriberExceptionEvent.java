package com.mbridge.msdk.dycreator.bus;

/* JADX INFO: loaded from: classes5.dex */
public final class SubscriberExceptionEvent {
    public final Object causingEvent;
    public final Object causingSubscriber;
    public final EventBus eventBus;
    public final Throwable throwable;

    public SubscriberExceptionEvent(EventBus r3, Throwable r4, Object r5, Object r6) {
        this.eventBus = r3;
        this.throwable = r4;
        this.causingEvent = r5;
        this.causingSubscriber = r6;
    }
}
