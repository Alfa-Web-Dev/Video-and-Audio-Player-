package org.jaudiotagger.audio.aiff.chunk;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import org.jaudiotagger.audio.aiff.AiffAudioHeader;
import org.jaudiotagger.audio.aiff.AiffUtil;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.iff.Chunk;
import org.jaudiotagger.audio.iff.ChunkHeader;

/* JADX INFO: loaded from: classes7.dex */
public class CommentsChunk extends Chunk {
    private static final int COUNT_LENGTH = 2;
    private static final int MARKERID_LENGTH = 2;
    private static final int TIMESTAMP_LENGTH = 4;
    private AiffAudioHeader aiffHeader;

    public CommentsChunk(ChunkHeader r3, ByteBuffer r4, AiffAudioHeader r5) {
        super(r4, r3);
        this.aiffHeader = r5;
    }

    @Override // org.jaudiotagger.audio.iff.Chunk
    public boolean readChunk() throws IOException {
        int r3 = Utils.u(this.chunkData.getShort());
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        Date r5 = AiffUtil.timestampToDate(Utils.u(this.chunkData.getInt()));
        Utils.u(this.chunkData.getShort());
        int r6 = Utils.u(this.chunkData.getShort());
        String r7 = Utils.getString(this.chunkData, 0, r6, StandardCharsets.ISO_8859_1) + " " + AiffUtil.formatDate(r5);
        if ((r6 % 2) == 0) goto L7;
        this.chunkData.get();
    L7:
        this.aiffHeader.addComment(r7);
        r4 = r4 + 1;
        goto L3
    L8:
        return true;
    }
}
