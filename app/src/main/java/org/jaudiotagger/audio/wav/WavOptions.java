package org.jaudiotagger.audio.wav;

/* JADX INFO: loaded from: classes7.dex */
public final enum WavOptions extends Enum<WavOptions> {
    private static final /* synthetic */ WavOptions[] $VALUES = null;
    public static final WavOptions READ_ID3_ONLY = null;
    public static final WavOptions READ_ID3_ONLY_AND_SYNC = null;
    public static final WavOptions READ_ID3_UNLESS_ONLY_INFO = null;
    public static final WavOptions READ_ID3_UNLESS_ONLY_INFO_AND_SYNC = null;
    public static final WavOptions READ_INFO_ONLY = null;
    public static final WavOptions READ_INFO_ONLY_AND_SYNC = null;
    public static final WavOptions READ_INFO_UNLESS_ONLY_ID3 = null;
    public static final WavOptions READ_INFO_UNLESS_ONLY_ID3_AND_SYNC = null;

    static {
        WavOptions r3 = new WavOptions("READ_ID3_ONLY", 0);
        READ_ID3_ONLY = r3;
        WavOptions r4 = new WavOptions("READ_INFO_ONLY", 1);
        READ_INFO_ONLY = r4;
        WavOptions r5 = new WavOptions("READ_ID3_UNLESS_ONLY_INFO", 2);
        READ_ID3_UNLESS_ONLY_INFO = r5;
        WavOptions r6 = new WavOptions("READ_INFO_UNLESS_ONLY_ID3", 3);
        READ_INFO_UNLESS_ONLY_ID3 = r6;
        WavOptions r7 = new WavOptions("READ_ID3_ONLY_AND_SYNC", 4);
        READ_ID3_ONLY_AND_SYNC = r7;
        WavOptions r8 = new WavOptions("READ_INFO_ONLY_AND_SYNC", 5);
        READ_INFO_ONLY_AND_SYNC = r8;
        WavOptions r9 = new WavOptions("READ_ID3_UNLESS_ONLY_INFO_AND_SYNC", 6);
        READ_ID3_UNLESS_ONLY_INFO_AND_SYNC = r9;
        WavOptions r10 = new WavOptions("READ_INFO_UNLESS_ONLY_ID3_AND_SYNC", 7);
        READ_INFO_UNLESS_ONLY_ID3_AND_SYNC = r10;
        $VALUES = new WavOptions[]{r3, r4, r5, r6, r7, r8, r9, r10};
    }

    private WavOptions(String r3, int r4) {
        super(r3, r4);
    }

    public static WavOptions valueOf(String r3) {
        return (WavOptions) Enum.valueOf(WavOptions.class, r3);
    }

    public static WavOptions[] values() {
        return (WavOptions[]) $VALUES.clone();
    }
}
