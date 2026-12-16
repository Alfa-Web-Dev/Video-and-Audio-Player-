package org.jaudiotagger.tag.lyrics3;

import androidx.exifinterface.media.ExifInterface;
import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.StringSizeTerminated;

/* JADX INFO: loaded from: classes5.dex */
public class FieldFrameBodyEAR extends AbstractLyrics3v2FieldFrameBody {
    public FieldFrameBodyEAR() {
    }

    public String getArtist() {
        return (String) getObjectValue(ExifInterface.TAG_ARTIST);
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return Lyrics3v2Fields.FIELD_V2_ARTIST;
    }

    public void setArtist(String r3) {
        setObjectValue(ExifInterface.TAG_ARTIST, r3);
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    protected void setupObjectList() {
        this.objectList.add(new StringSizeTerminated(ExifInterface.TAG_ARTIST, this));
    }

    public FieldFrameBodyEAR(FieldFrameBodyEAR r3) {
        super(r3);
    }

    public FieldFrameBodyEAR(String r3) {
        setObjectValue(ExifInterface.TAG_ARTIST, r3);
    }

    public FieldFrameBodyEAR(ByteBuffer r3) throws InvalidTagException {
        read(r3);
    }
}
