package org.jaudiotagger.audio.flac;

import com.google.firebase.sessions.c;
import java.io.File;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.logging.Logger;
import okio.b;
import org.jaudiotagger.audio.aiff.a;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.flac.metadatablock.BlockType;
import org.jaudiotagger.audio.flac.metadatablock.MetadataBlockDataStreamInfo;
import org.jaudiotagger.audio.flac.metadatablock.MetadataBlockHeader;
import org.jaudiotagger.audio.generic.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class FlacInfoReader {
    public static Logger logger;

    static {
        logger = Logger.getLogger("org.jaudiotagger.audio.flac");
    }

    public FlacInfoReader() {
    }

    private int computeBitrate(long r3, float r5) {
        return (int) (((r3 / ((long) Utils.KILOBYTE_MULTIPLIER)) * ((long) Utils.BITS_IN_BYTE_MULTIPLIER)) / r5);
    }

    public int countMetaBlocks(File r8) throws CannotReadException, IOException {
        boolean r3 = false;
        FileChannel r4 = b.a(c.a(r8), new OpenOption[0]);
        new FlacStreamReader(r4, a.a(c.a(r8)) + " ").findStream();     // Catch: Throwable -> L7
        int r5 = 0;
    L4:
        if (r3 == true) goto L9;
        MetadataBlockHeader r6 = MetadataBlockHeader.readHeader(r4);     // Catch: Throwable -> L7
        logger.config(r8 + ":Found block:" + r6.getBlockType());     // Catch: Throwable -> L7
        r4.position(r4.position() + ((long) r6.getDataLength()));     // Catch: Throwable -> L7
        r3 = r6.isLastBlock();     // Catch: Throwable -> L7
        r5 = r5 + 1;
        goto L4
    L9:
        if (r4 == null) goto L11;
        r4.close();
    L11:
        return r5;
    L7:
        th = move-exception;
        throw th;     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        if (r4 != null) goto L20;
    L19:
        throw th;
    L20:
        r4.close();     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        th.addSuppressed(th);
        goto L19
    }

    public FlacAudioHeader read(Path r9) throws CannotReadException, IOException {
        logger.config(r9 + ":start");
        boolean r3 = false;
        FileChannel r4 = b.a(r9, new OpenOption[0]);
        new FlacStreamReader(r4, a.a(r9) + " ").findStream();     // Catch: Throwable -> L12
        MetadataBlockDataStreamInfo r5 = null;
    L4:
        if (r3 == true) goto L16;
        MetadataBlockHeader r6 = MetadataBlockHeader.readHeader(r4);     // Catch: Throwable -> L12
        logger.info(a.a(r9) + " " + r6.toString());     // Catch: Throwable -> L12
        if (r6.getBlockType() != BlockType.STREAMINFO) goto L14;
        r5 = new MetadataBlockDataStreamInfo(r6, r4);     // Catch: Throwable -> L12
        if (r5.isValid() == false) goto L11;
    L15:
        r3 = r6.isLastBlock();     // Catch: Throwable -> L12
        goto L4
    L11:
        throw new CannotReadException(r9 + ":FLAC StreamInfo not valid");     // Catch: Throwable -> L12
    L14:
        r4.position(r4.position() + ((long) r6.getDataLength()));     // Catch: Throwable -> L12
        goto L15
    L16:
        long r7 = r4.position();     // Catch: Throwable -> L12
        if (r5 == null) goto L22;
        FlacAudioHeader r10 = new FlacAudioHeader();     // Catch: Throwable -> L12
        r10.setNoOfSamples(Long.valueOf(r5.getNoOfSamples()));     // Catch: Throwable -> L12
        r10.setPreciseLength(r5.getPreciseLength());     // Catch: Throwable -> L12
        r10.setChannelNumber(r5.getNoOfChannels());     // Catch: Throwable -> L12
        r10.setSamplingRate(r5.getSamplingRate());     // Catch: Throwable -> L12
        r10.setBitsPerSample(r5.getBitsPerSample());     // Catch: Throwable -> L12
        r10.setEncodingType(r5.getEncodingType());     // Catch: Throwable -> L12
        r10.setLossless(true);     // Catch: Throwable -> L12
        r10.setMd5(r5.getMD5Signature());     // Catch: Throwable -> L12
        r10.setAudioDataLength(r4.size() - r7);     // Catch: Throwable -> L12
        r10.setAudioDataStartPosition(Long.valueOf(r7));     // Catch: Throwable -> L12
        r10.setAudioDataEndPosition(Long.valueOf(r4.size()));     // Catch: Throwable -> L12
        r10.setBitRate(computeBitrate(r10.getAudioDataLength().longValue(), r5.getPreciseLength()));     // Catch: Throwable -> L12
        r4.close();
        return r10;
    L22:
        throw new CannotReadException(r9 + ":Unable to find Flac StreamInfo");     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        if (r4 != null) goto L31;
    L30:
        throw th;
    L31:
        r4.close();     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        th.addSuppressed(th);
        goto L30
    }
}
