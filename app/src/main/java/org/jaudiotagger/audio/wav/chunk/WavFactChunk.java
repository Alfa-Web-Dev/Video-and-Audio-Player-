package org.jaudiotagger.audio.wav.chunk;

import java.io.IOException;
import java.nio.ByteBuffer;
import org.jaudiotagger.audio.generic.GenericAudioHeader;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.iff.Chunk;
import org.jaudiotagger.audio.iff.ChunkHeader;

/* JADX INFO: loaded from: classes7.dex */
public class WavFactChunk extends Chunk {
    private GenericAudioHeader info;
    private boolean isValid;

    public WavFactChunk(ByteBuffer r3, ChunkHeader r4, GenericAudioHeader r5) throws IOException {
        super(r3, r4);
        this.isValid = false;
        this.info = r5;
    }

    @Override // org.jaudiotagger.audio.iff.Chunk
    public boolean readChunk() throws IOException {
        this.info.setNoOfSamples(Long.valueOf(Utils.u(this.chunkData.getInt())));
        return true;
    }

    public String toString() {
        return "Fact Chunk:\nIs valid?: " + this.isValid;
    }
}
