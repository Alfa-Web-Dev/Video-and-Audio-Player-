package org.jaudiotagger.audio.mp4.atom;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.mp4.Mp4AtomIdentifier;

/* JADX INFO: loaded from: classes7.dex */
public class Mp4FreeBox extends AbstractMp4Box {
    public Mp4FreeBox(int r4) {
        this.header = new Mp4BoxHeader();     // Catch: IOException -> L6
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();     // Catch: IOException -> L6
        r3.write(Utils.getSizeBEInt32(r4 + 8));     // Catch: IOException -> L6
        r3.write(Mp4AtomIdentifier.FREE.getFieldName().getBytes(StandardCharsets.ISO_8859_1));     // Catch: IOException -> L6
        this.header.update(ByteBuffer.wrap(r3.toByteArray()));     // Catch: IOException -> L6
        ByteArrayOutputStream r5 = new ByteArrayOutputStream();     // Catch: IOException -> L6
        int r6 = 0;
    L4:
        if (r6 >= r4) goto L8;
        r5.write(0);     // Catch: IOException -> L6
        r6 = r6 + 1;     // Catch: IOException -> L6
        goto L4
    L8:
        this.dataBuffer = ByteBuffer.wrap(r5.toByteArray());     // Catch: IOException -> L6
        return;
    L6:
        e = move-exception;
        throw new RuntimeException(e);
    }
}
