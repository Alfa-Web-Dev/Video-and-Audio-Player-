package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.List;
import org.jaudiotagger.audio.asf.data.AsfExtendedHeader;
import org.jaudiotagger.audio.asf.data.ChunkContainer;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class AsfExtHeaderReader extends ChunkContainerReader<AsfExtendedHeader> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final GUID[] APPLYING = null;

    static {
        APPLYING = new GUID[]{GUID.GUID_HEADER_EXTENSION};
    }

    public AsfExtHeaderReader(List<Class<? extends ChunkReader>> r3, boolean r4) {
        super(r3, r4);
    }

    @Override // org.jaudiotagger.audio.asf.io.ChunkReader
    public boolean canFail() {
        return false;
    }

    @Override // org.jaudiotagger.audio.asf.io.ChunkContainerReader
    protected /* bridge */ /* synthetic */ ChunkContainer createContainer(long r3, BigInteger r4, InputStream r5) throws IOException {
        return createContainer(r3, r4, r5);
    }

    @Override // org.jaudiotagger.audio.asf.io.ChunkReader
    public GUID[] getApplyingIds() {
        return (GUID[]) APPLYING.clone();
    }

    @Override // org.jaudiotagger.audio.asf.io.ChunkContainerReader
    protected AsfExtendedHeader createContainer(long r3, BigInteger r4, InputStream r5) throws IOException {
        Utils.readGUID(r5);
        Utils.readUINT16(r5);
        Utils.readUINT32(r5);
        return new AsfExtendedHeader(r3, r4);
    }
}
