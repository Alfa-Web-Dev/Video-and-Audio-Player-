package org.jaudiotagger.audio.aiff.chunk;

import java.io.IOException;
import java.nio.ByteBuffer;
import org.jaudiotagger.audio.aiff.AiffAudioHeader;
import org.jaudiotagger.audio.iff.ChunkHeader;

/* JADX INFO: loaded from: classes7.dex */
public class AnnotationChunk extends TextChunk {
    public AnnotationChunk(ChunkHeader r3, ByteBuffer r4, AiffAudioHeader r5) {
        super(r3, r4, r5);
    }

    @Override // org.jaudiotagger.audio.iff.Chunk
    public boolean readChunk() throws IOException {
        this.aiffAudioHeader.addAnnotation(readChunkText());
        return true;
    }
}
