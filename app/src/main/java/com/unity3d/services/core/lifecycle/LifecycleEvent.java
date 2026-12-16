package com.unity3d.services.core.lifecycle;

/* JADX INFO: loaded from: classes6.dex */
public final enum LifecycleEvent extends Enum<LifecycleEvent> {
    private static final /* synthetic */ LifecycleEvent[] $VALUES = null;
    public static final LifecycleEvent CREATED = null;
    public static final LifecycleEvent DESTROYED = null;
    public static final LifecycleEvent PAUSED = null;
    public static final LifecycleEvent RESUMED = null;
    public static final LifecycleEvent SAVE_INSTANCE_STATE = null;
    public static final LifecycleEvent STARTED = null;
    public static final LifecycleEvent STOPPED = null;

    private static /* synthetic */ LifecycleEvent[] $values() {
        return new LifecycleEvent[]{CREATED, STARTED, RESUMED, PAUSED, STOPPED, SAVE_INSTANCE_STATE, DESTROYED};
    }

    static {
        CREATED = new LifecycleEvent("CREATED", 0);
        STARTED = new LifecycleEvent("STARTED", 1);
        RESUMED = new LifecycleEvent("RESUMED", 2);
        PAUSED = new LifecycleEvent("PAUSED", 3);
        STOPPED = new LifecycleEvent("STOPPED", 4);
        SAVE_INSTANCE_STATE = new LifecycleEvent("SAVE_INSTANCE_STATE", 5);
        DESTROYED = new LifecycleEvent("DESTROYED", 6);
        $VALUES = $values();
    }

    private LifecycleEvent(String r3, int r4) {
        super(r3, r4);
    }

    public static LifecycleEvent valueOf(String r3) {
        return (LifecycleEvent) Enum.valueOf(LifecycleEvent.class, r3);
    }

    public static LifecycleEvent[] values() {
        return (LifecycleEvent[]) $VALUES.clone();
    }
}
