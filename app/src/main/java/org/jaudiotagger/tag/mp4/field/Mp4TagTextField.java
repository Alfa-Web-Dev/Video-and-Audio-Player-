package org.jaudiotagger.tag.mp4.field;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import org.jaudiotagger.audio.mp4.atom.Mp4BoxHeader;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.TagTextField;
import org.jaudiotagger.tag.mp4.Mp4TagField;
import org.jaudiotagger.tag.mp4.atom.Mp4DataBox;

/* JADX INFO: loaded from: classes6.dex */
public class Mp4TagTextField extends Mp4TagField implements TagTextField {
    protected String content;
    protected int dataSize;

    public Mp4TagTextField(String r3, ByteBuffer r4) throws UnsupportedEncodingException {
        super(r3, r4);
    }

    @Override // org.jaudiotagger.tag.mp4.Mp4TagField
    protected void build(ByteBuffer r3) throws UnsupportedEncodingException {
        Mp4BoxHeader r4 = new Mp4BoxHeader(r3);
        Mp4DataBox r5 = new Mp4DataBox(r4, r3);
        this.dataSize = r4.getDataLength();
        this.content = r5.getContent();
    }

    @Override // org.jaudiotagger.tag.TagField
    public void copyContent(TagField r3) {
        if ((r3 instanceof Mp4TagTextField) == false) goto L6;
        this.content = ((Mp4TagTextField) r3).getContent();
        return;
    }

    @Override // org.jaudiotagger.tag.TagTextField
    public String getContent() {
        return this.content;
    }

    @Override // org.jaudiotagger.tag.mp4.Mp4TagField
    protected byte[] getDataBytes() throws UnsupportedEncodingException {
        return this.content.getBytes(getEncoding());
    }

    @Override // org.jaudiotagger.tag.TagTextField
    public Charset getEncoding() {
        return StandardCharsets.UTF_8;
    }

    @Override // org.jaudiotagger.tag.mp4.Mp4TagField
    public Mp4FieldType getFieldType() {
        return Mp4FieldType.TEXT;
    }

    @Override // org.jaudiotagger.tag.TagField
    public boolean isBinary() {
        return false;
    }

    @Override // org.jaudiotagger.tag.TagField
    public boolean isEmpty() {
        return this.content.trim().equals("");
    }

    @Override // org.jaudiotagger.tag.TagTextField
    public void setContent(String r3) {
        this.content = r3;
    }

    @Override // org.jaudiotagger.tag.TagTextField
    public void setEncoding(Charset r3) {
    }

    @Override // org.jaudiotagger.tag.TagField
    public String toString() {
        return this.content;
    }

    public Mp4TagTextField(String r3, String r4) {
        super(r3);
        this.content = r4;
    }
}
