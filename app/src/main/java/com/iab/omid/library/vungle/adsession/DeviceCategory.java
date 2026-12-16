package com.iab.omid.library.vungle.adsession;

/* JADX INFO: loaded from: classes5.dex */
public final enum DeviceCategory extends Enum<DeviceCategory> {
    private static final /* synthetic */ DeviceCategory[] $VALUES = null;
    public static final DeviceCategory CTV = null;
    public static final DeviceCategory MOBILE = null;
    public static final DeviceCategory OTHER = null;
    private final String deviceCategory;

    private static /* synthetic */ DeviceCategory[] $values() {
        return new DeviceCategory[]{CTV, MOBILE, OTHER};
    }

    static {
        CTV = new DeviceCategory("CTV", 0, "ctv");
        MOBILE = new DeviceCategory("MOBILE", 1, "mobile");
        OTHER = new DeviceCategory("OTHER", 2, "other");
        $VALUES = $values();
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
