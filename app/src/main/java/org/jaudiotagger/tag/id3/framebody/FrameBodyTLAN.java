package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.reference.Languages;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyTLAN extends AbstractFrameBodyTextInfo implements ID3v24FrameBody, ID3v23FrameBody {
    public FrameBodyTLAN() {
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return "TLAN";
    }

    public boolean isValid() {
        if (Languages.getInstanceOf().getValueForId(getFirstTextValue()) == null) goto L6;
        return true;
    L6:
        return false;
    }

    public FrameBodyTLAN(FrameBodyTLAN r3) {
        super(r3);
    }

    public FrameBodyTLAN(byte r3, String r4) {
        super(r3, r4);
    }

    public FrameBodyTLAN(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
