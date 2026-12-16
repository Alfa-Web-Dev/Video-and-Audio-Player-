package com.facebook.appevents;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/facebook/appevents/FlushReason;", "", "(Ljava/lang/String;I)V", "EXPLICIT", "TIMER", "SESSION_CHANGE", "PERSISTED_EVENTS", "EVENT_THRESHOLD", "EAGER_FLUSHING_EVENT", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final enum FlushReason extends Enum<FlushReason> {
    private static final /* synthetic */ FlushReason[] $VALUES = null;
    public static final FlushReason EAGER_FLUSHING_EVENT = null;
    public static final FlushReason EVENT_THRESHOLD = null;
    public static final FlushReason EXPLICIT = null;
    public static final FlushReason PERSISTED_EVENTS = null;
    public static final FlushReason SESSION_CHANGE = null;
    public static final FlushReason TIMER = null;

    private static final /* synthetic */ FlushReason[] $values() {
        return new FlushReason[]{EXPLICIT, TIMER, SESSION_CHANGE, PERSISTED_EVENTS, EVENT_THRESHOLD, EAGER_FLUSHING_EVENT};
    }

    static {
        EXPLICIT = new FlushReason("EXPLICIT", 0);
        TIMER = new FlushReason("TIMER", 1);
        SESSION_CHANGE = new FlushReason("SESSION_CHANGE", 2);
        PERSISTED_EVENTS = new FlushReason("PERSISTED_EVENTS", 3);
        EVENT_THRESHOLD = new FlushReason("EVENT_THRESHOLD", 4);
        EAGER_FLUSHING_EVENT = new FlushReason("EAGER_FLUSHING_EVENT", 5);
        $VALUES = $values();
    }

    private FlushReason(String r3, int r4) {
        super(r3, r4);
    }

    public static FlushReason valueOf(String r3) {
        return (FlushReason) Enum.valueOf(FlushReason.class, r3);
    }

    public static FlushReason[] values() {
        return (FlushReason[]) $VALUES.clone();
    }
}
