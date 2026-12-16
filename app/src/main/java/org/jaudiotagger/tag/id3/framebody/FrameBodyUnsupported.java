package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.ByteArraySizeTerminated;
import org.jaudiotagger.tag.datatype.DataTypes;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyUnsupported extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody, ID3v22FrameBody {
    private String identifier;

    public FrameBodyUnsupported() {
        this.identifier = "";
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagFrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public boolean equals(Object r4) {
        if ((r4 instanceof FrameBodyUnsupported) == true) goto L6;
        return false;
    L6:
        if (this.identifier.equals(((FrameBodyUnsupported) r4).identifier) == true) goto L8;
    L11:
        return false;
    L8:
        if (super.equals(r4) == false) goto L11;
        return true;
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return this.identifier;
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    protected void setupObjectList() {
        this.objectList.add(new ByteArraySizeTerminated(DataTypes.OBJ_DATA, this));
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    public String toString() {
        return getIdentifier();
    }

    public FrameBodyUnsupported(String r3) {
        this.identifier = r3;
    }

    public FrameBodyUnsupported(String r3, byte[] r4) {
        this.identifier = r3;
        setObjectValue(DataTypes.OBJ_DATA, r4);
    }

    public FrameBodyUnsupported(byte[] r3) {
        this.identifier = "";
        setObjectValue(DataTypes.OBJ_DATA, r3);
    }

    public FrameBodyUnsupported(FrameBodyUnsupported r3) {
        super(r3);
        this.identifier = "";
        this.identifier = r3.identifier;
    }

    public FrameBodyUnsupported(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
        this.identifier = "";
    }
}
