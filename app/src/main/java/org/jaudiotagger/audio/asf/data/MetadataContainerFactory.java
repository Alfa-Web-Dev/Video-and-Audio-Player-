package org.jaudiotagger.audio.asf.data;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public final class MetadataContainerFactory {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final MetadataContainerFactory INSTANCE = null;

    static {
        INSTANCE = new MetadataContainerFactory();
    }

    private MetadataContainerFactory() {
    }

    public static MetadataContainerFactory getInstance() {
        return INSTANCE;
    }

    public MetadataContainer createContainer(ContainerType r4) {
        return createContainer(r4, 0, BigInteger.ZERO);
    }

    public MetadataContainer[] createContainers(ContainerType[] r5) {
        int r3 = r5.length;
        MetadataContainer[] r4 = new MetadataContainer[r3];
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L5;
        r4[r6] = createContainer(r5[r6]);
        r6 = r6 + 1;
        goto L3
    L5:
        return r4;
    }

    public MetadataContainer createContainer(ContainerType r3, long r4, BigInteger r5) {
        if (r3 != ContainerType.CONTENT_DESCRIPTION) goto L7;
        return new ContentDescription(r4, r5);
    L7:
        if (r3 != ContainerType.CONTENT_BRANDING) goto L11;
        return new ContentBranding(r4, r5);
    L11:
        return new MetadataContainer(r3, r4, r5);
    }
}
