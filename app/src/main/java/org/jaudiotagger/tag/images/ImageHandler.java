package org.jaudiotagger.tag.images;

import java.awt.image.BufferedImage;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public interface ImageHandler {
    boolean isMimeTypeWritable(String r3);

    void makeSmaller(Artwork r3, int r4) throws IOException;

    void reduceQuality(Artwork r3, int r4) throws IOException;

    void showReadFormats();

    void showWriteFormats();

    byte[] writeImage(BufferedImage r3, String r4) throws IOException;

    byte[] writeImageAsPng(BufferedImage r3) throws IOException;
}
