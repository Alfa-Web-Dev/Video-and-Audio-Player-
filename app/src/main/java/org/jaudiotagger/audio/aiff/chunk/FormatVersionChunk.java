package org.jaudiotagger.audio.aiff.chunk;

import java.io.IOException;
import java.nio.ByteBuffer;
import org.jaudiotagger.audio.aiff.AiffAudioHeader;
import org.jaudiotagger.audio.aiff.AiffUtil;
import org.jaudiotagger.audio.iff.Chunk;
import org.jaudiotagger.audio.iff.ChunkHeader;

/* JADX INFO: loaded from: classes7.dex */
public class FormatVersionChunk extends Chunk {
    private AiffAudioHeader aiffHeader;

    public FormatVersionChunk(ChunkHeader r3, ByteBuffer r4, AiffAudioHeader r5) {
        super(r4, r3);
        this.aiffHeader = r5;
    }

    @Override // org.jaudiotagger.audio.iff.Chunk
    public boolean readChunk() throws IOException {
        this.aiffHeader.setTimestamp(AiffUtil.timestampToDate(this.chunkData.getInt()));
        return true;
    }
}
