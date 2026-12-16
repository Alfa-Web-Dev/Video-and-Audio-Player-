package org.jaudiotagger.tag.lyrics3;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.datatype.Lyrics3Image;

/* JADX INFO: loaded from: classes5.dex */
public class FieldFrameBodyIMG extends AbstractLyrics3v2FieldFrameBody {
    private ArrayList<Lyrics3Image> images;

    public FieldFrameBodyIMG() {
        this.images = new ArrayList();
    }

    private void readString(String r6) {
        int r3 = r6.indexOf(Lyrics3v2Fields.CRLF);
        this.images = new ArrayList();
        int r4 = 0;
    L4:
        if (r3 < 0) goto L7;
        String r5 = r6.substring(r4, r3);
        Lyrics3Image r7 = new Lyrics3Image("Image", this);
        r7.setFilename(r5);
        this.images.add(r7);
        String r8 = Lyrics3v2Fields.CRLF;
        int r9 = r3 + r8.length();
        int r10 = r6.indexOf(r8, r9);
        r4 = r9;
        r3 = r10;
        goto L4
    L7:
        if (r4 >= r6.length()) goto L11;
        String r11 = r6.substring(r4);
        Lyrics3Image r12 = new Lyrics3Image("Image", this);
        r12.setFilename(r11);
        this.images.add(r12);
        return;
    }

    private String writeString() {
        Iterator<Lyrics3Image> r3 = this.images.iterator();
        String r4 = "";
    L4:
        if (r3.hasNext() == false) goto L7;
        r4 = r4 + r3.next().writeString() + Lyrics3v2Fields.CRLF;
        goto L4
    L7:
        if (r4.length() > 2) goto L9;
        return r4;
    L9:
        return r4.substring(0, r4.length() - 2);
    }

    public void addImage(Lyrics3Image r3) {
        this.images.add(r3);
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public boolean equals(Object r4) {
        if ((r4 instanceof FieldFrameBodyIMG) == true) goto L6;
        return false;
    L6:
        if (this.images.equals(((FieldFrameBodyIMG) r4).images) == true) goto L8;
    L11:
        return false;
    L8:
        if (super.equals(r4) == false) goto L11;
        return true;
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return Lyrics3v2Fields.FIELD_V2_IMAGE;
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public int getSize() {
        Iterator<Lyrics3Image> r3 = this.images.iterator();
        int r4 = 0;
    L4:
        if (r3.hasNext() == false) goto L7;
        r4 = r4 + (r3.next().getSize() + 2);
        goto L4
    L7:
        return r4 - 2;
    }

    public String getValue() {
        return writeString();
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public boolean isSubsetOf(Object r5) {
        if ((r5 instanceof FieldFrameBodyIMG) == true) goto L5;
        return false;
    L5:
        ArrayList<Lyrics3Image> r3 = ((FieldFrameBodyIMG) r5).images;
        Iterator<Lyrics3Image> r4 = this.images.iterator();
    L7:
        if (r4.hasNext() == false) goto L12;
        if (r3.contains(r4.next()) == true) goto L7;
        return false;
    L12:
        return super.isSubsetOf(r5);
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    public Iterator<Lyrics3Image> iterator() {
        return this.images.iterator();
    }

    @Override // org.jaudiotagger.tag.lyrics3.AbstractLyrics3v2FieldFrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public void read(ByteBuffer r5) throws InvalidTagException {
        byte[] r3 = new byte[5];
        r5.get(r3, 0, 5);
        int r4 = Integer.parseInt(new String(r3, 0, 5));
        if (r4 == 0) goto L5;
    L9:
        byte[] r6 = new byte[r4];
        r5.get(r6);
        readString(new String(r6));
        return;
    L5:
        if (TagOptionSingleton.getInstance().isLyrics3KeepEmptyFieldIfRead() == true) goto L9;
        throw new InvalidTagException("Lyircs3v2 Field has size of zero.");
    }

    public void setValue(String r3) {
        readString(r3);
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    protected void setupObjectList() {
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    public String toString() {
        String r3 = getIdentifier() + " : ";
        Iterator<Lyrics3Image> r4 = this.images.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r3 = r3 + r4.next().toString() + " ; ";
        goto L4
    L6:
        return r3;
    }

    @Override // org.jaudiotagger.tag.lyrics3.AbstractLyrics3v2FieldFrameBody
    public void write(RandomAccessFile r10) throws IOException {
        byte[] r3 = new byte[5];
        int r4 = getSize();
        String r5 = Integer.toString(r4);
        int r6 = 0;
        int r7 = 0;
    L4:
        if (r7 >= (5 - r5.length())) goto L6;
        r3[r7] = 48;
        r7 = r7 + 1;
        goto L4
    L6:
        int r8 = 5 - r5.length();
        int r9 = 0;
    L8:
        if (r9 >= r5.length()) goto L10;
        r3[r9 + r8] = (byte) r5.charAt(r9);
        r9 = r9 + 1;
        goto L8
    L10:
        r10.write(r3, 0, 5);
        if (r4 <= 0) goto L21;
        String r11 = writeString();
        byte[] r12 = new byte[r11.length()];
    L14:
        if (r6 >= r11.length()) goto L16;
        r12[r6] = (byte) r11.charAt(r6);
        r6 = r6 + 1;
        goto L14
    L16:
        r10.write(r12);
        return;
    }

    public FieldFrameBodyIMG(FieldFrameBodyIMG r5) {
        super(r5);
        this.images = new ArrayList();
        int r3 = 0;
    L4:
        if (r3 >= r5.images.size()) goto L6;
        Lyrics3Image r4 = r5.images.get(r3);
        this.images.add(new Lyrics3Image(r4));
        r3 = r3 + 1;
        goto L4
    }

    public FieldFrameBodyIMG(String r3) {
        this.images = new ArrayList();
        readString(r3);
    }

    public FieldFrameBodyIMG(Lyrics3Image r3) {
        ArrayList<Lyrics3Image> r4 = new ArrayList();
        this.images = r4;
        r4.add(r3);
    }

    public FieldFrameBodyIMG(ByteBuffer r3) throws InvalidTagException {
        this.images = new ArrayList();
        read(r3);
    }
}
