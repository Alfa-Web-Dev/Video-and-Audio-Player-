package org.jaudiotagger.tag.images;

import java.io.File;
import java.io.IOException;
import org.jaudiotagger.audio.flac.metadatablock.MetadataBlockDataPicture;

/* JADX INFO: loaded from: classes5.dex */
public interface Artwork {
    byte[] getBinaryData();

    String getDescription();

    int getHeight();

    Object getImage() throws IOException;

    String getImageUrl();

    String getMimeType();

    int getPictureType();

    int getWidth();

    boolean isLinked();

    void setBinaryData(byte[] r3);

    void setDescription(String r3);

    void setFromFile(File r3) throws IOException;

    void setFromMetadataBlockDataPicture(MetadataBlockDataPicture r3);

    void setHeight(int r3);

    boolean setImageFromData();

    void setImageUrl(String r3);

    void setLinked(boolean r3);

    void setMimeType(String r3);

    void setPictureType(int r3);

    void setWidth(int r3);
}
