package org.jaudiotagger.audio.asf.data;

import java.math.BigInteger;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.List;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
public final class AsfHeader extends ChunkContainer {
    public static final Charset ASF_CHARSET = null;
    public static final byte[] ZERO_TERM = null;
    private final long chunkCount;

    static {
        ASF_CHARSET = Charset.forName("UTF-16LE");
        ZERO_TERM = new byte[]{0, 0};
        new HashSet().add(GUID.GUID_STREAM);
    }

    public AsfHeader(long r3, BigInteger r4, long r5) {
        super(GUID.GUID_HEADER, r3, r4);
        this.chunkCount = r5;
    }

    public ContentDescription findContentDescription() {
        ContentDescription r3 = getContentDescription();
        if (r3 == null) goto L5;
        return r3;
    L5:
        if (getExtendedHeader() != null) goto L7;
        return r3;
    L7:
        return getExtendedHeader().getContentDescription();
    }

    public MetadataContainer findExtendedContentDescription() {
        MetadataContainer r3 = getExtendedContentDescription();
        if (r3 == null) goto L5;
        return r3;
    L5:
        if (getExtendedHeader() != null) goto L7;
        return r3;
    L7:
        return getExtendedHeader().getExtendedContentDescription();
    }

    public MetadataContainer findMetadataContainer(ContainerType r3) {
        MetadataContainer r4 = (MetadataContainer) getFirst(r3.getContainerGUID(), MetadataContainer.class);
        if (r4 == null) goto L5;
        return r4;
    L5:
        return (MetadataContainer) getExtendedHeader().getFirst(r3.getContainerGUID(), MetadataContainer.class);
    }

    public AudioStreamChunk getAudioStreamChunk() {
        List<Chunk> r3 = assertChunkList(GUID.GUID_STREAM);
        AudioStreamChunk r4 = null;
        int r5 = 0;
    L4:
        if (r5 >= r3.size()) goto L10;
        if (r4 != null) goto L10;
        if ((r3.get(r5) instanceof AudioStreamChunk) == false) goto L9;
        r4 = (AudioStreamChunk) r3.get(r5);
    L9:
        r5 = r5 + 1;
    L10:
        return r4;
    }

    public long getChunkCount() {
        return this.chunkCount;
    }

    public ContentDescription getContentDescription() {
        return (ContentDescription) getFirst(GUID.GUID_CONTENTDESCRIPTION, ContentDescription.class);
    }

    public EncodingChunk getEncodingChunk() {
        return (EncodingChunk) getFirst(GUID.GUID_ENCODING, EncodingChunk.class);
    }

    public EncryptionChunk getEncryptionChunk() {
        return (EncryptionChunk) getFirst(GUID.GUID_CONTENT_ENCRYPTION, EncryptionChunk.class);
    }

    public MetadataContainer getExtendedContentDescription() {
        return (MetadataContainer) getFirst(GUID.GUID_EXTENDED_CONTENT_DESCRIPTION, MetadataContainer.class);
    }

    public AsfExtendedHeader getExtendedHeader() {
        return (AsfExtendedHeader) getFirst(GUID.GUID_HEADER_EXTENSION, AsfExtendedHeader.class);
    }

    public FileHeader getFileHeader() {
        return (FileHeader) getFirst(GUID.GUID_FILE, FileHeader.class);
    }

    public StreamBitratePropertiesChunk getStreamBitratePropertiesChunk() {
        return (StreamBitratePropertiesChunk) getFirst(GUID.GUID_STREAM_BITRATE_PROPERTIES, StreamBitratePropertiesChunk.class);
    }

    @Override // org.jaudiotagger.audio.asf.data.ChunkContainer, org.jaudiotagger.audio.asf.data.Chunk
    public String prettyPrint(String r5) {
        return new StringBuilder(super.prettyPrint(r5, r5 + "  | : Contains: \"" + getChunkCount() + "\" chunks" + Utils.LINE_SEPARATOR)).toString();
    }
}
