package org.jaudiotagger.tag.datatype;

import java.nio.charset.StandardCharsets;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

/* JADX INFO: loaded from: classes4.dex */
public class Lyrics3Image extends AbstractDataType {
    private String description;
    private String filename;
    private Lyrics3TimeStamp time;

    public Lyrics3Image(String r3, AbstractTagFrameBody r4) {
        super(r3, r4);
        this.time = null;
        this.description = "";
        this.filename = "";
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public boolean equals(Object r5) {
        if ((r5 instanceof Lyrics3Image) == true) goto L5;
        return false;
    L5:
        Lyrics3Image r3 = (Lyrics3Image) r5;
        if (this.description.equals(r3.description) == true) goto L9;
        return false;
    L9:
        if (this.filename.equals(r3.filename) == true) goto L11;
        return false;
    L11:
        Lyrics3TimeStamp r4 = this.time;
        if (r4 != null) goto L17;
        if (r3.time == null) goto L20;
        return false;
    L20:
        return super.equals(r5);
    L17:
        if (r4.equals(r3.time) == true) goto L20;
        return false;
    }

    public String getDescription() {
        return this.description;
    }

    public String getFilename() {
        return this.filename;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public int getSize() {
        int r3 = ((this.filename.length() + 2) + this.description.length()) + 2;
        Lyrics3TimeStamp r4 = this.time;
        if (r4 != null) goto L5;
        return r3;
    L5:
        return r3 + r4.getSize();
    }

    public Lyrics3TimeStamp getTimeStamp() {
        return this.time;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public void readByteArray(byte[] r3, int r4) throws InvalidDataTypeException {
        readString(r3.toString(), r4);
    }

    public void readString(String r4, int r5) {
        if (r4 == null) goto L13;
        if (r5 < 0) goto L11;
        if (r5 >= r4.length()) goto L11;
        int r3 = r4.indexOf("||", r5);
        this.filename = r4.substring(r5, r3);
        int r6 = r3 + 2;
        int r7 = r4.indexOf("||", r6);
        this.description = r4.substring(r6, r7);
        String r8 = r4.substring(r7 + 2);
        if (r8.length() != 7) goto L14;
        Lyrics3TimeStamp r9 = new Lyrics3TimeStamp("Time Stamp");
        this.time = r9;
        r9.readString(r8);
        return;
    L14:
        return;
    L11:
        throw new IndexOutOfBoundsException("Offset to image string is out of bounds: offset = " + r5 + ", string.length()" + r4.length());
    L13:
        throw new NullPointerException("Image string is null");
    }

    public void setDescription(String r3) {
        this.description = r3;
    }

    public void setFilename(String r3) {
        this.filename = r3;
    }

    public void setTimeStamp(Lyrics3TimeStamp r3) {
        this.time = r3;
    }

    public String toString() {
        String r3 = "filename = " + this.filename + ", description = " + this.description;
        if (this.time == null) goto L6;
        r3 = r3 + ", timestamp = " + this.time.toString();
    L6:
        return r3 + "\n";
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public byte[] writeByteArray() {
        return writeString().getBytes(StandardCharsets.ISO_8859_1);
    }

    public String writeString() {
        if (this.filename != null) goto L5;
        String r3 = "||";
    L7:
        if (this.description != null) goto L9;
        String r4 = r3 + "||";
    L11:
        if (this.time != null) goto L13;
        return r4;
    L13:
        return r4 + this.time.writeString();
    L9:
        r4 = r3 + this.description + "||";
        goto L11
    L5:
        r3 = this.filename + "||";
        goto L7
    }

    public Lyrics3Image(Lyrics3Image r3) {
        super(r3);
        this.time = null;
        this.description = "";
        this.filename = "";
        this.time = new Lyrics3TimeStamp(r3.time);
        this.description = r3.description;
        this.filename = r3.filename;
    }
}
