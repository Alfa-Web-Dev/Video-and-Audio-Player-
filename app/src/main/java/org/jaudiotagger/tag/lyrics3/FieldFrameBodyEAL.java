package org.jaudiotagger.tag.lyrics3;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.StringSizeTerminated;

/* JADX INFO: loaded from: classes5.dex */
public class FieldFrameBodyEAL extends AbstractLyrics3v2FieldFrameBody {
    public FieldFrameBodyEAL() {
    }

    public String getAlbum() {
        return (String) getObjectValue("Album");
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return Lyrics3v2Fields.FIELD_V2_ALBUM;
    }

    public void setAlbum(String r3) {
        setObjectValue("Album", r3);
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    protected void setupObjectList() {
        this.objectList.add(new StringSizeTerminated("Album", this));
    }

    public FieldFrameBodyEAL(FieldFrameBodyEAL r3) {
        super(r3);
    }

    public FieldFrameBodyEAL(String r3) {
        setObjectValue("Album", r3);
    }

    public FieldFrameBodyEAL(ByteBuffer r3) throws InvalidTagException {
        read(r3);
    }
}
