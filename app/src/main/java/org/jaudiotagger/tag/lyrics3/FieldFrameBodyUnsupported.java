package org.jaudiotagger.tag.lyrics3;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.jaudiotagger.tag.InvalidTagException;

/* JADX INFO: loaded from: classes5.dex */
public class FieldFrameBodyUnsupported extends AbstractLyrics3v2FieldFrameBody {
    private byte[] value;

    public FieldFrameBodyUnsupported() {
        this.value = null;
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public boolean equals(Object r4) {
        if ((r4 instanceof FieldFrameBodyUnsupported) == true) goto L6;
        return false;
    L6:
        if (Arrays.equals(this.value, ((FieldFrameBodyUnsupported) r4).value) == true) goto L8;
    L11:
        return false;
    L8:
        if (super.equals(r4) == false) goto L11;
        return true;
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagItem
    public String getIdentifier() {
        return "ZZZ";
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public boolean isSubsetOf(Object r5) {
        if ((r5 instanceof FieldFrameBodyUnsupported) == true) goto L5;
        return false;
    L5:
        String r3 = new String(this.value);
        if (new String(((FieldFrameBodyUnsupported) r5).value).contains(r3) == true) goto L8;
    L11:
        return false;
    L8:
        if (super.isSubsetOf(r5) == false) goto L11;
        return true;
    }

    @Override // org.jaudiotagger.tag.lyrics3.AbstractLyrics3v2FieldFrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public void read(ByteBuffer r5) throws InvalidTagException {
        byte[] r3 = new byte[5];
        r5.get(r3, 0, 5);
        byte[] r4 = new byte[Integer.parseInt(new String(r3, 0, 5))];
        this.value = r4;
        r5.get(r4);
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    protected void setupObjectList() {
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    public String toString() {
        return getIdentifier() + " : " + new String(this.value);
    }

    @Override // org.jaudiotagger.tag.lyrics3.AbstractLyrics3v2FieldFrameBody
    public void write(RandomAccessFile r7) throws IOException {
        byte[] r3 = new byte[5];
        String r4 = Integer.toString(this.value.length);
        int r5 = 0;
        int r6 = 0;
    L4:
        if (r6 >= (5 - r4.length())) goto L6;
        r3[r6] = 48;
        r6 = r6 + 1;
        goto L4
    L6:
        int r8 = 5 - r4.length();
    L8:
        if (r5 >= r4.length()) goto L10;
        r3[r5 + r8] = (byte) r4.charAt(r5);
        r5 = r5 + 1;
        goto L8
    L10:
        r7.write(r3);
        r7.write(this.value);
    }

    public FieldFrameBodyUnsupported(FieldFrameBodyUnsupported r3) {
        super(r3);
        this.value = null;
        this.value = (byte[]) r3.value.clone();
    }

    public FieldFrameBodyUnsupported(byte[] r3) {
        this.value = r3;
    }

    public FieldFrameBodyUnsupported(ByteBuffer r3) throws InvalidTagException {
        this.value = null;
        read(r3);
    }
}
