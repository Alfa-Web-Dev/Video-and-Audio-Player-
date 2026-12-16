package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.jaudiotagger.tag.datatype.Pair;
import org.jaudiotagger.tag.datatype.PairedTextEncodedStringNullTerminated;
import org.jaudiotagger.tag.id3.ID3v24Frames;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyTMCL extends AbstractFrameBodyPairs implements ID3v24FrameBody {
    public FrameBodyTMCL() {
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractFrameBodyPairs, org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return ID3v24Frames.FRAME_ID_MUSICIAN_CREDITS;
    }

    public FrameBodyTMCL(byte r3, String r4) {
        super(r3, r4);
    }

    public FrameBodyTMCL(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }

    public FrameBodyTMCL(FrameBodyIPLS r3) {
        setObjectValue(DataTypes.OBJ_TEXT_ENCODING, Byte.valueOf(r3.getTextEncoding()));
        setObjectValue(DataTypes.OBJ_TEXT, r3.getPairing());
    }

    public FrameBodyTMCL(byte r3, List<Pair> r4) {
        setObjectValue(DataTypes.OBJ_TEXT_ENCODING, Byte.valueOf(r3));
        PairedTextEncodedStringNullTerminated.ValuePairs r5 = new PairedTextEncodedStringNullTerminated.ValuePairs();
        Iterator<Pair> r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r5.add(r6.next());
        goto L4
    L6:
        setObjectValue(DataTypes.OBJ_TEXT, r5);
    }
}
