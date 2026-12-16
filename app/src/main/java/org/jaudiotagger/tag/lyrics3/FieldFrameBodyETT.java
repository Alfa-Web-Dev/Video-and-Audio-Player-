package org.jaudiotagger.tag.lyrics3;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.StringSizeTerminated;

/* JADX INFO: loaded from: classes5.dex */
public class FieldFrameBodyETT extends AbstractLyrics3v2FieldFrameBody {
    public FieldFrameBodyETT() {
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return Lyrics3v2Fields.FIELD_V2_TRACK;
    }

    public String getTitle() {
        return (String) getObjectValue("Title");
    }

    public void setTitle(String r3) {
        setObjectValue("Title", r3);
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    protected void setupObjectList() {
        this.objectList.add(new StringSizeTerminated("Title", this));
    }

    public FieldFrameBodyETT(FieldFrameBodyETT r3) {
        super(r3);
    }

    public FieldFrameBodyETT(String r3) {
        setObjectValue("Title", r3);
    }

    public FieldFrameBodyETT(ByteBuffer r3) throws InvalidTagException {
        read(r3);
    }
}
