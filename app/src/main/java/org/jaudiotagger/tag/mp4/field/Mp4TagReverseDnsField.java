package org.jaudiotagger.tag.mp4.field;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.mp4.atom.Mp4BoxHeader;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.TagTextField;
import org.jaudiotagger.tag.mp4.Mp4FieldKey;
import org.jaudiotagger.tag.mp4.Mp4TagField;
import org.jaudiotagger.tag.mp4.atom.Mp4DataBox;
import org.jaudiotagger.tag.mp4.atom.Mp4MeanBox;
import org.jaudiotagger.tag.mp4.atom.Mp4NameBox;

/* JADX INFO: loaded from: classes6.dex */
public class Mp4TagReverseDnsField extends Mp4TagField implements TagTextField {
    public static final String IDENTIFIER = "----";
    protected String content;
    protected int dataSize;
    private String descriptor;
    private String issuer;

    public Mp4TagReverseDnsField(Mp4BoxHeader r3, ByteBuffer r4) throws UnsupportedEncodingException {
        super(r3, r4);
    }

    @Override // org.jaudiotagger.tag.mp4.Mp4TagField
    protected void build(ByteBuffer r5) throws UnsupportedEncodingException {
        Mp4BoxHeader r3 = new Mp4BoxHeader(r5);
        setIssuer(new Mp4MeanBox(r3, r5).getIssuer());
        r5.position(r5.position() + r3.getDataLength());
        Mp4BoxHeader r4 = new Mp4BoxHeader(r5);
        setDescriptor(new Mp4NameBox(r4, r5).getName());
        r5.position(r5.position() + r4.getDataLength());
        if (this.parentHeader.getDataLength() != (r3.getLength() + r4.getLength())) goto L6;
        this.id = "----:" + this.issuer + ":" + this.descriptor;
        setContent("");
        Mp4TagField.logger.warning(ErrorMessage.MP4_REVERSE_DNS_FIELD_HAS_NO_DATA.getMsg(new Object[]{this.id}));
        return;
    L6:
        Mp4BoxHeader r6 = new Mp4BoxHeader(r5);
        setContent(new Mp4DataBox(r6, r5).getContent());
        r5.position(r5.position() + r6.getDataLength());
        this.id = "----:" + this.issuer + ":" + this.descriptor;
    }

    @Override // org.jaudiotagger.tag.TagField
    public void copyContent(TagField r3) {
        if ((r3 instanceof Mp4TagReverseDnsField) == false) goto L6;
        Mp4TagReverseDnsField r4 = (Mp4TagReverseDnsField) r3;
        this.issuer = r4.getIssuer();
        this.descriptor = r4.getDescriptor();
        this.content = r4.getContent();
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

    public String getDescriptor() {
        return this.descriptor;
    }

    @Override // org.jaudiotagger.tag.TagTextField
    public Charset getEncoding() {
        return StandardCharsets.UTF_8;
    }

    @Override // org.jaudiotagger.tag.mp4.Mp4TagField
    public Mp4FieldType getFieldType() {
        return Mp4FieldType.TEXT;
    }

    public String getIssuer() {
        return this.issuer;
    }

    @Override // org.jaudiotagger.tag.mp4.Mp4TagField, org.jaudiotagger.tag.TagField
    public byte[] getRawContent() throws UnsupportedEncodingException {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();     // Catch: IOException -> L5
        byte[] r4 = this.issuer.getBytes(getEncoding());     // Catch: IOException -> L5
        r3.write(Utils.getSizeBEInt32(r4.length + 12));     // Catch: IOException -> L5
        Charset r5 = StandardCharsets.ISO_8859_1;     // Catch: IOException -> L5
        r3.write(Mp4MeanBox.IDENTIFIER.getBytes(r5));     // Catch: IOException -> L5
        r3.write(new byte[]{0, 0, 0, 0});     // Catch: IOException -> L5
        r3.write(r4);     // Catch: IOException -> L5
        byte[] r6 = this.descriptor.getBytes(getEncoding());     // Catch: IOException -> L5
        r3.write(Utils.getSizeBEInt32(r6.length + 12));     // Catch: IOException -> L5
        r3.write("name".getBytes(r5));     // Catch: IOException -> L5
        r3.write(new byte[]{0, 0, 0, 0});     // Catch: IOException -> L5
        r3.write(r6);     // Catch: IOException -> L5
        if (this.content.length() <= 0) goto L7;
        r3.write(getRawContentDataOnly());     // Catch: IOException -> L5
    L7:
        ByteArrayOutputStream r7 = new ByteArrayOutputStream();     // Catch: IOException -> L5
        r7.write(Utils.getSizeBEInt32(r3.size() + 8));     // Catch: IOException -> L5
        r7.write("----".getBytes(r5));     // Catch: IOException -> L5
        r7.write(r3.toByteArray());     // Catch: IOException -> L5
        return r7.toByteArray();
    L5:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @Override // org.jaudiotagger.tag.mp4.Mp4TagField
    public byte[] getRawContentDataOnly() throws UnsupportedEncodingException {
        Mp4TagField.logger.fine("Getting Raw data for:" + getId());
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();     // Catch: IOException -> L5
        byte[] r4 = this.content.getBytes(getEncoding());     // Catch: IOException -> L5
        r3.write(Utils.getSizeBEInt32(r4.length + 16));     // Catch: IOException -> L5
        r3.write("data".getBytes(StandardCharsets.ISO_8859_1));     // Catch: IOException -> L5
        r3.write(new byte[]{0});     // Catch: IOException -> L5
        r3.write(new byte[]{0, 0, (byte) getFieldType().getFileClassId()});     // Catch: IOException -> L5
        r3.write(new byte[]{0, 0, 0, 0});     // Catch: IOException -> L5
        r3.write(r4);     // Catch: IOException -> L5
        return r3.toByteArray();
    L5:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @Override // org.jaudiotagger.tag.TagField
    public boolean isBinary() {
        return false;
    }

    @Override // org.jaudiotagger.tag.TagField
    public boolean isEmpty() {
        return "".equals(this.content.trim());
    }

    @Override // org.jaudiotagger.tag.TagTextField
    public void setContent(String r3) {
        this.content = r3;
    }

    public void setDescriptor(String r3) {
        this.descriptor = r3;
    }

    @Override // org.jaudiotagger.tag.TagTextField
    public void setEncoding(Charset r3) {
    }

    public void setIssuer(String r3) {
        this.issuer = r3;
    }

    @Override // org.jaudiotagger.tag.TagField
    public String toString() {
        return this.content;
    }

    public Mp4TagReverseDnsField(Mp4FieldKey r3, String r4) {
        super(r3.getFieldName());
        this.issuer = r3.getIssuer();
        this.descriptor = r3.getIdentifier();
        this.content = r4;
    }

    public Mp4TagReverseDnsField(String r3, String r4, String r5, String r6) {
        super(r3);
        this.issuer = r4;
        this.descriptor = r5;
        this.content = r6;
    }
}
