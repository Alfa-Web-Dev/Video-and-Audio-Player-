package org.jaudiotagger.tag.lyrics3;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.Iterator;
import org.jaudiotagger.tag.TagException;
import org.jaudiotagger.tag.TagNotFoundException;
import org.jaudiotagger.tag.id3.AbstractTag;
import org.jaudiotagger.tag.id3.ID3Tags;

/* JADX INFO: loaded from: classes5.dex */
public class Lyrics3v1 extends AbstractLyrics3 {
    private String lyric;

    public Lyrics3v1() {
        this.lyric = "";
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTag, org.jaudiotagger.tag.id3.AbstractTagItem
    public boolean equals(Object r4) {
        if ((r4 instanceof Lyrics3v1) == true) goto L6;
        return false;
    L6:
        if (this.lyric.equals(((Lyrics3v1) r4).lyric) == true) goto L8;
    L11:
        return false;
    L8:
        if (super.equals(r4) == false) goto L11;
        return true;
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return "Lyrics3v1.00";
    }

    public String getLyric() {
        return this.lyric;
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagItem
    public int getSize() {
        return this.lyric.length() + 20;
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagItem
    public boolean isSubsetOf(Object r3) {
        if ((r3 instanceof Lyrics3v1) == true) goto L5;
        return false;
    L5:
        if (((Lyrics3v1) r3).lyric.contains(this.lyric) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTag
    public Iterator iterator() {
        throw new UnsupportedOperationException("Method iterator() not yet implemented.");
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagItem
    public void read(ByteBuffer r3) throws TagException {
        byte[] r4 = new byte[5120];
        if (seek(r3) == false) goto L7;
        r3.get(r4);
        String r5 = new String(r4);
        this.lyric = r5.substring(0, r5.indexOf("LYRICSEND"));
        return;
    L7:
        throw new TagNotFoundException("ID3v1 tag not found");
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTag
    public boolean seek(ByteBuffer r3) {
        return false;
    }

    public void setLyric(String r3) {
        this.lyric = ID3Tags.truncate(r3, 5100);
    }

    public String toString() {
        return (getIdentifier() + " " + getSize() + "\n") + this.lyric;
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTag
    public void write(RandomAccessFile r8) throws IOException {
        delete(r8);
        r8.seek(r8.length());
        byte[] r3 = new byte[this.lyric.length() + 20];
        int r4 = 0;
    L4:
        if (r4 >= 11) goto L6;
        r3[r4] = (byte) "LYRICSBEGIN".charAt(r4);
        r4 = r4 + 1;
        goto L4
    L6:
        String r5 = ID3Tags.truncate(this.lyric, 5100);
        int r6 = 0;
    L8:
        if (r6 >= r5.length()) goto L10;
        r3[r6 + 11] = (byte) r5.charAt(r6);
        r6 = r6 + 1;
        goto L8
    L10:
        int r7 = r5.length();
        int r9 = 11 + r7;
        int r10 = 0;
    L12:
        if (r10 >= 9) goto L14;
        r3[r10 + r9] = (byte) "LYRICSEND".charAt(r10);
        r10 = r10 + 1;
        goto L12
    L14:
        r8.write(r3, 0, r7 + 20);
    }

    public boolean seek(RandomAccessFile r10) throws IOException {
        byte[] r3 = new byte[5120];
        r10.seek(r10.length() - 137);
        r10.read(r3, 0, 9);
        if (new String(r3, 0, 9).equals("LYRICSEND") == false) goto L5;
        long r4 = r10.getFilePointer();
    L8:
        long r5 = r4 - 5120;
        r10.seek(r5);
        r10.read(r3);
        int r6 = new String(r3).indexOf("LYRICSBEGIN");
        if (r6 != (-1)) goto L11;
        return false;
    L11:
        r10.seek((r5 + ((long) r6)) + 11);
        return true;
    L5:
        r10.seek(r10.length() - 9);
        r10.read(r3, 0, 9);
        if (new String(r3, 0, 9).equals("LYRICSEND") == false) goto L13;
        r4 = r10.getFilePointer();
        goto L8
    L13:
        return false;
    }

    public Lyrics3v1(Lyrics3v1 r3) {
        super(r3);
        this.lyric = "";
        this.lyric = r3.lyric;
    }

    public Lyrics3v1(AbstractTag r3) {
        this.lyric = "";
        if (r3 != null) goto L5;
        return;
    L5:
        if ((r3 instanceof Lyrics3v1) == true) goto L13;
        if ((r3 instanceof Lyrics3v2) == false) goto L9;
        Lyrics3v2 r4 = (Lyrics3v2) r3;
    L10:
        this.lyric = ((FieldFrameBodyLYR) r4.getField(Lyrics3v2Fields.FIELD_V2_LYRICS_MULTI_LINE_TEXT).getBody()).getLyric();
        return;
    L9:
        r4 = new Lyrics3v2(r3);
        goto L10
    L13:
        throw new UnsupportedOperationException("Copy Constructor not called. Please type cast the argument");
    }

    public Lyrics3v1(ByteBuffer r3) throws TagNotFoundException, IOException {
        this.lyric = "";
        read(r3);     // Catch: TagException -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }
}
