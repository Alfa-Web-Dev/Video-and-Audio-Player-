package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.OutputStream;
import org.jaudiotagger.audio.asf.data.GUID;

/* JADX INFO: loaded from: classes7.dex */
public interface WriteableChunk {
    long getCurrentAsfChunkSize();

    GUID getGuid();

    boolean isEmpty();

    long writeInto(OutputStream r3) throws IOException;
}
