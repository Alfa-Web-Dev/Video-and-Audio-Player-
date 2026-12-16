package org.jaudiotagger.tag.id3;

import org.jaudiotagger.audio.asf.data.ContentDescription;

/* JADX INFO: loaded from: classes5.dex */
public final enum ID3v1FieldKey extends Enum<ID3v1FieldKey> {
    private static final /* synthetic */ ID3v1FieldKey[] $VALUES = null;
    public static final ID3v1FieldKey ALBUM = null;
    public static final ID3v1FieldKey ARTIST = null;
    public static final ID3v1FieldKey COMMENT = null;
    public static final ID3v1FieldKey GENRE = null;
    public static final ID3v1FieldKey TITLE = null;
    public static final ID3v1FieldKey TRACK = null;
    public static final ID3v1FieldKey YEAR = null;

    static {
        ID3v1FieldKey r3 = new ID3v1FieldKey("ARTIST", 0);
        ARTIST = r3;
        ID3v1FieldKey r4 = new ID3v1FieldKey("ALBUM", 1);
        ALBUM = r4;
        ID3v1FieldKey r5 = new ID3v1FieldKey("GENRE", 2);
        GENRE = r5;
        ID3v1FieldKey r6 = new ID3v1FieldKey(ContentDescription.KEY_TITLE, 3);
        TITLE = r6;
        ID3v1FieldKey r7 = new ID3v1FieldKey("YEAR", 4);
        YEAR = r7;
        ID3v1FieldKey r8 = new ID3v1FieldKey("TRACK", 5);
        TRACK = r8;
        ID3v1FieldKey r9 = new ID3v1FieldKey("COMMENT", 6);
        COMMENT = r9;
        $VALUES = new ID3v1FieldKey[]{r3, r4, r5, r6, r7, r8, r9};
    }

    private ID3v1FieldKey(String r3, int r4) {
        super(r3, r4);
    }

    public static ID3v1FieldKey valueOf(String r3) {
        return (ID3v1FieldKey) Enum.valueOf(ID3v1FieldKey.class, r3);
    }

    public static ID3v1FieldKey[] values() {
        return (ID3v1FieldKey[]) $VALUES.clone();
    }
}
