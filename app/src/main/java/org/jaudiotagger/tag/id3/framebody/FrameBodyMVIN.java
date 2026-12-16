package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyMVIN extends AbstractFrameBodyNumberTotal implements ID3v24FrameBody, ID3v23FrameBody {
    public FrameBodyMVIN() {
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractFrameBodyNumberTotal, org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return "MVIN";
    }

    public FrameBodyMVIN(FrameBodyMVIN r3) {
        super(r3);
    }

    public FrameBodyMVIN(byte r3, String r4) {
        super(r3, r4);
    }

    public FrameBodyMVIN(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }

    public FrameBodyMVIN(byte r3, Integer r4, Integer r5) {
        super(r3, r4, r5);
    }
}
