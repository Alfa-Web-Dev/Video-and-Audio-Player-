package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.DataTypes;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyTCMP extends AbstractFrameBodyTextInfo implements ID3v24FrameBody, ID3v23FrameBody {
    static String IS_COMPILATION = "1\u0000";

    static {
    }

    public FrameBodyTCMP() {
        setObjectValue(DataTypes.OBJ_TEXT_ENCODING, (byte) 0);
        setObjectValue(DataTypes.OBJ_TEXT, IS_COMPILATION);
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return "TCMP";
    }

    public boolean isCompilation() {
        return getText().equals(IS_COMPILATION);
    }

    public FrameBodyTCMP(FrameBodyTCMP r3) {
        super(r3);
    }

    public FrameBodyTCMP(byte r3, String r4) {
        super(r3, r4);
    }

    public FrameBodyTCMP(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
