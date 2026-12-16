package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.ByteArraySizeTerminated;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.jaudiotagger.tag.id3.ID3v23Frames;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyRVAD extends AbstractID3v2FrameBody implements ID3v23FrameBody {
    public FrameBodyRVAD() {
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return ID3v23Frames.FRAME_ID_V3_RELATIVE_VOLUME_ADJUSTMENT;
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    protected void setupObjectList() {
        this.objectList.add(new ByteArraySizeTerminated(DataTypes.OBJ_DATA, this));
    }

    public FrameBodyRVAD(FrameBodyRVAD r3) {
        super(r3);
    }

    public FrameBodyRVAD(FrameBodyRVA2 r3) {
        setObjectValue(DataTypes.OBJ_DATA, r3.getObjectValue(DataTypes.OBJ_DATA));
    }

    public FrameBodyRVAD(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
