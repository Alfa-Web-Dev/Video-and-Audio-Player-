package org.jaudiotagger.audio.asf.data;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
public final class ContentBranding extends MetadataContainer {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final Set<String> ALLOWED = null;
    public static final String KEY_BANNER_IMAGE = "BANNER_IMAGE";
    public static final String KEY_BANNER_TYPE = "BANNER_IMAGE_TYPE";
    public static final String KEY_BANNER_URL = "BANNER_IMAGE_URL";
    public static final String KEY_COPYRIGHT_URL = "COPYRIGHT_URL";

    static {
        HashSet r3 = new HashSet();
        ALLOWED = r3;
        r3.add(KEY_BANNER_IMAGE);
        r3.add(KEY_BANNER_TYPE);
        r3.add(KEY_BANNER_URL);
        r3.add(KEY_COPYRIGHT_URL);
    }

    public ContentBranding() {
        this(0, BigInteger.ZERO);
    }

    public String getBannerImageURL() {
        return getValueFor(KEY_BANNER_URL);
    }

    public String getCopyRightURL() {
        return getValueFor(KEY_COPYRIGHT_URL);
    }

    @Override // org.jaudiotagger.audio.asf.data.MetadataContainer, org.jaudiotagger.audio.asf.io.WriteableChunk
    public long getCurrentAsfChunkSize() {
        return ((((long) assertDescriptor(KEY_BANNER_IMAGE, 1).getRawDataSize()) + 40) + ((long) getBannerImageURL().length())) + ((long) getCopyRightURL().length());
    }

    public byte[] getImageData() {
        return assertDescriptor(KEY_BANNER_IMAGE, 1).getRawData();
    }

    public long getImageType() {
        if (hasDescriptor(KEY_BANNER_TYPE) == true) goto L6;
        MetadataDescriptor r3 = new MetadataDescriptor(ContainerType.CONTENT_BRANDING, KEY_BANNER_TYPE, 3);
        r3.setDWordValue(0);
        addDescriptor(r3);
    L6:
        return assertDescriptor(KEY_BANNER_TYPE).getNumber();
    }

    @Override // org.jaudiotagger.audio.asf.data.MetadataContainer
    public boolean isAddSupported(MetadataDescriptor r3) {
        if (ALLOWED.contains(r3.getName()) == true) goto L5;
        return false;
    L5:
        if (super.isAddSupported(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public void setBannerImageURL(String r3) {
        if (Utils.isBlank(r3) == false) goto L6;
        removeDescriptorsByName(KEY_BANNER_URL);
        return;
    L6:
        assertDescriptor(KEY_BANNER_URL).setStringValue(r3);
    }

    public void setCopyRightURL(String r3) {
        if (Utils.isBlank(r3) == false) goto L6;
        removeDescriptorsByName(KEY_COPYRIGHT_URL);
        return;
    L6:
        assertDescriptor(KEY_COPYRIGHT_URL).setStringValue(r3);
    }

    public void setImage(long r3, byte[] r5) {
        assertDescriptor(KEY_BANNER_TYPE, 3).setDWordValue(r3);
        assertDescriptor(KEY_BANNER_IMAGE, 1).setBinaryValue(r5);
    }

    @Override // org.jaudiotagger.audio.asf.data.MetadataContainer, org.jaudiotagger.audio.asf.io.WriteableChunk
    public long writeInto(OutputStream r7) throws IOException {
        long r3 = getCurrentAsfChunkSize();
        r7.write(getGuid().getBytes());
        Utils.writeUINT64(r3, r7);
        Utils.writeUINT32(getImageType(), r7);
        byte[] r4 = getImageData();
        Utils.writeUINT32(r4.length, r7);
        r7.write(r4);
        Utils.writeUINT32(getBannerImageURL().length(), r7);
        String r5 = getBannerImageURL();
        Charset r6 = StandardCharsets.US_ASCII;
        r7.write(r5.getBytes(r6));
        Utils.writeUINT32(getCopyRightURL().length(), r7);
        r7.write(getCopyRightURL().getBytes(r6));
        return r3;
    }

    public ContentBranding(long r3, BigInteger r4) {
        super(ContainerType.CONTENT_BRANDING, r3, r4);
    }
}
