package org.jaudiotagger.tag.mp4.field;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.mp4.atom.Mp4BoxHeader;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.mp4.Mp4TagField;

/* JADX INFO: loaded from: classes6.dex */
public class Mp4TagRawBinaryField extends Mp4TagField {
    protected byte[] dataBytes;
    protected int dataSize;

    public Mp4TagRawBinaryField(Mp4BoxHeader r3, ByteBuffer r4) throws UnsupportedEncodingException {
        super(r3.getId());
        this.dataSize = r3.getDataLength();
        build(r4);
    }

    @Override // org.jaudiotagger.tag.mp4.Mp4TagField
    protected void build(ByteBuffer r4) {
        this.dataBytes = new byte[this.dataSize];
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
        throw new UnsupportedOperationException("not done");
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

    @Override // org.jaudiotagger.tag.mp4.Mp4TagField, org.jaudiotagger.tag.TagField
    public byte[] getRawContent() throws UnsupportedEncodingException {
        Mp4TagField.logger.fine("Getting Raw data for:" + getId());
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();     // Catch: IOException -> L5
        r3.write(Utils.getSizeBEInt32(this.dataSize + 8));     // Catch: IOException -> L5
        r3.write(getId().getBytes(StandardCharsets.ISO_8859_1));     // Catch: IOException -> L5
        r3.write(this.dataBytes);     // Catch: IOException -> L5
        return r3.toByteArray();
    L5:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @Override // org.jaudiotagger.tag.TagField
    public boolean isBinary() {
        return true;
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
}
