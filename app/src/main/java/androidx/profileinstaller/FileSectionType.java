package androidx.profileinstaller;

/* JADX INFO: loaded from: classes2.dex */
final enum FileSectionType extends Enum<FileSectionType> {
    private static final /* synthetic */ FileSectionType[] $VALUES = null;
    public static final FileSectionType AGGREGATION_COUNT = null;
    public static final FileSectionType CLASSES = null;
    public static final FileSectionType DEX_FILES = null;
    public static final FileSectionType EXTRA_DESCRIPTORS = null;
    public static final FileSectionType METHODS = null;
    private final long mValue;

    private static /* synthetic */ FileSectionType[] $values() {
        return new FileSectionType[]{DEX_FILES, EXTRA_DESCRIPTORS, CLASSES, METHODS, AGGREGATION_COUNT};
    }

    static {
        DEX_FILES = new FileSectionType("DEX_FILES", 0, 0);
        EXTRA_DESCRIPTORS = new FileSectionType("EXTRA_DESCRIPTORS", 1, 1);
        CLASSES = new FileSectionType("CLASSES", 2, 2);
        METHODS = new FileSectionType("METHODS", 3, 3);
        AGGREGATION_COUNT = new FileSectionType("AGGREGATION_COUNT", 4, 4);
        $VALUES = $values();
    }

    private FileSectionType(String r3, int r4, long r5) {
        super(r3, r4);
        this.mValue = r5;
    }

    static FileSectionType fromValue(long r4) {
        FileSectionType[] r3 = values();
        int r5 = 0;
    L4:
        if (r5 >= r3.length) goto L11;
        if (r3[r5].getValue() == r4) goto L8;
        r5 = r5 + 1;
        goto L4
    L8:
        return r3[r5];
    L11:
        throw new IllegalArgumentException("Unsupported FileSection Type " + r4);
    }

    public static FileSectionType valueOf(String r3) {
        return (FileSectionType) Enum.valueOf(FileSectionType.class, r3);
    }

    public static FileSectionType[] values() {
        return (FileSectionType[]) $VALUES.clone();
    }

    public long getValue() {
        return this.mValue;
    }
}
