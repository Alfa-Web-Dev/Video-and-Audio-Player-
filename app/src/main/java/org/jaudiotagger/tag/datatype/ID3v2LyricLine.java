package org.jaudiotagger.tag.datatype;

import java.nio.charset.StandardCharsets;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

/* JADX INFO: loaded from: classes4.dex */
public class ID3v2LyricLine extends AbstractDataType {
    String text;
    long timeStamp;

    public ID3v2LyricLine(String r3, AbstractTagFrameBody r4) {
        super(r3, r4);
        this.text = "";
        this.timeStamp = 0;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public boolean equals(Object r7) {
        if ((r7 instanceof ID3v2LyricLine) == true) goto L5;
        return false;
    L5:
        ID3v2LyricLine r3 = (ID3v2LyricLine) r7;
        if (this.text.equals(r3.text) == true) goto L9;
        return false;
    L9:
        if (this.timeStamp == r3.timeStamp) goto L11;
    L14:
        return false;
    L11:
        if (super.equals(r7) == false) goto L14;
        return true;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public int getSize() {
        return this.text.length() + 5;
    }

    public String getText() {
        return this.text;
    }

    public long getTimeStamp() {
        return this.timeStamp;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public void readByteArray(byte[] r5, int r6) throws InvalidDataTypeException {
        if (r5 == null) goto L14;
        if (r6 < 0) goto L12;
        if (r6 >= r5.length) goto L12;
        this.text = new String(r5, r6, (r5.length - r6) - 4, StandardCharsets.ISO_8859_1);
        this.timeStamp = 0;
        int r7 = r5.length - 4;
    L8:
        if (r7 >= r5.length) goto L10;
        long r3 = this.timeStamp << 8;
        this.timeStamp = r3;
        this.timeStamp = r3 + ((long) r5[r7]);
        r7 = r7 + 1;
        goto L8
    L10:
        return;
    L12:
        throw new IndexOutOfBoundsException("Offset to byte array is out of bounds: offset = " + r6 + ", array.length = " + r5.length);
    L14:
        throw new NullPointerException("Byte array is null");
    }

    public void setText(String r3) {
        this.text = r3;
    }

    public void setTimeStamp(long r3) {
        this.timeStamp = r3;
    }

    public String toString() {
        return this.timeStamp + " " + this.text;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public byte[] writeByteArray() {
        byte[] r3 = new byte[getSize()];
        int r4 = 0;
    L4:
        if (r4 >= this.text.length()) goto L6;
        r3[r4] = (byte) this.text.charAt(r4);
        r4 = r4 + 1;
        goto L4
    L6:
        r3[r4] = 0;
        long r5 = this.timeStamp;
        r3[r4 + 1] = (byte) (((-16777216) & r5) >> 24);
        r3[r4 + 2] = (byte) ((16711680 & r5) >> 16);
        r3[r4 + 3] = (byte) ((65280 & r5) >> 8);
        r3[r4 + 4] = (byte) (r5 & 255);
        return r3;
    }

    public ID3v2LyricLine(ID3v2LyricLine r3) {
        super(r3);
        this.text = "";
        this.timeStamp = 0;
        this.text = r3.text;
        this.timeStamp = r3.timeStamp;
    }
}
