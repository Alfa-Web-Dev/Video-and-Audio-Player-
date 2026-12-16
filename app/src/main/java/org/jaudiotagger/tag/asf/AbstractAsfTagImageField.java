package org.jaudiotagger.tag.asf;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import javax.imageio.ImageIO;
import org.jaudiotagger.audio.asf.data.MetadataDescriptor;

/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractAsfTagImageField extends AsfTagField {
    public AbstractAsfTagImageField(AsfFieldKey r3) {
        super(r3);
    }

    public BufferedImage getImage() throws IOException {
        return ImageIO.read(new ByteArrayInputStream(getRawImageData()));
    }

    public abstract int getImageDataSize();

    public abstract byte[] getRawImageData();

    public AbstractAsfTagImageField(MetadataDescriptor r3) {
        super(r3);
    }

    public AbstractAsfTagImageField(String r3) {
        super(r3);
    }
}
