package com.unity3d.services.core.device;

/* JADX INFO: loaded from: classes6.dex */
public final enum StorageEvent extends Enum<StorageEvent> {
    private static final /* synthetic */ StorageEvent[] $VALUES = null;
    public static final StorageEvent CLEAR = null;
    public static final StorageEvent DELETE = null;
    public static final StorageEvent INIT = null;
    public static final StorageEvent READ = null;
    public static final StorageEvent SET = null;
    public static final StorageEvent WRITE = null;

    private static /* synthetic */ StorageEvent[] $values() {
        return new StorageEvent[]{SET, DELETE, CLEAR, WRITE, READ, INIT};
    }

    static {
        SET = new StorageEvent("SET", 0);
        DELETE = new StorageEvent("DELETE", 1);
        CLEAR = new StorageEvent("CLEAR", 2);
        WRITE = new StorageEvent("WRITE", 3);
        READ = new StorageEvent("READ", 4);
        INIT = new StorageEvent("INIT", 5);
        $VALUES = $values();
    }

    private StorageEvent(String r3, int r4) {
        super(r3, r4);
    }

    public static StorageEvent valueOf(String r3) {
        return (StorageEvent) Enum.valueOf(StorageEvent.class, r3);
    }

    public static StorageEvent[] values() {
        return (StorageEvent[]) $VALUES.clone();
    }
}
