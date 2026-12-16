package org.jaudiotagger.tag.asf;

import java.awt.image.BufferedImage;
import java.io.IOException;
import org.jaudiotagger.audio.asf.data.ContainerType;
import org.jaudiotagger.audio.asf.data.MetadataDescriptor;

/* JADX INFO: loaded from: classes3.dex */
public class AsfTagBannerField extends AbstractAsfTagImageField {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    static {
    }

    public AsfTagBannerField() {
        super(AsfFieldKey.BANNER_IMAGE);
    }

    @Override // org.jaudiotagger.tag.asf.AbstractAsfTagImageField
    public /* bridge */ /* synthetic */ BufferedImage getImage() throws IOException {
        return super.getImage();
    }

    @Override // org.jaudiotagger.tag.asf.AbstractAsfTagImageField
    public int getImageDataSize() {
        return this.toWrap.getRawDataSize();
    }

    @Override // org.jaudiotagger.tag.asf.AbstractAsfTagImageField
    public byte[] getRawImageData() {
        return getRawContent();
    }

    public AsfTagBannerField(MetadataDescriptor r3) {
        super(r3);
    }

    public AsfTagBannerField(byte[] r5) {
        super(new MetadataDescriptor(ContainerType.CONTENT_BRANDING, AsfFieldKey.BANNER_IMAGE.getFieldName(), 1));
        this.toWrap.setBinaryValue(r5);
    }
}
