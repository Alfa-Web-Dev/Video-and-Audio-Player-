package org.jaudiotagger.tag.id3;

import org.jaudiotagger.utils.EqualsUtil;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractTagFrame extends AbstractTagItem {
    protected AbstractTagFrameBody frameBody;

    public AbstractTagFrame() {
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagItem
    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof AbstractTagFrame) == true) goto L8;
        return false;
    L8:
        AbstractTagFrame r6 = (AbstractTagFrame) r5;
        if (EqualsUtil.areEqual(getIdentifier(), r6.getIdentifier()) == true) goto L11;
    L15:
        return false;
    L11:
        if (EqualsUtil.areEqual(this.frameBody, r6.frameBody) == false) goto L15;
        if (super.equals(r6) == false) goto L15;
        return true;
    }

    public AbstractTagFrameBody getBody() {
        return this.frameBody;
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagItem
    public boolean isSubsetOf(Object r5) {
        if ((r5 instanceof AbstractTagFrame) == true) goto L5;
        return false;
    L5:
        AbstractTagFrameBody r3 = this.frameBody;
        if (r3 == null) goto L8;
    L10:
        if (r3 == null) goto L19;
        AbstractTagFrameBody r4 = ((AbstractTagFrame) r5).frameBody;
        if (r4 == null) goto L19;
        if (r3.isSubsetOf(r4) == false) goto L19;
        if (super.isSubsetOf(r5) == false) goto L19;
        return true;
    L19:
        return false;
    L8:
        if (((AbstractTagFrame) r5).frameBody != null) goto L10;
        return true;
    }

    public void setBody(AbstractTagFrameBody r3) {
        this.frameBody = r3;
        r3.setHeader(this);
    }

    public String toString() {
        return getBody().toString();
    }

    public AbstractTagFrame(AbstractTagFrame r3) {
        AbstractTagFrameBody r4 = (AbstractTagFrameBody) ID3Tags.copyObject(r3.frameBody);
        this.frameBody = r4;
        r4.setHeader(this);
    }
}
