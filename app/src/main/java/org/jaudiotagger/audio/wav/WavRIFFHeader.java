package org.jaudiotagger.audio.wav;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.iff.IffHeaderChunk;

/* JADX INFO: loaded from: classes7.dex */
public class WavRIFFHeader {
    public static final String RIFF_SIGNATURE = "RIFF";
    public static final String WAVE_SIGNATURE = "WAVE";

    public WavRIFFHeader() {
    }

    public static boolean isValidHeader(FileChannel r5) throws IOException, CannotReadException {
        long r3 = r5.size() - r5.position();
        int r4 = IffHeaderChunk.HEADER_LENGTH;
        if (r3 < r4) goto L13;
        ByteBuffer r6 = Utils.readFileDataIntoBufferLE(r5, r4);
        if (Utils.readFourBytesAsChars(r6).equals(RIFF_SIGNATURE) == false) goto L10;
        r6.getInt();
        if (Utils.readFourBytesAsChars(r6).equals(WAVE_SIGNATURE) == false) goto L14;
        return true;
    L14:
        return false;
    L10:
        return false;
    L13:
        throw new CannotReadException("This is not a WAV File (<12 bytes)");
    }
}
