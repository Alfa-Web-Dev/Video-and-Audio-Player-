package org.jaudiotagger.tag.mp4;

import org.jaudiotagger.tag.reference.Tagger;

/* JADX INFO: loaded from: classes6.dex */
public final enum Mp4NonStandardFieldKey extends Enum<Mp4NonStandardFieldKey> {
    private static final /* synthetic */ Mp4NonStandardFieldKey[] $VALUES = null;
    public static final Mp4NonStandardFieldKey AAPR = null;
    public static final Mp4NonStandardFieldKey ADCP = null;
    public static final Mp4NonStandardFieldKey ALFN = null;
    public static final Mp4NonStandardFieldKey AMIM = null;
    public static final Mp4NonStandardFieldKey APTY = null;
    private String description;
    private String fieldName;
    private Tagger tagger;

    static {
        Tagger r6 = Tagger.MEDIA_MONKEY;
        Mp4NonStandardFieldKey r3 = new Mp4NonStandardFieldKey("AAPR", 0, "AApr", "MM3 Album Art Attributes", r6);
        AAPR = r3;
        Mp4NonStandardFieldKey r4 = new Mp4NonStandardFieldKey("ALFN", 1, "Alfn", "MM3 Album Art Unknown", r6);
        ALFN = r4;
        Mp4NonStandardFieldKey r5 = new Mp4NonStandardFieldKey("AMIM", 2, "AMIM", "MM3 Album Art MimeType", r6);
        AMIM = r5;
        Mp4NonStandardFieldKey r7 = new Mp4NonStandardFieldKey("ADCP", 3, "Adcp", "MM3 Album Art Description", r6);
        ADCP = r7;
        Mp4NonStandardFieldKey r8 = new Mp4NonStandardFieldKey("APTY", 4, "Apty", "MM3 Album Art ID3 Picture Type", r6);
        APTY = r8;
        $VALUES = new Mp4NonStandardFieldKey[]{r3, r4, r5, r7, r8};
    }

    private Mp4NonStandardFieldKey(String r3, int r4, String r5, String r6, Tagger r7) {
        super(r3, r4);
        this.fieldName = r5;
        this.description = r6;
        this.tagger = r7;
    }

    public static Mp4NonStandardFieldKey valueOf(String r3) {
        return (Mp4NonStandardFieldKey) Enum.valueOf(Mp4NonStandardFieldKey.class, r3);
    }

    public static Mp4NonStandardFieldKey[] values() {
        return (Mp4NonStandardFieldKey[]) $VALUES.clone();
    }

    public Tagger geTagger() {
        return this.tagger;
    }

    public String getDescription() {
        return this.description;
    }

    public String getFieldName() {
        return this.fieldName;
    }
}
