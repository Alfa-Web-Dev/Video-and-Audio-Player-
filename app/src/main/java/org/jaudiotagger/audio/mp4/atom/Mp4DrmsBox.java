package org.jaudiotagger.audio.mp4.atom;

import java.nio.ByteBuffer;
import org.jaudiotagger.audio.exceptions.CannotReadException;

/* JADX INFO: loaded from: classes7.dex */
public class Mp4DrmsBox extends AbstractMp4Box {
    public Mp4DrmsBox(Mp4BoxHeader r3, ByteBuffer r4) {
        this.header = r3;
        this.dataBuffer = r4;
    }

    public void processData() throws CannotReadException {
    L3:
        if (this.dataBuffer.hasRemaining() == false) goto L28;
        if (this.dataBuffer.get() != 101) goto L3;
        ByteBuffer r3 = this.dataBuffer.slice();
        boolean r4 = false;
        if (r3.get() != 115) goto L10;
        boolean r5 = true;
    L12:
        if (r3.get() != 100) goto L14;
        boolean r6 = true;
    L15:
        boolean r7 = r5 & r6;
        if (r3.get() != 115) goto L19;
        r4 = true;
    L19:
        if ((r7 & r4) == false) goto L3;
        ByteBuffer r8 = this.dataBuffer;
        r8.position(r8.position() - 5);
        return;
    L14:
        r6 = false;
        goto L15
    L10:
        r5 = false;
        goto L12
    }
}
