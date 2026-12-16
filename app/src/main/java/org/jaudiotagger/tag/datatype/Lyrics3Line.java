package org.jaudiotagger.tag.datatype;

import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.LinkedList;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

/* JADX INFO: loaded from: classes4.dex */
public class Lyrics3Line extends AbstractDataType {
    private String lyric;
    private LinkedList<Lyrics3TimeStamp> timeStamp;

    public Lyrics3Line(String r3, AbstractTagFrameBody r4) {
        super(r3, r4);
        this.timeStamp = new LinkedList();
        this.lyric = "";
    }

    public void addLyric(String r3) {
        this.lyric += r3;
    }

    public void addTimeStamp(Lyrics3TimeStamp r3) {
        this.timeStamp.add(r3);
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public boolean equals(Object r5) {
        if ((r5 instanceof Lyrics3Line) == true) goto L5;
        return false;
    L5:
        Lyrics3Line r3 = (Lyrics3Line) r5;
        if (this.lyric.equals(r3.lyric) == true) goto L9;
        return false;
    L9:
        if (this.timeStamp.equals(r3.timeStamp) == true) goto L11;
    L14:
        return false;
    L11:
        if (super.equals(r5) == false) goto L14;
        return true;
    }

    public String getLyric() {
        return this.lyric;
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public int getSize() {
        Iterator<Lyrics3TimeStamp> r3 = this.timeStamp.iterator();
        int r4 = 0;
    L4:
        if (r3.hasNext() == false) goto L7;
        r4 = r4 + r3.next().getSize();
        goto L4
    L7:
        return r4 + this.lyric.length();
    }

    public Iterator<Lyrics3TimeStamp> getTimeStamp() {
        return this.timeStamp.iterator();
    }

    public boolean hasTimeStamp() {
        return !this.timeStamp.isEmpty();
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public void readByteArray(byte[] r3, int r4) throws InvalidDataTypeException {
        readString(r3.toString(), r4);
    }

    public void readString(String r5, int r6) {
        if (r5 == null) goto L14;
        if (r6 < 0) goto L12;
        if (r6 >= r5.length()) goto L12;
        this.timeStamp = new LinkedList();
        int r3 = r5.indexOf("[", r6);
    L7:
        if (r3 < 0) goto L9;
        r6 = r5.indexOf("]", r3) + 1;
        Lyrics3TimeStamp r4 = new Lyrics3TimeStamp("Time Stamp");
        r4.readString(r5.substring(r3, r6));
        this.timeStamp.add(r4);
        r3 = r5.indexOf("[", r6);
        goto L7
    L9:
        this.lyric = r5.substring(r6);
        return;
    L12:
        throw new IndexOutOfBoundsException("Offset to line is out of bounds: offset = " + r6 + ", line.length()" + r5.length());
    L14:
        throw new NullPointerException("Image is null");
    }

    public void setLyric(String r3) {
        this.lyric = r3;
    }

    public void setTimeStamp(Lyrics3TimeStamp r3) {
        this.timeStamp.clear();
        this.timeStamp.add(r3);
    }

    public String toString() {
        Iterator<Lyrics3TimeStamp> r3 = this.timeStamp.iterator();
        String r4 = "";
    L4:
        if (r3.hasNext() == false) goto L7;
        r4 = r4 + r3.next().toString();
        goto L4
    L7:
        return "timeStamp = " + r4 + ", lyric = " + this.lyric + "\n";
    }

    @Override // org.jaudiotagger.tag.datatype.AbstractDataType
    public byte[] writeByteArray() {
        return writeString().getBytes(StandardCharsets.ISO_8859_1);
    }

    public String writeString() {
        Iterator<Lyrics3TimeStamp> r3 = this.timeStamp.iterator();
        String r4 = "";
    L4:
        if (r3.hasNext() == false) goto L7;
        r4 = r4 + r3.next().writeString();
        goto L4
    L7:
        return r4 + this.lyric;
    }

    public void addLyric(ID3v2LyricLine r3) {
        this.lyric += r3.getText();
    }

    public void setLyric(ID3v2LyricLine r3) {
        this.lyric = r3.getText();
    }

    public Lyrics3Line(Lyrics3Line r4) {
        super(r4);
        this.timeStamp = new LinkedList();
        this.lyric = "";
        this.lyric = r4.lyric;
        int r3 = 0;
    L4:
        if (r3 >= r4.timeStamp.size()) goto L6;
        Lyrics3TimeStamp r5 = new Lyrics3TimeStamp(r4.timeStamp.get(r3));
        this.timeStamp.add(r5);
        r3 = r3 + 1;
        goto L4
    }
}
