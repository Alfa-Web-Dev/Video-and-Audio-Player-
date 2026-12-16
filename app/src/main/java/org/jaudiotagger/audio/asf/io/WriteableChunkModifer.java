package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class WriteableChunkModifer implements ChunkModifier {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final WriteableChunk writableChunk;

    static {
    }

    public WriteableChunkModifer(WriteableChunk r3) {
        this.writableChunk = r3;
    }

    @Override // org.jaudiotagger.audio.asf.io.ChunkModifier
    public boolean isApplicable(GUID r3) {
        return r3.equals(this.writableChunk.getGuid());
    }

    @Override // org.jaudiotagger.audio.asf.io.ChunkModifier
    public ModificationResult modify(GUID r9, InputStream r10, OutputStream r11) throws IOException {
        int r3 = 0;
        long r4 = 0;
        if (this.writableChunk.isEmpty() == true) goto L7;
        long r5 = this.writableChunk.writeInto(r11);
        if (r9 != null) goto L8;
        r3 = 1;
    L8:
        if (r9 == null) goto L14;
        if (this.writableChunk.isEmpty() == false) goto L12;
        r3 = r3 - 1;
    L12:
        r4 = Utils.readUINT64(r10);
        r10.skip(r4 - 24);
    L14:
        return new ModificationResult(r3, r5 - r4, new GUID[]{r9});
    L7:
        r5 = 0;
        goto L8
    }
}
