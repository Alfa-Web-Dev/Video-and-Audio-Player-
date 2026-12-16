package org.jaudiotagger.tag.reference;

/* JADX INFO: loaded from: classes6.dex */
public final enum ID3V2Version extends Enum<ID3V2Version> {
    private static final /* synthetic */ ID3V2Version[] $VALUES = null;
    public static final ID3V2Version ID3_V22 = null;
    public static final ID3V2Version ID3_V23 = null;
    public static final ID3V2Version ID3_V24 = null;

    static {
        ID3V2Version r3 = new ID3V2Version("ID3_V22", 0);
        ID3_V22 = r3;
        ID3V2Version r4 = new ID3V2Version("ID3_V23", 1);
        ID3_V23 = r4;
        ID3V2Version r5 = new ID3V2Version("ID3_V24", 2);
        ID3_V24 = r5;
        $VALUES = new ID3V2Version[]{r3, r4, r5};
    }

    private ID3V2Version(String r3, int r4) {
        super(r3, r4);
    }

    public static ID3V2Version valueOf(String r3) {
        return (ID3V2Version) Enum.valueOf(ID3V2Version.class, r3);
    }

    public static ID3V2Version[] values() {
        return (ID3V2Version[]) $VALUES.clone();
    }
}
