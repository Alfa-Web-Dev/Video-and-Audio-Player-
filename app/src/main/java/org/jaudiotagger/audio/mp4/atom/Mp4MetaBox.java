package org.jaudiotagger.audio.mp4.atom;

import java.nio.ByteBuffer;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.mp4.Mp4AtomIdentifier;
import org.jaudiotagger.logging.ErrorMessage;

/* JADX INFO: loaded from: classes7.dex */
public class Mp4MetaBox extends AbstractMp4Box {
    public static final int FLAGS_LENGTH = 4;

    public Mp4MetaBox(Mp4BoxHeader r3, ByteBuffer r4) {
        this.header = r3;
        this.dataBuffer = r4;
    }

    public static Mp4MetaBox createiTunesStyleMetaBox(int r3) {
        Mp4BoxHeader r4 = new Mp4BoxHeader(Mp4AtomIdentifier.META.getFieldName());
        r4.setLength(r3 + 12);
        return new Mp4MetaBox(r4, ByteBuffer.allocate(4));
    }

    public void processData() throws CannotReadException {
        byte[] r3 = new byte[4];
        this.dataBuffer.get(r3);
        if (r3[0] != 0) goto L6;
        return;
    L6:
        throw new CannotReadException(ErrorMessage.MP4_FILE_META_ATOM_CHILD_DATA_NOT_NULL.getMsg());
    }
}
