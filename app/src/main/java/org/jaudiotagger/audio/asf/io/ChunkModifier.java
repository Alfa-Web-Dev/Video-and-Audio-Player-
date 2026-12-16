package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.jaudiotagger.audio.asf.data.GUID;

/* JADX INFO: loaded from: classes7.dex */
public interface ChunkModifier {
    boolean isApplicable(GUID r3);

    ModificationResult modify(GUID r3, InputStream r4, OutputStream r5) throws IOException;
}
