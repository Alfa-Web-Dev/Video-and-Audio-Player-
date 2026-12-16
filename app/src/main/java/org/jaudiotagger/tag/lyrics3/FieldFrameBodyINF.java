package org.jaudiotagger.tag.lyrics3;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.StringSizeTerminated;

/* JADX INFO: loaded from: classes5.dex */
public class FieldFrameBodyINF extends AbstractLyrics3v2FieldFrameBody {
    public FieldFrameBodyINF() {
    }

    public String getAdditionalInformation() {
        return (String) getObjectValue("Additional Information");
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return Lyrics3v2Fields.FIELD_V2_ADDITIONAL_MULTI_LINE_TEXT;
    }

    public void setAdditionalInformation(String r3) {
        setObjectValue("Additional Information", r3);
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    protected void setupObjectList() {
        this.objectList.add(new StringSizeTerminated("Additional Information", this));
    }

    public FieldFrameBodyINF(FieldFrameBodyINF r3) {
        super(r3);
    }

    public FieldFrameBodyINF(String r3) {
        setObjectValue("Additional Information", r3);
    }

    public FieldFrameBodyINF(ByteBuffer r3) throws InvalidTagException {
        read(r3);
    }
}
