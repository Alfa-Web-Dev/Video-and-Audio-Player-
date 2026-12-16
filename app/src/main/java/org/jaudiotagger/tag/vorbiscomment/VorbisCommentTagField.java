package org.jaudiotagger.tag.vorbiscomment;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.TagTextField;

/* JADX INFO: loaded from: classes6.dex */
public class VorbisCommentTagField implements TagTextField {
    private static final String ERRONEOUS_ID = "ERRONEOUS";
    private boolean common;
    private String content;
    private String id;

    public VorbisCommentTagField(byte[] r3) throws UnsupportedEncodingException {
        String r4 = new String(r3, "UTF-8");
        int r5 = r4.indexOf("=");
        if (r5 != (-1)) goto L5;
        this.id = ERRONEOUS_ID;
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
        if (this.id.equals(VorbisCommentFieldKey.TITLE.getFieldName()) == false) goto L5;
    L20:
        boolean r3 = true;
    L21:
        this.common = r3;
        return;
    L5:
        if (this.id.equals(VorbisCommentFieldKey.ALBUM.getFieldName()) == true) goto L20;
        if (this.id.equals(VorbisCommentFieldKey.ARTIST.getFieldName()) == true) goto L20;
        if (this.id.equals(VorbisCommentFieldKey.GENRE.getFieldName()) == true) goto L20;
        if (this.id.equals(VorbisCommentFieldKey.TRACKNUMBER.getFieldName()) == true) goto L20;
        if (this.id.equals(VorbisCommentFieldKey.DATE.getFieldName()) == true) goto L20;
        if (this.id.equals(VorbisCommentFieldKey.DESCRIPTION.getFieldName()) == true) goto L20;
        if (this.id.equals(VorbisCommentFieldKey.COMMENT.getFieldName()) == true) goto L20;
        r3 = false;
        goto L21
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
        return StandardCharsets.UTF_8;
    }

    @Override // org.jaudiotagger.tag.TagField
    public String getId() {
        return this.id;
    }

    @Override // org.jaudiotagger.tag.TagField
    public byte[] getRawContent() throws UnsupportedEncodingException {
        byte[] r3 = this.id.getBytes(StandardCharsets.ISO_8859_1);
        byte[] r4 = this.content.getBytes(StandardCharsets.UTF_8);
        byte[] r5 = new byte[(r3.length + 5) + r4.length];
        int r6 = (r3.length + 1) + r4.length;
        copy(new byte[]{(byte) (r6 & 255), (byte) ((65280 & r6) >> 8), (byte) ((16711680 & r6) >> 16), (byte) (((-16777216) & r6) >> 24)}, r5, 0);
        copy(r3, r5, 4);
        int r7 = r3.length;
        r5[4 + r7] = 61;
        copy(r4, r5, r7 + 5);
        return r5;
    }

    @Override // org.jaudiotagger.tag.TagField
    public boolean isBinary() {
        return false;
    }

    @Override // org.jaudiotagger.tag.TagField
    public boolean isCommon() {
        return this.common;
    }

    @Override // org.jaudiotagger.tag.TagField
    public boolean isEmpty() {
        return this.content.equals("");
    }

    @Override // org.jaudiotagger.tag.TagTextField
    public void setContent(String r3) {
        this.content = r3;
    }

    @Override // org.jaudiotagger.tag.TagTextField
    public void setEncoding(Charset r3) {
        if (StandardCharsets.UTF_8.equals(r3) == false) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException("The encoding of OggTagFields cannot be changed.(specified to be UTF-8)");
    }

    @Override // org.jaudiotagger.tag.TagField
    public String toString() {
        return getContent();
    }

    @Override // org.jaudiotagger.tag.TagField
    public void isBinary(boolean r3) {
        if (r3 == true) goto L5;
        return;
    L5:
        throw new UnsupportedOperationException("OggTagFields cannot be changed to binary.\nbinary data should be stored elsewhere according to Vorbis_I_spec.");
    }

    public VorbisCommentTagField(String r3, String r4) {
        this.id = r3.toUpperCase();
        this.content = r4;
        checkCommon();
    }
}
