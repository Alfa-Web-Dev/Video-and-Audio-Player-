package org.jaudiotagger.tag.id3.valuepair;

/* JADX INFO: loaded from: classes5.dex */
public final enum ID3V2ExtendedGenreTypes extends Enum<ID3V2ExtendedGenreTypes> {
    private static final /* synthetic */ ID3V2ExtendedGenreTypes[] $VALUES = null;
    public static final ID3V2ExtendedGenreTypes CR = null;
    public static final ID3V2ExtendedGenreTypes RX = null;
    private String description;

    static {
        ID3V2ExtendedGenreTypes r3 = new ID3V2ExtendedGenreTypes("RX", 0, "Remix");
        RX = r3;
        ID3V2ExtendedGenreTypes r4 = new ID3V2ExtendedGenreTypes("CR", 1, "Cover");
        CR = r4;
        $VALUES = new ID3V2ExtendedGenreTypes[]{r3, r4};
    }

    private ID3V2ExtendedGenreTypes(String r3, int r4, String r5) {
        super(r3, r4);
        this.description = r5;
    }

    public static ID3V2ExtendedGenreTypes valueOf(String r3) {
        return (ID3V2ExtendedGenreTypes) Enum.valueOf(ID3V2ExtendedGenreTypes.class, r3);
    }

    public static ID3V2ExtendedGenreTypes[] values() {
        return (ID3V2ExtendedGenreTypes[]) $VALUES.clone();
    }

    public String getDescription() {
        return this.description;
    }
}
