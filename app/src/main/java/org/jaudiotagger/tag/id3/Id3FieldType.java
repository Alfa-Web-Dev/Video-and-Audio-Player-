package org.jaudiotagger.tag.id3;

/* JADX INFO: loaded from: classes5.dex */
public final enum Id3FieldType extends Enum<Id3FieldType> {
    private static final /* synthetic */ Id3FieldType[] $VALUES = null;
    public static final Id3FieldType BINARY = null;
    public static final Id3FieldType TEXT = null;
    public static final Id3FieldType USER_DEFINED_TEXT = null;

    static {
        Id3FieldType r3 = new Id3FieldType("TEXT", 0);
        TEXT = r3;
        Id3FieldType r4 = new Id3FieldType("USER_DEFINED_TEXT", 1);
        USER_DEFINED_TEXT = r4;
        Id3FieldType r5 = new Id3FieldType("BINARY", 2);
        BINARY = r5;
        $VALUES = new Id3FieldType[]{r3, r4, r5};
    }

    private Id3FieldType(String r3, int r4) {
        super(r3, r4);
    }

    public static Id3FieldType valueOf(String r3) {
        return (Id3FieldType) Enum.valueOf(Id3FieldType.class, r3);
    }

    public static Id3FieldType[] values() {
        return (Id3FieldType[]) $VALUES.clone();
    }
}
