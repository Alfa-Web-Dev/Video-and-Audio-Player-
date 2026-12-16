package org.jaudiotagger.tag.lyrics3;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.BooleanString;

/* JADX INFO: loaded from: classes5.dex */
public class FieldFrameBodyIND extends AbstractLyrics3v2FieldFrameBody {
    public FieldFrameBodyIND() {
    }

    public String getAuthor() {
        return (String) getObjectValue("Author");
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return Lyrics3v2Fields.FIELD_V2_INDICATIONS;
    }

    public void setAuthor(String r3) {
        setObjectValue("Author", r3);
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    protected void setupObjectList() {
        this.objectList.add(new BooleanString("Lyrics Present", this));
        this.objectList.add(new BooleanString("Timestamp Present", this));
    }

    public FieldFrameBodyIND(FieldFrameBodyIND r3) {
        super(r3);
    }

    public FieldFrameBodyIND(boolean r3, boolean r4) {
        setObjectValue("Lyrics Present", Boolean.valueOf(r3));
        setObjectValue("Timestamp Present", Boolean.valueOf(r4));
    }

    public FieldFrameBodyIND(ByteBuffer r3) throws InvalidTagException {
        read(r3);
    }
}
