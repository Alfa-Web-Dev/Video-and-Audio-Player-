package org.jaudiotagger.audio.wav;

/* JADX INFO: loaded from: classes7.dex */
public final enum WavSaveOptions extends Enum<WavSaveOptions> {
    private static final /* synthetic */ WavSaveOptions[] $VALUES = null;
    public static final WavSaveOptions SAVE_ACTIVE = null;
    public static final WavSaveOptions SAVE_BOTH = null;
    public static final WavSaveOptions SAVE_BOTH_AND_SYNC = null;
    public static final WavSaveOptions SAVE_EXISTING_AND_ACTIVE = null;
    public static final WavSaveOptions SAVE_EXISTING_AND_ACTIVE_AND_SYNC = null;

    static {
        WavSaveOptions r3 = new WavSaveOptions("SAVE_EXISTING_AND_ACTIVE", 0);
        SAVE_EXISTING_AND_ACTIVE = r3;
        WavSaveOptions r4 = new WavSaveOptions("SAVE_ACTIVE", 1);
        SAVE_ACTIVE = r4;
        WavSaveOptions r5 = new WavSaveOptions("SAVE_BOTH", 2);
        SAVE_BOTH = r5;
        WavSaveOptions r6 = new WavSaveOptions("SAVE_EXISTING_AND_ACTIVE_AND_SYNC", 3);
        SAVE_EXISTING_AND_ACTIVE_AND_SYNC = r6;
        WavSaveOptions r7 = new WavSaveOptions("SAVE_BOTH_AND_SYNC", 4);
        SAVE_BOTH_AND_SYNC = r7;
        $VALUES = new WavSaveOptions[]{r3, r4, r5, r6, r7};
    }

    private WavSaveOptions(String r3, int r4) {
        super(r3, r4);
    }

    public static WavSaveOptions valueOf(String r3) {
        return (WavSaveOptions) Enum.valueOf(WavSaveOptions.class, r3);
    }

    public static WavSaveOptions[] values() {
        return (WavSaveOptions[]) $VALUES.clone();
    }
}
