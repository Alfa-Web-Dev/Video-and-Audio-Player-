package org.jaudiotagger.tag.id3.framebody;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyDeprecated extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
    private AbstractID3v2FrameBody originalFrameBody;

    public FrameBodyDeprecated(AbstractID3v2FrameBody r3) {
        this.originalFrameBody = r3;
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagFrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public boolean equals(Object r4) {
        if ((r4 instanceof FrameBodyDeprecated) == true) goto L6;
        return false;
    L6:
        if (getIdentifier().equals(((FrameBodyDeprecated) r4).getIdentifier()) == true) goto L8;
    L11:
        return false;
    L8:
        if (super.equals(r4) == false) goto L11;
        return true;
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    public String getBriefDescription() {
        AbstractID3v2FrameBody r3 = this.originalFrameBody;
        if (r3 != null) goto L5;
        return "";
    L5:
        return r3.getBriefDescription();
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return this.originalFrameBody.getIdentifier();
    }

    public AbstractID3v2FrameBody getOriginalFrameBody() {
        return this.originalFrameBody;
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagFrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public int getSize() {
        return this.originalFrameBody.getSize();
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    protected void setupObjectList() {
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    public String toString() {
        return getIdentifier();
    }

    public FrameBodyDeprecated(FrameBodyDeprecated r3) {
        super(r3);
    }
}
