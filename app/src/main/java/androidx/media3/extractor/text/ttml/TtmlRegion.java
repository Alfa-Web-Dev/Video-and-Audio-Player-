package androidx.media3.extractor.text.ttml;

/* JADX INFO: loaded from: classes2.dex */
final class TtmlRegion {
    public final float height;
    public final String id;
    public final float line;
    public final int lineAnchor;
    public final int lineType;
    public final float position;
    public final float textSize;
    public final int textSizeType;
    public final int verticalType;
    public final float width;

    public TtmlRegion(String r12) {
        this(r12, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE);
    }

    public TtmlRegion(String r3, float r4, float r5, int r6, int r7, float r8, float r9, int r10, float r11, int r12) {
        this.id = r3;
        this.position = r4;
        this.line = r5;
        this.lineType = r6;
        this.lineAnchor = r7;
        this.width = r8;
        this.height = r9;
        this.textSizeType = r10;
        this.textSize = r11;
        this.verticalType = r12;
    }
}
