package org.jaudiotagger.tag.lyrics3;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.ListIterator;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.datatype.AbstractDataType;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractLyrics3v2FieldFrameBody extends AbstractTagFrameBody {
    public AbstractLyrics3v2FieldFrameBody() {
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagItem
    public void read(ByteBuffer r5) throws InvalidTagException {
        int r3 = getSize();
        byte[] r4 = new byte[r3];
        r5.get(r4);
        ListIterator<AbstractDataType> r6 = this.objectList.listIterator();
        int r7 = 0;
    L4:
        if (r6.hasNext() == false) goto L10;
        if (r7 > (r3 - 1)) goto L9;
        AbstractDataType r8 = r6.next();
        r8.readByteArray(r4, r7);
        r7 = r7 + r8.getSize();
        goto L4
    L9:
        throw new InvalidTagException("Invalid size for Frame Body");
    }

    protected int readHeader(RandomAccessFile r4) throws InvalidTagException, IOException {
        byte[] r3 = new byte[5];
        r4.read(r3, 0, 5);
        int r5 = Integer.parseInt(new String(r3, 0, 5));
        if (r5 == 0) goto L5;
    L9:
        return r5;
    L5:
        if (TagOptionSingleton.getInstance().isLyrics3KeepEmptyFieldIfRead() == true) goto L9;
        throw new InvalidTagException("Lyircs3v2 Field has size of zero.");
    }

    public void write(RandomAccessFile r3) throws IOException {
        ListIterator<AbstractDataType> r4 = this.objectList.listIterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r3.write(r4.next().writeByteArray());
        goto L4
    }

    protected void writeHeader(RandomAccessFile r6, int r7) throws IOException {
        byte[] r3 = new byte[5];
        String r4 = Integer.toString(getSize());
        int r5 = 0;
        int r8 = 0;
    L4:
        if (r8 >= (5 - r4.length())) goto L6;
        r3[r8] = 48;
        r8 = r8 + 1;
        goto L4
    L6:
        int r9 = 5 - r4.length();
    L8:
        if (r5 >= r4.length()) goto L10;
        r3[r5 + r9] = (byte) r4.charAt(r5);
        r5 = r5 + 1;
        goto L8
    L10:
        r6.write(r3);
    }

    public AbstractLyrics3v2FieldFrameBody(AbstractLyrics3v2FieldFrameBody r3) {
        super(r3);
    }
}
