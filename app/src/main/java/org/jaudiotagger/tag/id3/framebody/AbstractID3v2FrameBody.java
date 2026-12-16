package org.jaudiotagger.tag.id3.framebody;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;
import org.jaudiotagger.audio.mp3.MP3File;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.InvalidFrameException;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.AbstractDataType;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;
import org.jaudiotagger.tag.id3.AbstractTagItem;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractID3v2FrameBody extends AbstractTagFrameBody {
    protected static final String TYPE_BODY = "body";
    private int size;

    protected AbstractID3v2FrameBody() {
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody
    public void createStructure() {
        MP3File.getStructureFormatter().openHeadingElement("body", "");
        Iterator<AbstractDataType> r3 = this.objectList.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r3.next().createStructure();
        goto L4
    L6:
        MP3File.getStructureFormatter().closeHeadingElement("body");
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public boolean equals(Object r3) {
        if ((r3 instanceof AbstractID3v2FrameBody) == true) goto L5;
        return false;
    L5:
        if (super.equals(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagItem
    public abstract String getIdentifier();

    @Override // org.jaudiotagger.tag.id3.AbstractTagFrameBody, org.jaudiotagger.tag.id3.AbstractTagItem
    public int getSize() {
        return this.size;
    }

    @Override // org.jaudiotagger.tag.id3.AbstractTagItem
    public void read(ByteBuffer r8) throws InvalidTagException {
        int r3 = getSize();
        AbstractTagItem.logger.config("Reading body for" + getIdentifier() + ":" + r3);
        byte[] r4 = new byte[r3];
        r8.get(r4);
        Iterator<AbstractDataType> r9 = this.objectList.iterator();
        int r5 = 0;
    L4:
        if (r9.hasNext() == false) goto L14;
        AbstractDataType r6 = r9.next();
        AbstractTagItem.logger.finest("offset:" + r5);
        if (r5 > r3) goto L12;
        r6.readByteArray(r4, r5);     // Catch: InvalidDataTypeException -> L9
        r5 = r5 + r6.getSize();
    L9:
        e = move-exception;
        AbstractTagItem.logger.warning("Problem reading datatype within Frame Body:" + e.getMessage());
        throw e;
    L12:
        AbstractTagItem.logger.warning("Invalid Size for FrameBody");
        throw new InvalidFrameException("Invalid size for Frame Body");
    }

    public void setSize(int r3) {
        this.size = r3;
    }

    public void write(ByteArrayOutputStream r4) {
        AbstractTagItem.logger.config("Writing frame body for" + getIdentifier() + ":Est Size:" + this.size);
        Iterator<AbstractDataType> r3 = this.objectList.iterator();
    L4:
        if (r3.hasNext() == false) goto L12;
        byte[] r5 = r3.next().writeByteArray();
        if (r5 == null) goto L4;
        r4.write(r5);     // Catch: IOException -> L9
    L9:
        e = move-exception;
        throw new RuntimeException(e);
    L12:
        setSize();
        AbstractTagItem.logger.config("Written frame body for" + getIdentifier() + ":Real Size:" + this.size);
    }

    protected AbstractID3v2FrameBody(AbstractID3v2FrameBody r3) {
        super(r3);
    }

    public void setSize() {
        this.size = 0;
        Iterator<AbstractDataType> r3 = this.objectList.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        this.size += r3.next().getSize();
        goto L4
    }

    protected AbstractID3v2FrameBody(ByteBuffer r3, int r4) throws InvalidTagException {
        setSize(r4);
        read(r3);
    }
}
