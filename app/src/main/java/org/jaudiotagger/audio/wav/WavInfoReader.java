package org.jaudiotagger.audio.wav;

import java.io.IOException;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.logging.Logger;
import okio.b;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.generic.GenericAudioHeader;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.iff.ChunkHeader;
import org.jaudiotagger.audio.iff.IffHeaderChunk;
import org.jaudiotagger.audio.wav.chunk.WavFactChunk;
import org.jaudiotagger.audio.wav.chunk.WavFormatChunk;
import org.jaudiotagger.logging.Hex;

/* JADX INFO: loaded from: classes7.dex */
public class WavInfoReader {
    public static Logger logger;
    private String loggingName;

    /* JADX INFO: renamed from: org.jaudiotagger.audio.wav.WavInfoReader$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$jaudiotagger$audio$wav$WavChunkType = null;

        static {
            int[] r3 = new int[WavChunkType.values().length];
            $SwitchMap$org$jaudiotagger$audio$wav$WavChunkType = r3;
            r3[WavChunkType.FACT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$org$jaudiotagger$audio$wav$WavChunkType[WavChunkType.DATA.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            $SwitchMap$org$jaudiotagger$audio$wav$WavChunkType[WavChunkType.FORMAT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            $SwitchMap$org$jaudiotagger$audio$wav$WavChunkType[WavChunkType.CORRUPT_LIST.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    static {
        logger = Logger.getLogger("org.jaudiotagger.audio.wav");
    }

    public WavInfoReader(String r3) {
        this.loggingName = r3;
    }

    private void calculateTrackLength(GenericAudioHeader r5) throws CannotReadException {
        if (r5.getNoOfSamples() == null) goto L9;
        if (r5.getSampleRateAsNumber() <= 0) goto L14;
        r5.setPreciseLength(r5.getNoOfSamples().longValue() / r5.getSampleRateAsNumber());
        return;
    L14:
        return;
    L9:
        if (r5.getAudioDataLength().longValue() <= 0) goto L13;
        r5.setPreciseLength(r5.getAudioDataLength().longValue() / r5.getByteRate().intValue());
        return;
    L13:
        throw new CannotReadException(this.loggingName + " Wav Data Header Missing");
    }

    public GenericAudioHeader read(Path r6) throws CannotReadException, IOException {
        GenericAudioHeader r3 = new GenericAudioHeader();
        FileChannel r7 = b.a(r6, new OpenOption[0]);
    L10:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        if (r7 != null) goto L27;
    L23:
        throw th;
    L27:
        r7.close();     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        th.addSuppressed(th);
        goto L23
    L4:
        if (WavRIFFHeader.isValidHeader(r7) == false) goto L15;
    L6:
        if (r7.position() >= r7.size()) goto L12;
        if (readChunk(r7, r3) == true) goto L6;
    L12:
        r7.close();
        calculateTrackLength(r3);
        return r3;
    L15:
        throw new CannotReadException(this.loggingName + " Wav RIFF Header not valid");     // Catch: Throwable -> L10
    }

    protected boolean readChunk(FileChannel r10, GenericAudioHeader r11) throws IOException, CannotReadException {
        ChunkHeader r3 = new ChunkHeader(ByteOrder.LITTLE_ENDIAN);
        if (r3.readHeader(r10) == true) goto L5;
        return false;
    L5:
        String r4 = r3.getID();
        logger.fine(this.loggingName + " Reading Chunk:" + r4 + ":starting at:" + Hex.asDecAndHex(r3.getStartLocationInFile()) + ":sizeIncHeader:" + (r3.getSize() + 8));
        WavChunkType r5 = WavChunkType.get(r4);
        if (r5 == null) goto L26;
        int r6 = AnonymousClass1.$SwitchMap$org$jaudiotagger$audio$wav$WavChunkType[r5.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 != 2) goto L12;
        r11.setAudioDataLength(r3.getSize());
        r11.setAudioDataStartPosition(Long.valueOf(r10.position()));
        r11.setAudioDataEndPosition(Long.valueOf(r10.position() + r3.getSize()));
        r10.position(r10.position() + r3.getSize());
    L29:
        IffHeaderChunk.ensureOnEqualBoundary(r10, r3);
        return true;
    L12:
        if (r6 == 3) goto L19;
        if (r6 == 4) goto L16;
        logger.config(this.loggingName + " Skipping chunk bytes:" + r3.getSize());
        r10.position(r10.position() + r3.getSize());
        goto L29
    L16:
        logger.severe(this.loggingName + " Found Corrupt LIST Chunk, starting at Odd Location:" + r3.getID() + ":" + r3.getSize());
        r10.position(r10.position() - 7);
        return true;
    L19:
        if (new WavFormatChunk(Utils.readFileDataIntoBufferLE(r10, (int) r3.getSize()), r3, r11).readChunk() == true) goto L29;
        return false;
    L23:
        if (new WavFactChunk(Utils.readFileDataIntoBufferLE(r10, (int) r3.getSize()), r3, r11).readChunk() == true) goto L29;
        return false;
    L26:
        if (r3.getSize() < 0) goto L33;
        logger.config(this.loggingName + " Skipping chunk bytes:" + r3.getSize() + " for " + r3.getID());
        r10.position(r10.position() + r3.getSize());
        if (r10.position() <= r10.size()) goto L29;
        String r12 = this.loggingName + " Failed to move to invalid position to " + r10.position() + " because file length is only " + r10.size() + " indicates invalid chunk";
        logger.severe(r12);
        throw new CannotReadException(r12);
    L33:
        String r13 = this.loggingName + " Not a valid header, unable to read a sensible size:Header" + r3.getID() + "Size:" + r3.getSize();
        logger.severe(r13);
        throw new CannotReadException(r13);
    }
}
