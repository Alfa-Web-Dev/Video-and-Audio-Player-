package org.jaudiotagger.tag.datatype;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;
import org.jaudiotagger.tag.id3.valuepair.TextEncoding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractString extends AbstractDataType {
    protected AbstractString(String r3, AbstractTagFrameBody r4) {
        super(r3, r4);
    }

    public boolean canBeEncoded() {
        CharsetEncoder r3 = TextEncoding.getInstanceOf().getCharsetForId(getBody().getTextEncoding()).newEncoder();
        if (r3.canEncode((String) this.value) == false) goto L6;
        return true;
    L6:
        AbstractDataType.logger.finest("Failed Trying to decode" + this.value + "with" + r3.toString());
        return false;
    }

    protected CharsetDecoder getCorrectDecoder(ByteBuffer r4) {
        if (r4.remaining() > 2) goto L7;
        CharsetDecoder r5 = getTextEncodingCharSet().newDecoder();
        r5.reset();
        return r5;
    L7:
        if (getTextEncodingCharSet() == StandardCharsets.UTF_16) goto L9;
        CharsetDecoder r6 = getTextEncodingCharSet().newDecoder();
        r6.reset();
        return r6;
    L9:
        if (r4.getChar(0) != 65534) goto L11;
    L19:
        CharsetDecoder r7 = getTextEncodingCharSet().newDecoder();
        r7.reset();
        return r7;
    L11:
        if (r4.getChar(0) == 65279) goto L19;
        if (r4.get(0) != 0) goto L17;
        CharsetDecoder r8 = StandardCharsets.UTF_16BE.newDecoder();
        r8.reset();
        return r8;
    L17:
        CharsetDecoder r9 = StandardCharsets.UTF_16LE.newDecoder();
        r9.reset();
        return r9;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public int getSize() {
        return this.size;
    }

    protected Charset getTextEncodingCharSet() {
        byte r3 = getBody().getTextEncoding();
        Charset r4 = TextEncoding.getInstanceOf().getCharsetForId(r3);
        AbstractDataType.logger.finest("text encoding:" + r3 + " charset:" + r4.name());
        return r4;
    }

    protected void setSize(int r3) {
        this.size = r3;
    }

    public String toString() {
        return (String) this.value;
    }

    public AbstractString(String r3, AbstractTagFrameBody r4, String r5) {
        super(r3, r4, r5);
    }

    protected AbstractString(AbstractString r3) {
        super(r3);
    }
}
