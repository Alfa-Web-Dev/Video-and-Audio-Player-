package org.jaudiotagger.tag.images;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import org.jaudiotagger.audio.flac.metadatablock.MetadataBlockDataPicture;
import org.jaudiotagger.tag.id3.valuepair.ImageFormats;
import org.jaudiotagger.tag.reference.PictureTypes;

/* JADX INFO: loaded from: classes5.dex */
public class AndroidArtwork implements Artwork {
    private byte[] binaryData;
    private String description;
    private int height;
    private String imageUrl;
    private boolean isLinked;
    private String mimeType;
    private int pictureType;
    private int width;

    public AndroidArtwork() {
        this.mimeType = "";
        this.description = "";
        this.isLinked = false;
        this.imageUrl = "";
        this.pictureType = -1;
    }

    public static AndroidArtwork createArtworkFromFile(File r3) throws IOException {
        AndroidArtwork r4 = new AndroidArtwork();
        r4.setFromFile(r3);
        return r4;
    }

    public static AndroidArtwork createArtworkFromMetadataBlockDataPicture(MetadataBlockDataPicture r3) {
        AndroidArtwork r4 = new AndroidArtwork();
        r4.setFromMetadataBlockDataPicture(r3);
        return r4;
    }

    public static AndroidArtwork createLinkedArtworkFromURL(String r3) throws IOException {
        AndroidArtwork r4 = new AndroidArtwork();
        r4.setLinkedFromURL(r3);
        return r4;
    }

    @Override // org.jaudiotagger.tag.images.Artwork
    public byte[] getBinaryData() {
        return this.binaryData;
    }

    @Override // org.jaudiotagger.tag.images.Artwork
    public String getDescription() {
        return this.description;
    }

    @Override // org.jaudiotagger.tag.images.Artwork
    public int getHeight() {
        return this.height;
    }

    @Override // org.jaudiotagger.tag.images.Artwork
    public Object getImage() throws IOException {
        throw new UnsupportedOperationException();
    }

    @Override // org.jaudiotagger.tag.images.Artwork
    public String getImageUrl() {
        return this.imageUrl;
    }

    @Override // org.jaudiotagger.tag.images.Artwork
    public String getMimeType() {
        return this.mimeType;
    }

    @Override // org.jaudiotagger.tag.images.Artwork
    public int getPictureType() {
        return this.pictureType;
    }

    @Override // org.jaudiotagger.tag.images.Artwork
    public int getWidth() {
        return this.width;
    }

    @Override // org.jaudiotagger.tag.images.Artwork
    public boolean isLinked() {
        return this.isLinked;
    }

    @Override // org.jaudiotagger.tag.images.Artwork
    public void setBinaryData(byte[] r3) {
        this.binaryData = r3;
    }

    @Override // org.jaudiotagger.tag.images.Artwork
    public void setDescription(String r3) {
        this.description = r3;
    }

    @Override // org.jaudiotagger.tag.images.Artwork
    public void setFromFile(File r4) throws IOException {
        RandomAccessFile r3 = new RandomAccessFile(r4, "r");
        byte[] r5 = new byte[(int) r3.length()];
        r3.read(r5);
        r3.close();
        setBinaryData(r5);
        setMimeType(ImageFormats.getMimeTypeForBinarySignature(r5));
        setDescription("");
        setPictureType(PictureTypes.DEFAULT_ID.intValue());
    }

    @Override // org.jaudiotagger.tag.images.Artwork
    public void setFromMetadataBlockDataPicture(MetadataBlockDataPicture r3) {
        setMimeType(r3.getMimeType());
        setDescription(r3.getDescription());
        setPictureType(r3.getPictureType());
        if (r3.isImageUrl() == false) goto L5;
        setLinked(r3.isImageUrl());
        setImageUrl(r3.getImageUrl());
    L6:
        setWidth(r3.getWidth());
        setHeight(r3.getHeight());
        return;
    L5:
        setBinaryData(r3.getImageData());
        goto L6
    }

    @Override // org.jaudiotagger.tag.images.Artwork
    public void setHeight(int r3) {
        this.height = r3;
    }

    @Override // org.jaudiotagger.tag.images.Artwork
    public boolean setImageFromData() {
        throw new UnsupportedOperationException();
    }

    @Override // org.jaudiotagger.tag.images.Artwork
    public void setImageUrl(String r3) {
        this.imageUrl = r3;
    }

    @Override // org.jaudiotagger.tag.images.Artwork
    public void setLinked(boolean r3) {
        this.isLinked = r3;
    }

    public void setLinkedFromURL(String r3) throws IOException {
        setLinked(true);
        setImageUrl(r3);
    }

    @Override // org.jaudiotagger.tag.images.Artwork
    public void setMimeType(String r3) {
        this.mimeType = r3;
    }

    @Override // org.jaudiotagger.tag.images.Artwork
    public void setPictureType(int r3) {
        this.pictureType = r3;
    }

    @Override // org.jaudiotagger.tag.images.Artwork
    public void setWidth(int r3) {
        this.width = r3;
    }
}
