package org.jaudiotagger.tag.datatype;

import java.nio.charset.StandardCharsets;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

/* JADX INFO: loaded from: classes4.dex */
public class Lyrics3TimeStamp extends AbstractDataType {
    private long minute;
    private long second;

    public Lyrics3TimeStamp(String r3, AbstractTagFrameBody r4) {
        super(r3, r4);
        this.minute = 0;
        this.second = 0;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public boolean equals(Object r7) {
        if ((r7 instanceof Lyrics3TimeStamp) == true) goto L5;
        return false;
    L5:
        Lyrics3TimeStamp r3 = (Lyrics3TimeStamp) r7;
        if (this.minute == r3.minute) goto L9;
        return false;
    L9:
        if (this.second == r3.second) goto L11;
    L14:
        return false;
    L11:
        if (super.equals(r7) == false) goto L14;
        return true;
    }

    public long getMinute() {
        return this.minute;
    }

    public long getSecond() {
        return this.second;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public int getSize() {
        return 7;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public void readByteArray(byte[] r3, int r4) throws InvalidDataTypeException {
        readString(r3.toString(), r4);
    }

    public void readString(String r3) {
    }

    public void setMinute(long r3) {
        this.minute = r3;
    }

    public void setSecond(long r3) {
        this.second = r3;
    }

    public void setTimeStamp(long r5, byte r7) {
        long r6 = r5 / 1000;
        this.minute = r6 / 60;
        this.second = r6 % 60;
    }

    public String toString() {
        return writeString();
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public byte[] writeByteArray() {
        return writeString().getBytes(StandardCharsets.ISO_8859_1);
    }

    public String writeString() {
        long r3 = this.minute;
        String r9 = "[";
        if (r3 >= 0) goto L6;
        String r4 = "[00";
    L9:
        String r5 = r4 + ':';
        long r10 = this.second;
        if (r10 >= 0) goto L13;
        String r6 = r5 + "00";
    L17:
        return r6 + ']';
    L13:
        if (r10 >= 10) goto L15;
        r5 = r5 + '0';
    L15:
        r6 = r5 + Long.toString(this.second);
        goto L17
    L6:
        if (r3 >= 10) goto L8;
        r9 = "[0";
    L8:
        r4 = r9 + Long.toString(this.minute);
        goto L9
    }

    public void readString(String r4, int r5) {
        if (r4 == null) goto L15;
        if (r5 < 0) goto L13;
        if (r5 >= r4.length()) goto L13;
        String r6 = r4.substring(r5);
        if (r6.length() != 7) goto L10;
        this.minute = Integer.parseInt(r6.substring(1, 3));
        this.second = Integer.parseInt(r6.substring(4, 6));
        return;
    L10:
        this.minute = 0;
        this.second = 0;
        return;
    L13:
        throw new IndexOutOfBoundsException("Offset to timeStamp is out of bounds: offset = " + r5 + ", timeStamp.length()" + r4.length());
    L15:
        throw new NullPointerException("Image is null");
    }

    public Lyrics3TimeStamp(String r3) {
        super(r3, null);
        this.minute = 0;
        this.second = 0;
    }

    public Lyrics3TimeStamp(Lyrics3TimeStamp r3) {
        super(r3);
        this.minute = 0;
        this.second = 0;
        this.minute = r3.minute;
        this.second = r3.second;
    }
}
