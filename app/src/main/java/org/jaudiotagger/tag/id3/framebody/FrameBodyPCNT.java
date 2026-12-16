package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.jaudiotagger.tag.datatype.NumberVariableLength;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyPCNT extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
    private static final int COUNTER_MINIMUM_FIELD_SIZE = 4;

    public FrameBodyPCNT() {
        setObjectValue(DataTypes.OBJ_NUMBER, 0L);
    }

    public long getCounter() {
        return ((Number) getObjectValue(DataTypes.OBJ_NUMBER)).longValue();
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return "PCNT";
    }

    public void setCounter(long r3) {
        setObjectValue(DataTypes.OBJ_NUMBER, Long.valueOf(r3));
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    protected void setupObjectList() {
        this.objectList.add(new NumberVariableLength(DataTypes.OBJ_NUMBER, this, 4));
    }

    public FrameBodyPCNT(FrameBodyPCNT r3) {
        super(r3);
    }

    public FrameBodyPCNT(long r3) {
        setObjectValue(DataTypes.OBJ_NUMBER, Long.valueOf(r3));
    }

    public FrameBodyPCNT(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
