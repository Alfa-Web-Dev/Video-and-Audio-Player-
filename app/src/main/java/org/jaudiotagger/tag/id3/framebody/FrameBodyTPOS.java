package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;

/* JADX INFO: loaded from: classes5.dex */
public class FrameBodyTPOS extends AbstractFrameBodyNumberTotal implements ID3v23FrameBody, ID3v24FrameBody {
    public FrameBodyTPOS() {
    }

    public Integer getDiscNo() {
        return getNumber();
    }

    public String getDiscNoAsText() {
        return getNumberAsText();
    }

    public Integer getDiscTotal() {
        return getTotal();
    }

    public String getDiscTotalAsText() {
        return getTotalAsText();
    }

    @Override // org.jaudiotagger.tag.id3.framebody.AbstractFrameBodyNumberTotal, org.jaudiotagger.tag.id3.framebody.AbstractID3v2FrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return "TPOS";
    }

    public void setDiscNo(Integer r3) {
        setNumber(r3);
    }

    public void setDiscTotal(Integer r3) {
        setTotal(r3);
    }

    public FrameBodyTPOS(FrameBodyTPOS r3) {
        super(r3);
    }

    public void setDiscNo(String r3) {
        setNumber(r3);
    }

    public void setDiscTotal(String r3) {
        setTotal(r3);
    }

    public FrameBodyTPOS(byte r3, String r4) {
        super(r3, r4);
    }

    public FrameBodyTPOS(byte r3, Integer r4, Integer r5) {
        super(r3, r4, r5);
    }

    public FrameBodyTPOS(ByteBuffer r3, int r4) throws InvalidTagException {
        super(r3, r4);
    }
}
