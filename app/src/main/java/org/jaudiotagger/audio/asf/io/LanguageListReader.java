package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import org.jaudiotagger.audio.asf.data.Chunk;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.data.LanguageList;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class LanguageListReader implements ChunkReader {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final GUID[] APPLYING = null;

    static {
        APPLYING = new GUID[]{GUID.GUID_LANGUAGE_LIST};
    }

    public LanguageListReader() {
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
    public Chunk read(GUID r3, InputStream r4, long r5) throws IOException {
        BigInteger r6 = Utils.readBig64(r4);
        int r7 = Utils.readUINT16(r4);
        LanguageList r8 = new LanguageList(r5, r6);
        int r9 = 0;
    L3:
        if (r9 >= r7) goto L5;
        r8.addLanguage(Utils.readFixedSizeUTF16Str(r4, r4.read() & 255));
        r9 = r9 + 1;
        goto L3
    L5:
        return r8;
    }
}
