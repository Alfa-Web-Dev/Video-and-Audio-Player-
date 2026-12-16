package org.jaudiotagger.tag.mp4.atom;

/* JADX INFO: loaded from: classes6.dex */
public final enum Mp4RatingValue extends Enum<Mp4RatingValue> {
    private static final /* synthetic */ Mp4RatingValue[] $VALUES = null;
    public static final Mp4RatingValue CLEAN = null;
    public static final Mp4RatingValue EXPLICIT = null;
    private String description;
    private int id;

    static {
        Mp4RatingValue r3 = new Mp4RatingValue("CLEAN", 0, "Clean", 2);
        CLEAN = r3;
        Mp4RatingValue r4 = new Mp4RatingValue("EXPLICIT", 1, "Explicit", 4);
        EXPLICIT = r4;
        $VALUES = new Mp4RatingValue[]{r3, r4};
    }

    private Mp4RatingValue(String r3, int r4, String r5, int r6) {
        super(r3, r4);
        this.description = r5;
        this.id = r6;
    }

    public static Mp4RatingValue valueOf(String r3) {
        return (Mp4RatingValue) Enum.valueOf(Mp4RatingValue.class, r3);
    }

    public static Mp4RatingValue[] values() {
        return (Mp4RatingValue[]) $VALUES.clone();
    }

    public String getDescription() {
        return this.description;
    }

    public int getId() {
        return this.id;
    }
}
