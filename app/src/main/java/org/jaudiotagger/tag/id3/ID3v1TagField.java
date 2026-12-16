package org.jaudiotagger.tag.id3;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.TagTextField;

/* JADX INFO: loaded from: classes5.dex */
public class ID3v1TagField implements TagTextField {
    private boolean common;
    private String content;
    private String id;

    public ID3v1TagField(byte[] r3) throws UnsupportedEncodingException {
        String r4 = new String(r3, StandardCharsets.ISO_8859_1);
        int r5 = r4.indexOf(61);
        if (r5 != (-1)) goto L5;
        this.id = "ERRONEOUS";
        this.content = r4;
    L9:
        checkCommon();
        return;
    L5:
        this.id = r4.substring(0, r5).toUpperCase();
        if (r4.length() <= r5) goto L8;
        this.content = r4.substring(r5 + 1);
        goto L9
    L8:
        this.content = "";
        goto L9
    }

    private void checkCommon() {
        if (this.id.equals(ID3v1FieldKey.TITLE.name()) == false) goto L5;
    L18:
        boolean r3 = true;
    L19:
        this.common = r3;
        return;
    L5:
        if (this.id.equals(ID3v1FieldKey.ALBUM.name()) == true) goto L18;
        if (this.id.equals(ID3v1FieldKey.ARTIST.name()) == true) goto L18;
        if (this.id.equals(ID3v1FieldKey.GENRE.name()) == true) goto L18;
        if (this.id.equals(ID3v1FieldKey.YEAR.name()) == true) goto L18;
        if (this.id.equals(ID3v1FieldKey.COMMENT.name()) == true) goto L18;
        if (this.id.equals(ID3v1FieldKey.TRACK.name()) == true) goto L18;
        r3 = false;
        goto L19
    }

    protected void copy(byte[] r3, byte[] r4, int r5) {
        System.arraycopy(r3, 0, r4, r5, r3.length);
    }

    @Override // org.jaudiotagger.tag.TagField
    public void copyContent(TagField r3) {
        if ((r3 instanceof TagTextField) == false) goto L6;
        this.content = ((TagTextField) r3).getContent();
        return;
    }

    @Override // org.jaudiotagger.tag.TagTextField
    public String getContent() {
        return this.content;
    }

    @Override // org.jaudiotagger.tag.TagTextField
    public Charset getEncoding() {
        return StandardCharsets.ISO_8859_1;
    }

    @Override // org.jaudiotagger.tag.TagField
    public String getId() {
        return this.id;
    }

    @Override // org.jaudiotagger.tag.TagField
    public byte[] getRawContent() throws UnsupportedEncodingException {
        String r3 = this.id;
        Charset r4 = StandardCharsets.ISO_8859_1;
        byte[] r5 = r3.getBytes(r4);
        byte[] r6 = this.content.getBytes(r4);
        byte[] r7 = new byte[(r5.length + 5) + r6.length];
        int r8 = (r5.length + 1) + r6.length;
        copy(new byte[]{(byte) (r8 & 255), (byte) ((65280 & r8) >> 8), (byte) ((16711680 & r8) >> 16), (byte) (((-16777216) & r8) >> 24)}, r7, 0);
        copy(r5, r7, 4);
        int r9 = r5.length;
        r7[4 + r9] = 61;
        copy(r6, r7, r9 + 5);
        return r7;
    }

    @Override // org.jaudiotagger.tag.TagField
    public void isBinary(boolean r3) {
    }

    @Override // org.jaudiotagger.tag.TagField
    public boolean isCommon() {
        return this.common;
    }

    @Override // org.jaudiotagger.tag.TagField
    public boolean isEmpty() {
        return "".equals(this.content);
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
        return getContent();
    }

    @Override // org.jaudiotagger.tag.TagField
    public boolean isBinary() {
        return false;
    }

    public ID3v1TagField(String r3, String r4) {
        this.id = r3.toUpperCase();
        this.content = r4;
        checkCommon();
    }
}
