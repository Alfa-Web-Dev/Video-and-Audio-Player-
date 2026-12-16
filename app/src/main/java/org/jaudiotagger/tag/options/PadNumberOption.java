package org.jaudiotagger.tag.options;

/* JADX INFO: loaded from: classes6.dex */
public final enum PadNumberOption extends Enum<PadNumberOption> {
    private static final /* synthetic */ PadNumberOption[] $VALUES = null;
    public static final PadNumberOption PAD_ONE_ZERO = null;
    public static final PadNumberOption PAD_THREE_ZERO = null;
    public static final PadNumberOption PAD_TWO_ZERO = null;

    static {
        PadNumberOption r3 = new PadNumberOption("PAD_ONE_ZERO", 0);
        PAD_ONE_ZERO = r3;
        PadNumberOption r4 = new PadNumberOption("PAD_TWO_ZERO", 1);
        PAD_TWO_ZERO = r4;
        PadNumberOption r5 = new PadNumberOption("PAD_THREE_ZERO", 2);
        PAD_THREE_ZERO = r5;
        $VALUES = new PadNumberOption[]{r3, r4, r5};
    }

    private PadNumberOption(String r3, int r4) {
        super(r3, r4);
    }

    public static PadNumberOption valueOf(String r3) {
        return (PadNumberOption) Enum.valueOf(PadNumberOption.class, r3);
    }

    public static PadNumberOption[] values() {
        return (PadNumberOption[]) $VALUES.clone();
    }
}
