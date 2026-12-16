package org.jaudiotagger.audio.mp4.atom;

import java.nio.ByteBuffer;
import org.jaudiotagger.audio.exceptions.CannotReadException;

/* JADX INFO: loaded from: classes7.dex */
public class Mp4StsdBox extends AbstractMp4Box {
    public static final int NO_OF_DESCRIPTIONS_POS = 4;
    public static final int NO_OF_DESCRIPTIONS_POS_LENGTH = 4;
    public static final int OTHER_FLAG_LENGTH = 3;
    public static final int OTHER_FLAG_POS = 1;
    public static final int VERSION_FLAG_LENGTH = 1;
    public static final int VERSION_FLAG_POS = 0;

    public Mp4StsdBox(Mp4BoxHeader r3, ByteBuffer r4) {
        this.header = r3;
        this.dataBuffer = r4;
    }

    public void processData() throws CannotReadException {
        ByteBuffer r3 = this.dataBuffer;
        r3.position(r3.position() + 8);
    }
}
