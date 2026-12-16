package org.jaudiotagger.audio.aiff;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.logging.Logger;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.iff.IffHeaderChunk;
import org.jaudiotagger.logging.Hex;

/* JADX INFO: loaded from: classes7.dex */
public class AiffFileHeader {
    private static final String FORM = "FORM";
    private static Logger logger;

    static {
        logger = Logger.getLogger("org.jaudiotagger.audio.aiff.AudioFileHeader");
    }

    public AiffFileHeader() {
    }

    private void readFileType(ByteBuffer r3, AiffAudioHeader r4) throws IOException, CannotReadException {
        String r5 = Utils.readFourBytesAsChars(r3);
        AiffType r6 = AiffType.AIFF;
        if (r6.getCode().equals(r5) == false) goto L6;
        r4.setFileType(r6);
        return;
    L6:
        AiffType r7 = AiffType.AIFC;
        if (r7.getCode().equals(r5) == false) goto L11;
        r4.setFileType(r7);
        return;
    L11:
        throw new CannotReadException("Invalid AIFF file: Incorrect file type info " + r5);
    }

    public long readHeader(FileChannel r5, AiffAudioHeader r6, String r7) throws IOException, CannotReadException {
        ByteBuffer r3 = ByteBuffer.allocateDirect(IffHeaderChunk.HEADER_LENGTH);
        r3.order(ByteOrder.BIG_ENDIAN);
        int r8 = r5.read(r3);
        r3.position(0);
        if (r8 < IffHeaderChunk.HEADER_LENGTH) goto L11;
        String r9 = Utils.readFourBytesAsChars(r3);
        if (FORM.equals(r9) == false) goto L9;
        long r4 = r3.getInt();
        logger.severe(r7 + " Reading AIFF header size:" + Hex.asDecAndHex(r4));
        readFileType(r3, r6);
        return r4 - ((long) IffHeaderChunk.TYPE_LENGTH);
    L9:
        throw new CannotReadException(r7 + "Not an AIFF file: incorrect signature " + r9);
    L11:
        throw new IOException(r7 + " AIFF:Unable to read required number of databytes read:" + r8 + ":required:" + IffHeaderChunk.HEADER_LENGTH);
    }
}
