package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.jaudiotagger.tag.datatype.Pair;
import org.jaudiotagger.tag.datatype.PairedTextEncodedStringNullTerminated;
import org.jaudiotagger.tag.id3.ID3v24Frames;
import org.jaudiotagger.tag.id3.valuepair.StandardIPLSKey;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyTIPL extends AbstractFrameBodyPairs implements ID3v24FrameBody {
    public static final String ARRANGER = null;
    public static final String DJMIXER = null;
    public static final String ENGINEER = null;
    public static final String MIXER = null;
    public static final String PRODUCER = null;

    static {
        ENGINEER = StandardIPLSKey.ENGINEER.getKey();
        MIXER = StandardIPLSKey.MIXER.getKey();
        DJMIXER = StandardIPLSKey.DJMIXER.getKey();
        PRODUCER = StandardIPLSKey.PRODUCER.getKey();
        ARRANGER = StandardIPLSKey.ARRANGER.getKey();
    }

    public FrameBodyTIPL() {
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractFrameBodyPairs, org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return ID3v24Frames.FRAME_ID_INVOLVED_PEOPLE;
    }

    public FrameBodyTIPL(byte r3, String r4) {
        super(r3, r4);
    }

    public FrameBodyTIPL(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }

    public FrameBodyTIPL(FrameBodyIPLS r3) {
        setObjectValue(DataTypes.OBJ_TEXT_ENCODING, Byte.valueOf(r3.getTextEncoding()));
        setObjectValue(DataTypes.OBJ_TEXT, r3.getPairing());
    }

    public FrameBodyTIPL(byte r3, List<Pair> r4) {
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
