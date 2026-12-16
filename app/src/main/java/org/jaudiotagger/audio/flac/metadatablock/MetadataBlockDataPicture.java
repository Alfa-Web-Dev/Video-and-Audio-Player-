package org.jaudiotagger.audio.flac.metadatablock;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.logging.Logger;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.tag.FieldKey;
import org.jaudiotagger.tag.InvalidFrameException;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.reference.PictureTypes;

/* JADX INFO: loaded from: classes7.dex */
public class MetadataBlockDataPicture implements MetadataBlockData, TagField {
    public static final String IMAGE_IS_URL = "-->";
    public static Logger logger;
    private int colourDepth;
    private String description;
    private int height;
    private byte[] imageData;
    private int indexedColouredCount;
    private int lengthOfPictureInBytes;
    private String mimeType;
    private int pictureType;
    private int width;

    static {
        logger = Logger.getLogger("org.jaudiotagger.audio.flac.MetadataBlockDataPicture");
    }

    public MetadataBlockDataPicture(ByteBuffer r3) throws IOException, InvalidFrameException {
        this.mimeType = "";
        initFromByteBuffer(r3);
    }

    private String getString(ByteBuffer r3, int r4, String r5) throws IOException {
        byte[] r6 = new byte[r4];
        r3.get(r6);
        return new String(r6, r5);
    }

    private void initFromByteBuffer(ByteBuffer r3) throws IOException, InvalidFrameException {
        int r4 = r3.getInt();
        this.pictureType = r4;
        if (r4 >= PictureTypes.getInstanceOf().getSize()) goto L6;
        this.mimeType = getString(r3, r3.getInt(), StandardCharsets.ISO_8859_1.name());
        this.description = getString(r3, r3.getInt(), StandardCharsets.UTF_8.name());
        this.width = r3.getInt();
        this.height = r3.getInt();
        this.colourDepth = r3.getInt();
        this.indexedColouredCount = r3.getInt();
        int r5 = r3.getInt();
        this.lengthOfPictureInBytes = r5;
        byte[] r6 = new byte[r5];
        this.imageData = r6;
        r3.get(r6);
        logger.config("Read image:" + toString());
        return;
    L6:
        StringBuilder r7 = new StringBuilder();
        r7.append("PictureType was:");
        r7.append(this.pictureType);
        r7.append("but the maximum allowed is ");
        r7.append(PictureTypes.getInstanceOf().getSize() - 1);
        throw new InvalidFrameException(r7.toString());
    }

    @Override // org.jaudiotagger.tag.TagField
    public void copyContent(TagField r3) {
        throw new UnsupportedOperationException();
    }

    @Override // org.jaudiotagger.audio.flac.metadatablock.MetadataBlockData
    public ByteBuffer getBytes() {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();     // Catch: IOException -> L4
        r3.write(Utils.getSizeBEInt32(this.pictureType));     // Catch: IOException -> L4
        r3.write(Utils.getSizeBEInt32(this.mimeType.length()));     // Catch: IOException -> L4
        r3.write(this.mimeType.getBytes(StandardCharsets.ISO_8859_1));     // Catch: IOException -> L4
        r3.write(Utils.getSizeBEInt32(this.description.length()));     // Catch: IOException -> L4
        r3.write(this.description.getBytes(StandardCharsets.UTF_8));     // Catch: IOException -> L4
        r3.write(Utils.getSizeBEInt32(this.width));     // Catch: IOException -> L4
        r3.write(Utils.getSizeBEInt32(this.height));     // Catch: IOException -> L4
        r3.write(Utils.getSizeBEInt32(this.colourDepth));     // Catch: IOException -> L4
        r3.write(Utils.getSizeBEInt32(this.indexedColouredCount));     // Catch: IOException -> L4
        r3.write(Utils.getSizeBEInt32(this.imageData.length));     // Catch: IOException -> L4
        r3.write(this.imageData);     // Catch: IOException -> L4
        return ByteBuffer.wrap(r3.toByteArray());
    L4:
        e = move-exception;
        throw new RuntimeException(e.getMessage());
    }

    public int getColourDepth() {
        return this.colourDepth;
    }

    public String getDescription() {
        return this.description;
    }

    public int getHeight() {
        return this.height;
    }

    @Override // org.jaudiotagger.tag.TagField
    public String getId() {
        return FieldKey.COVER_ART.name();
    }

    public byte[] getImageData() {
        return this.imageData;
    }

    public String getImageUrl() {
        if (isImageUrl() == true) goto L5;
        return "";
    L5:
        return new String(getImageData(), 0, getImageData().length, StandardCharsets.ISO_8859_1);
    }

    public int getIndexedColourCount() {
        return this.indexedColouredCount;
    }

    @Override // org.jaudiotagger.audio.flac.metadatablock.MetadataBlockData
    public int getLength() {
        return getBytes().limit();
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public int getPictureType() {
        return this.pictureType;
    }

    @Override // org.jaudiotagger.tag.TagField
    public byte[] getRawContent() throws UnsupportedEncodingException {
        return getBytes().array();
    }

    public int getWidth() {
        return this.width;
    }

    @Override // org.jaudiotagger.tag.TagField
    public void isBinary(boolean r3) {
    }

    @Override // org.jaudiotagger.tag.TagField
    public boolean isCommon() {
        return true;
    }

    @Override // org.jaudiotagger.tag.TagField
    public boolean isEmpty() {
        return false;
    }

    public boolean isImageUrl() {
        return getMimeType().equals("-->");
    }

    @Override // org.jaudiotagger.tag.TagField
    public String toString() {
        return PictureTypes.getInstanceOf().getValueForId(this.pictureType) + ":" + this.mimeType + ":" + this.description + ":width:" + this.width + ":height:" + this.height + ":colourdepth:" + this.colourDepth + ":indexedColourCount:" + this.indexedColouredCount + ":image size in bytes:" + this.lengthOfPictureInBytes + "/" + this.imageData.length;
    }

    @Override // org.jaudiotagger.tag.TagField
    public boolean isBinary() {
        return true;
    }

    public MetadataBlockDataPicture(MetadataBlockHeader r4, FileChannel r5) throws IOException, InvalidFrameException {
        this.mimeType = "";
        ByteBuffer r3 = ByteBuffer.allocate(r4.getDataLength());
        int r6 = r5.read(r3);
        if (r6 < r4.getDataLength()) goto L7;
        r3.rewind();
        initFromByteBuffer(r3);
        return;
    L7:
        throw new IOException("Unable to read required number of databytes read:" + r6 + ":required:" + r4.getDataLength());
    }

    public MetadataBlockDataPicture(byte[] r3, int r4, String r5, String r6, int r7, int r8, int r9, int r10) {
        this.mimeType = "";
        this.pictureType = r4;
        if (r5 == null) goto L5;
        this.mimeType = r5;
    L5:
        this.description = r6;
        this.width = r7;
        this.height = r8;
        this.colourDepth = r9;
        this.indexedColouredCount = r10;
        this.imageData = r3;
    }
}
