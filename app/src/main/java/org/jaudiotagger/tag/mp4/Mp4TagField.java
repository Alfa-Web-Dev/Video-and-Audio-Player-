package org.jaudiotagger.tag.mp4;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.logging.Logger;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.mp4.atom.Mp4BoxHeader;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.mp4.field.Mp4FieldType;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Mp4TagField implements TagField {
    public static Logger logger;
    protected String id;
    protected Mp4BoxHeader parentHeader;

    static {
        logger = Logger.getLogger("org.jaudiotagger.tag.mp4");
    }

    protected Mp4TagField(String r3) {
        this.id = r3;
    }

    protected abstract void build(ByteBuffer r3) throws UnsupportedEncodingException;

    protected abstract byte[] getDataBytes() throws UnsupportedEncodingException;

    public abstract Mp4FieldType getFieldType();

    @Override // org.jaudiotagger.tag.TagField
    public String getId() {
        return this.id;
    }

    protected byte[] getIdBytes() {
        return getId().getBytes(StandardCharsets.ISO_8859_1);
    }

    @Override // org.jaudiotagger.tag.TagField
    public byte[] getRawContent() throws UnsupportedEncodingException {
        logger.fine("Getting Raw data for:" + getId());
        byte[] r3 = getRawContentDataOnly();     // Catch: IOException -> L5
        ByteArrayOutputStream r4 = new ByteArrayOutputStream();     // Catch: IOException -> L5
        r4.write(Utils.getSizeBEInt32(r3.length + 8));     // Catch: IOException -> L5
        r4.write(getId().getBytes(StandardCharsets.ISO_8859_1));     // Catch: IOException -> L5
        r4.write(r3);     // Catch: IOException -> L5
        return r4.toByteArray();
    L5:
        e = move-exception;
        throw new RuntimeException(e);
    }

    public byte[] getRawContentDataOnly() throws UnsupportedEncodingException {
        logger.fine("Getting Raw data for:" + getId());
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();     // Catch: IOException -> L5
        byte[] r4 = getDataBytes();     // Catch: IOException -> L5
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
    public void isBinary(boolean r3) {
    }

    @Override // org.jaudiotagger.tag.TagField
    public boolean isCommon() {
        if (this.id.equals(Mp4FieldKey.ARTIST.getFieldName()) == false) goto L5;
        return true;
    L5:
        if (this.id.equals(Mp4FieldKey.ALBUM.getFieldName()) == false) goto L7;
        return true;
    L7:
        if (this.id.equals(Mp4FieldKey.TITLE.getFieldName()) == false) goto L9;
        return true;
    L9:
        if (this.id.equals(Mp4FieldKey.TRACK.getFieldName()) == false) goto L11;
        return true;
    L11:
        if (this.id.equals(Mp4FieldKey.DAY.getFieldName()) == false) goto L13;
        return true;
    L13:
        if (this.id.equals(Mp4FieldKey.COMMENT.getFieldName()) == false) goto L15;
        return true;
    L15:
        if (this.id.equals(Mp4FieldKey.GENRE.getFieldName()) == true) goto L26;
        return false;
    L26:
        return true;
    }

    protected Mp4TagField(ByteBuffer r3) throws UnsupportedEncodingException {
        build(r3);
    }

    protected Mp4TagField(Mp4BoxHeader r3, ByteBuffer r4) throws UnsupportedEncodingException {
        this.parentHeader = r3;
        build(r4);
    }

    protected Mp4TagField(String r3, ByteBuffer r4) throws UnsupportedEncodingException {
        this(r3);
        build(r4);
    }
}
