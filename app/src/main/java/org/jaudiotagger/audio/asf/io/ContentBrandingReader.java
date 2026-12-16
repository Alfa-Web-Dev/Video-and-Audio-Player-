package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import org.jaudiotagger.audio.asf.data.Chunk;
import org.jaudiotagger.audio.asf.data.ContentBranding;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class ContentBrandingReader implements ChunkReader {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final GUID[] APPLYING = null;

    static {
        APPLYING = new GUID[]{GUID.GUID_CONTENT_BRANDING};
    }

    protected ContentBrandingReader() {
    }

    @Override // org.jaudiotagger.audio.asf.io.ChunkReader
    public boolean canFail() {
        return false;
    }

    @Override // org.jaudiotagger.audio.asf.io.ChunkReader
    public GUID[] getApplyingIds() {
        return (GUID[]) APPLYING.clone();
    }

    @Override // org.jaudiotagger.audio.asf.io.ChunkReader
    public Chunk read(GUID r8, InputStream r9, long r10) throws IOException {
        BigInteger r11 = Utils.readBig64(r9);
        long r3 = Utils.readUINT32(r9);
        byte[] r4 = Utils.readBinary(r9, Utils.readUINT32(r9));
        String r5 = new String(Utils.readBinary(r9, Utils.readUINT32(r9)));
        String r6 = new String(Utils.readBinary(r9, Utils.readUINT32(r9)));
        ContentBranding r12 = new ContentBranding(r10, r11);
        r12.setImage(r3, r4);
        r12.setCopyRightURL(r5);
        r12.setBannerImageURL(r6);
        return r12;
    }
}
