package org.jaudiotagger.tag.lyrics3;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.StringSizeTerminated;

/* JADX INFO: loaded from: classes5.dex */
public class FieldFrameBodyAUT extends AbstractLyrics3v2FieldFrameBody {
    public FieldFrameBodyAUT() {
    }

    public String getAuthor() {
        return (String) getObjectValue("Author");
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return Lyrics3v2Fields.FIELD_V2_AUTHOR;
    }

    public void setAuthor(String r3) {
        setObjectValue("Author", r3);
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    protected void setupObjectList() {
        this.objectList.add(new StringSizeTerminated("Author", this));
    }

    public FieldFrameBodyAUT(FieldFrameBodyAUT r3) {
        super(r3);
    }

    public FieldFrameBodyAUT(String r3) {
        setObjectValue("Author", r3);
    }

    public FieldFrameBodyAUT(ByteBuffer r3) throws InvalidTagException {
        read(r3);
    }
}
