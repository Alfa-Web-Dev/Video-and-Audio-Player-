package com.mbridge.msdk.out;

/* JADX INFO: loaded from: classes5.dex */
public final enum ZoomOutTypeEnum extends Enum<ZoomOutTypeEnum> {
    private static final /* synthetic */ ZoomOutTypeEnum[] $VALUES = null;
    public static final ZoomOutTypeEnum BigView = null;
    public static final ZoomOutTypeEnum FloatBall = null;
    public static final ZoomOutTypeEnum MediumView = null;
    public static final ZoomOutTypeEnum SmallView = null;
    private int index;

    private static /* synthetic */ ZoomOutTypeEnum[] $values() {
        return new ZoomOutTypeEnum[]{FloatBall, BigView, MediumView, SmallView};
    }

    static {
        FloatBall = new ZoomOutTypeEnum("FloatBall", 0, 1);
        BigView = new ZoomOutTypeEnum("BigView", 1, 4);
        MediumView = new ZoomOutTypeEnum("MediumView", 2, 3);
        SmallView = new ZoomOutTypeEnum("SmallView", 3, 2);
        $VALUES = $values();
    }

    private ZoomOutTypeEnum(String r3, int r4, int r5) {
        super(r3, r4);
        this.index = r5;
    }

    public static ZoomOutTypeEnum valueOf(String r3) {
        return (ZoomOutTypeEnum) Enum.valueOf(ZoomOutTypeEnum.class, r3);
    }

    public static ZoomOutTypeEnum[] values() {
        return (ZoomOutTypeEnum[]) $VALUES.clone();
    }

    public int getIndex() {
        return this.index;
    }
}
