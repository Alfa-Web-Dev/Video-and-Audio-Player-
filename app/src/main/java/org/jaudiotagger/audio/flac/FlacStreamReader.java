package org.jaudiotagger.audio.flac;

import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.logging.Logger;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.id3.AbstractID3v2Tag;

/* JADX INFO: loaded from: classes7.dex */
public class FlacStreamReader {
    public static final String FLAC_STREAM_IDENTIFIER = "fLaC";
    public static final int FLAC_STREAM_IDENTIFIER_LENGTH = 4;
    public static Logger logger;
    private FileChannel fc;
    private String loggingName;
    private int startOfFlacInFile;

    static {
        logger = Logger.getLogger("org.jaudiotagger.audio.flac");
    }

    public FlacStreamReader(FileChannel r3, String r4) {
        this.fc = r3;
        this.loggingName = r4;
    }

    private boolean isFlacHeader() throws IOException {
        return Utils.readFourBytesAsChars(Utils.readFileDataIntoBufferBE(this.fc, 4)).equals(FLAC_STREAM_IDENTIFIER);
    }

    private boolean isId3v2Tag() throws IOException {
        this.fc.position(0);
        if (AbstractID3v2Tag.isId3Tag(this.fc) == false) goto L8;
        logger.warning(this.loggingName + ErrorMessage.FLAC_CONTAINS_ID3TAG.getMsg(new Object[]{Long.valueOf(this.fc.position())}));
        if (isFlacHeader() == false) goto L10;
        return true;
    L10:
        return false;
    L8:
        return false;
    }

    public void findStream() throws IOException, CannotReadException {
        if (this.fc.size() == 0) goto L15;
        this.fc.position(0);
        if (isFlacHeader() == false) goto L9;
        this.startOfFlacInFile = 0;
        return;
    L9:
        if (isId3v2Tag() == false) goto L13;
        this.startOfFlacInFile = (int) (this.fc.position() - 4);
        return;
    L13:
        throw new CannotReadException(this.loggingName + ErrorMessage.FLAC_NO_FLAC_HEADER_FOUND.getMsg());
    L15:
        throw new CannotReadException("Error: File empty " + this.loggingName);
    }

    public int getStartOfFlacInFile() {
        return this.startOfFlacInFile;
    }
}
