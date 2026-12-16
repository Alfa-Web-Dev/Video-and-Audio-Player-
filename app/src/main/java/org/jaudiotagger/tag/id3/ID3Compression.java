package org.jaudiotagger.tag.id3;

import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.InvalidFrameException;

/* JADX INFO: loaded from: classes5.dex */
public class ID3Compression {
    public static Logger logger;

    static {
        logger = Logger.getLogger("org.jaudiotagger.tag.id3");
    }

    public ID3Compression() {
    }

    protected static ByteBuffer uncompress(String r6, String r7, ByteBuffer r8, int r9, int r10) throws InvalidFrameException {
        logger.config(r7 + ":About to decompress " + r10 + " bytes, expect result to be:" + r9 + " bytes");
        byte[] r11 = new byte[r9];
        byte[] r3 = new byte[r10];
        int r4 = r8.position();
        r8.get(r3, 0, r10);
        r8.position(r4);
        Inflater r5 = new Inflater();
        r5.setInput(r3);
        int r12 = r5.inflate(r11);     // Catch: DataFormatException -> L6
        logger.config(r7 + ":Decompressed to " + r12 + " bytes");     // Catch: DataFormatException -> L6
        r5.end();
        return ByteBuffer.wrap(r11);
    L6:
        e = move-exception;
        logger.log(Level.CONFIG, "Unable to decompress this frame:" + r6, e);
        r8.position(r8.position() + r10);
        throw new InvalidFrameException(ErrorMessage.ID3_UNABLE_TO_DECOMPRESS_FRAME.getMsg(new Object[]{r6, r7, e.getMessage()}));
    }
}
