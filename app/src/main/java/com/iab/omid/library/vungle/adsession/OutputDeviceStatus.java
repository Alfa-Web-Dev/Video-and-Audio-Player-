package com.iab.omid.library.vungle.adsession;

/* JADX INFO: loaded from: classes5.dex */
public final enum OutputDeviceStatus extends Enum<OutputDeviceStatus> {
    private static final /* synthetic */ OutputDeviceStatus[] $VALUES = null;
    public static final OutputDeviceStatus NOT_DETECTED = null;
    public static final OutputDeviceStatus UNKNOWN = null;

    private static /* synthetic */ OutputDeviceStatus[] $values() {
        return new OutputDeviceStatus[]{NOT_DETECTED, UNKNOWN};
    }

    static {
        NOT_DETECTED = new OutputDeviceStatus("NOT_DETECTED", 0);
        UNKNOWN = new OutputDeviceStatus("UNKNOWN", 1);
        $VALUES = $values();
    }

    private OutputDeviceStatus(String r3, int r4) {
        super(r3, r4);
    }

    public static OutputDeviceStatus valueOf(String r3) {
        return (OutputDeviceStatus) Enum.valueOf(OutputDeviceStatus.class, r3);
    }

    public static OutputDeviceStatus[] values() {
        return (OutputDeviceStatus[]) $VALUES.clone();
    }
}
