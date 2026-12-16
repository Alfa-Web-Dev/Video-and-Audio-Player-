package org.jaudiotagger.audio.wav;

/* JADX INFO: loaded from: classes7.dex */
public final enum WavSaveOrder extends Enum<WavSaveOrder> {
    private static final /* synthetic */ WavSaveOrder[] $VALUES = null;
    public static final WavSaveOrder ID3_THEN_INFO = null;
    public static final WavSaveOrder INFO_THEN_ID3 = null;

    static {
        WavSaveOrder r3 = new WavSaveOrder("INFO_THEN_ID3", 0);
        INFO_THEN_ID3 = r3;
        WavSaveOrder r4 = new WavSaveOrder("ID3_THEN_INFO", 1);
        ID3_THEN_INFO = r4;
        $VALUES = new WavSaveOrder[]{r3, r4};
    }

    private WavSaveOrder(String r3, int r4) {
        super(r3, r4);
    }

    public static WavSaveOrder valueOf(String r3) {
        return (WavSaveOrder) Enum.valueOf(WavSaveOrder.class, r3);
    }

    public static WavSaveOrder[] values() {
        return (WavSaveOrder[]) $VALUES.clone();
    }
}
