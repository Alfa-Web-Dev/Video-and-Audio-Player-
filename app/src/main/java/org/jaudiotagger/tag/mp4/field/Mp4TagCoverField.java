package org.jaudiotagger.tag.mp4.field;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import org.jaudiotagger.audio.mp4.atom.Mp4BoxHeader;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.id3.valuepair.ImageFormats;
import org.jaudiotagger.tag.mp4.Mp4FieldKey;
import org.jaudiotagger.tag.mp4.Mp4TagField;

/* JADX INFO: loaded from: classes6.dex */
public class Mp4TagCoverField extends Mp4TagBinaryField {
    private int dataAndHeaderSize;
    private Mp4FieldType imageType;

    public Mp4TagCoverField() {
        super(Mp4FieldKey.ARTWORK.getFieldName());
    }

    public static String getMimeTypeForImageType(Mp4FieldType r3) {
        if (r3 != Mp4FieldType.COVERART_PNG) goto L7;
        return "image/png";
    L7:
        if (r3 != Mp4FieldType.COVERART_JPEG) goto L11;
        return "image/jpeg";
    L11:
        if (r3 != Mp4FieldType.COVERART_GIF) goto L15;
        return ImageFormats.MIME_TYPE_GIF;
    L15:
        if (r3 != Mp4FieldType.COVERART_BMP) goto L18;
        return "image/bmp";
    L18:
        return null;
    }

    @Override // org.jaudiotagger.tag.mp4.field.Mp4TagBinaryField, org.jaudiotagger.tag.mp4.Mp4TagField
    protected void build(ByteBuffer r5) {
        Mp4BoxHeader r3 = new Mp4BoxHeader(r5);
        this.dataSize = r3.getDataLength();
        this.dataAndHeaderSize = r3.getLength();
        r5.position(r5.position() + 8);
        byte[] r4 = new byte[this.dataSize - 8];
        this.dataBytes = r4;
        r5.get(r4, 0, r4.length);
        int r6 = r5.position();
        if ((r5.position() + 8) > r5.limit()) goto L10;
        Mp4BoxHeader r7 = new Mp4BoxHeader(r5);
        if (r7.getId().equals("name") == false) goto L8;
        this.dataSize += r7.getDataLength();
        this.dataAndHeaderSize += r7.getLength();
        return;
    L8:
        r5.position(r6);
        return;
    }

    public int getDataAndHeaderSize() {
        return this.dataAndHeaderSize;
    }

    @Override // org.jaudiotagger.tag.mp4.field.Mp4TagBinaryField, org.jaudiotagger.tag.mp4.Mp4TagField
    public Mp4FieldType getFieldType() {
        return this.imageType;
    }

    @Override // org.jaudiotagger.tag.mp4.field.Mp4TagBinaryField, org.jaudiotagger.tag.TagField
    public boolean isBinary() {
        return true;
    }

    @Override // org.jaudiotagger.tag.TagField
    public String toString() {
        return this.imageType + ":" + this.dataBytes.length + "bytes";
    }

    public Mp4TagCoverField(ByteBuffer r3, Mp4FieldType r4) throws UnsupportedEncodingException {
        super(Mp4FieldKey.ARTWORK.getFieldName(), r3);
        this.imageType = r4;
        if (Mp4FieldType.isCoverArtType(r4) == true) goto L6;
        Mp4TagField.logger.warning(ErrorMessage.MP4_IMAGE_FORMAT_IS_NOT_TO_EXPECTED_TYPE.getMsg(new Object[]{r4}));
        return;
    }

    public Mp4TagCoverField(byte[] r3) {
        super(Mp4FieldKey.ARTWORK.getFieldName(), r3);
        if (ImageFormats.binaryDataIsPngFormat(r3) == false) goto L7;
        this.imageType = Mp4FieldType.COVERART_PNG;
        return;
    L7:
        if (ImageFormats.binaryDataIsJpgFormat(r3) == false) goto L11;
        this.imageType = Mp4FieldType.COVERART_JPEG;
        return;
    L11:
        if (ImageFormats.binaryDataIsGifFormat(r3) == false) goto L15;
        this.imageType = Mp4FieldType.COVERART_GIF;
        return;
    L15:
        if (ImageFormats.binaryDataIsBmpFormat(r3) == false) goto L18;
        this.imageType = Mp4FieldType.COVERART_BMP;
        return;
    L18:
        Mp4TagField.logger.warning(ErrorMessage.GENERAL_UNIDENITIFED_IMAGE_FORMAT.getMsg());
        this.imageType = Mp4FieldType.COVERART_PNG;
    }
}
