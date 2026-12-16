package com.iab.omid.library.bytedance2.adsession;

/* JADX INFO: loaded from: classes5.dex */
public final enum OutputDeviceStatus extends Enum<OutputDeviceStatus> {
    private static final /* synthetic */ OutputDeviceStatus[] $VALUES = null;
    public static final OutputDeviceStatus NOT_DETECTED = null;
    public static final OutputDeviceStatus UNKNOWN = null;

    static {
        OutputDeviceStatus r3 = new OutputDeviceStatus("NOT_DETECTED", 0);
        NOT_DETECTED = r3;
        OutputDeviceStatus r4 = new OutputDeviceStatus("UNKNOWN", 1);
        UNKNOWN = r4;
        $VALUES = new OutputDeviceStatus[]{r3, r4};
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
