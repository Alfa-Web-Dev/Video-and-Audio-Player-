package org.jaudiotagger.tag.mp4.field;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import org.jaudiotagger.audio.mp4.atom.Mp4BoxHeader;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.mp4.Mp4TagField;

/* JADX INFO: loaded from: classes6.dex */
public class Mp4TagBinaryField extends Mp4TagField {
    protected byte[] dataBytes;
    protected int dataSize;
    protected boolean isBinary;

    public Mp4TagBinaryField(String r3) {
        super(r3);
        this.isBinary = false;
    }

    @Override // org.jaudiotagger.tag.mp4.Mp4TagField
    protected void build(ByteBuffer r4) {
        this.dataSize = new Mp4BoxHeader(r4).getDataLength();
        r4.position(r4.position() + 8);
        this.dataBytes = new byte[this.dataSize - 8];
        int r3 = 0;
    L3:
        byte[] r5 = this.dataBytes;
        if (r3 >= r5.length) goto L6;
        r5[r3] = r4.get();
        r3 = r3 + 1;
        goto L3
    }

    @Override // org.jaudiotagger.tag.TagField
    public void copyContent(TagField r3) {
        if ((r3 instanceof Mp4TagBinaryField) == false) goto L6;
        this.dataBytes = ((Mp4TagBinaryField) r3).getData();
        this.isBinary = r3.isBinary();
        return;
    }

    public byte[] getData() {
        return this.dataBytes;
    }

    @Override // org.jaudiotagger.tag.mp4.Mp4TagField
    protected byte[] getDataBytes() throws UnsupportedEncodingException {
        return this.dataBytes;
    }

    public int getDataSize() {
        return this.dataSize;
    }

    @Override // org.jaudiotagger.tag.mp4.Mp4TagField
    public Mp4FieldType getFieldType() {
        return Mp4FieldType.IMPLICIT;
    }

    @Override // org.jaudiotagger.tag.TagField
    public boolean isBinary() {
        return this.isBinary;
    }

    @Override // org.jaudiotagger.tag.TagField
    public boolean isEmpty() {
        if (this.dataBytes.length != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public void setData(byte[] r3) {
        this.dataBytes = r3;
    }

    public Mp4TagBinaryField(String r3, byte[] r4) {
        super(r3);
        this.isBinary = false;
        this.dataBytes = r4;
    }

    public Mp4TagBinaryField(String r3, ByteBuffer r4) throws UnsupportedEncodingException {
        super(r3, r4);
        this.isBinary = false;
    }
}
