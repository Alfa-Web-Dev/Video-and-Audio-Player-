package org.jaudiotagger.tag.images;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriter;

/* JADX INFO: loaded from: classes5.dex */
public class StandardImageHandler implements ImageHandler {
    private static StandardImageHandler instance;

    private StandardImageHandler() {
    }

    public static StandardImageHandler getInstanceOf() {
        if (instance != null) goto L6;
        instance = new StandardImageHandler();
    L6:
        return instance;
    }

    @Override // org.jaudiotagger.tag.images.ImageHandler
    public boolean isMimeTypeWritable(String r3) {
        return ImageIO.getImageWritersByMIMEType(r3).hasNext();
    }

    @Override // org.jaudiotagger.tag.images.ImageHandler
    public void makeSmaller(Artwork r10, int r11) throws IOException {
        Image r3 = (Image) r10.getImage();
        float r4 = r11;
        float r5 = r4 / r3.getWidth(null);
        float r6 = r4 / r3.getHeight(null);
        BufferedImage r7 = new BufferedImage(r11, r11, 1);
        AffineTransform r12 = new AffineTransform();
        r12.scale(r5, r6);
        Graphics2D r8 = r7.createGraphics();
        r8.drawImage(r3, r12, null);
        r8.dispose();
        if (r10.getMimeType() != null) goto L5;
    L8:
        r10.setBinaryData(writeImageAsPng(r7));
        return;
    L5:
        if (isMimeTypeWritable(r10.getMimeType()) == false) goto L8;
        r10.setBinaryData(writeImage(r7, r10.getMimeType()));
    }

    @Override // org.jaudiotagger.tag.images.ImageHandler
    public void reduceQuality(Artwork r3, int r4) throws IOException {
    L3:
        if (r3.getBinaryData().length <= r4) goto L5;
        makeSmaller(r3, ((Image) r3.getImage()).getWidth(null) / 2);
        goto L3
    }

    @Override // org.jaudiotagger.tag.images.ImageHandler
    public void showReadFormats() {
        String[] r3 = ImageIO.getReaderMIMETypes();
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        String r6 = r3[r5];
        System.out.println("r" + r6);
        r5 = r5 + 1;
        goto L3
    }

    @Override // org.jaudiotagger.tag.images.ImageHandler
    public void showWriteFormats() {
        String[] r3 = ImageIO.getWriterMIMETypes();
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        String r6 = r3[r5];
        System.out.println(r6);
        r5 = r5 + 1;
        goto L3
    }

    @Override // org.jaudiotagger.tag.images.ImageHandler
    public byte[] writeImage(BufferedImage r3, String r4) throws IOException {
        Iterator r5 = ImageIO.getImageWritersByMIMEType(r4);
        if (r5.hasNext() == false) goto L7;
        ImageWriter r6 = (ImageWriter) r5.next();
        ByteArrayOutputStream r7 = new ByteArrayOutputStream();
        r6.setOutput(ImageIO.createImageOutputStream(r7));
        r6.write(r3);
        return r7.toByteArray();
    L7:
        throw new IOException("Cannot write to this mimetype");
    }

    @Override // org.jaudiotagger.tag.images.ImageHandler
    public byte[] writeImageAsPng(BufferedImage r3) throws IOException {
        ByteArrayOutputStream r4 = new ByteArrayOutputStream();
        ImageIO.write(r3, "image/png", r4);
        return r4.toByteArray();
    }
}
