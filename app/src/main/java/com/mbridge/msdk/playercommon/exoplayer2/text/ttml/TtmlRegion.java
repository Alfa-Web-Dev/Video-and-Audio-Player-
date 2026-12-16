package com.mbridge.msdk.playercommon.exoplayer2.text.ttml;

/* JADX INFO: loaded from: classes5.dex */
final class TtmlRegion {
    public final String id;
    public final float line;
    public final int lineAnchor;
    public final int lineType;
    public final float position;
    public final float textSize;
    public final int textSizeType;
    public final float width;

    public TtmlRegion(String r10) {
        this(r10, Float.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE);
    }

    public TtmlRegion(String r3, float r4, float r5, int r6, int r7, float r8, int r9, float r10) {
        this.id = r3;
        this.position = r4;
        this.line = r5;
        this.lineType = r6;
        this.lineAnchor = r7;
        this.width = r8;
        this.textSizeType = r9;
        this.textSize = r10;
    }
}
