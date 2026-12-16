package com.iab.omid.library.bytedance2.adsession;

/* JADX INFO: loaded from: classes5.dex */
public final enum DeviceCategory extends Enum<DeviceCategory> {
    private static final /* synthetic */ DeviceCategory[] $VALUES = null;
    public static final DeviceCategory CTV = null;
    public static final DeviceCategory MOBILE = null;
    public static final DeviceCategory OTHER = null;
    private final String deviceCategory;

    static {
        DeviceCategory r3 = new DeviceCategory("CTV", 0, "ctv");
        CTV = r3;
        DeviceCategory r4 = new DeviceCategory("MOBILE", 1, "mobile");
        MOBILE = r4;
        DeviceCategory r5 = new DeviceCategory("OTHER", 2, "other");
        OTHER = r5;
        $VALUES = new DeviceCategory[]{r3, r4, r5};
    }

    private DeviceCategory(String r3, int r4, String r5) {
        super(r3, r4);
        this.deviceCategory = r5;
    }

    public static DeviceCategory valueOf(String r3) {
        return (DeviceCategory) Enum.valueOf(DeviceCategory.class, r3);
    }

    public static DeviceCategory[] values() {
        return (DeviceCategory[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.deviceCategory;
    }
}
