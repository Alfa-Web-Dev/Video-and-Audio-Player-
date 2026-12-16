package org.jaudiotagger.audio.wav;

import com.google.common.io.l;
import com.google.firebase.sessions.c;
import java.io.File;
import java.io.IOException;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.logging.Logger;
import kotlin.io.path.c0;
import okio.b;
import okio.h;
import okio.i;
import org.jaudiotagger.audio.aiff.a;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.iff.ChunkHeader;
import org.jaudiotagger.audio.iff.IffHeaderChunk;
import org.jaudiotagger.logging.Hex;

/* JADX INFO: loaded from: classes7.dex */
public class WavCleaner {
    public static Logger logger;
    private String loggingName;
    private Path path;

    /* JADX INFO: renamed from: org.jaudiotagger.audio.wav.WavCleaner$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$jaudiotagger$audio$wav$WavChunkType = null;

        static {
            int[] r3 = new int[WavChunkType.values().length];
            $SwitchMap$org$jaudiotagger$audio$wav$WavChunkType = r3;
            r3[WavChunkType.DATA.ordinal()] = 1;     // Catch: NoSuchFieldError -> L5
            return;
        }
    }

    static {
        logger = Logger.getLogger("org.jaudiotagger.audio.wav");
    }

    public WavCleaner(Path r3) {
        this.path = r3;
        this.loggingName = a.a(c0.a(r3));
    }

    private int findEndOfDataChunk() throws Exception {
        FileChannel r3 = b.a(this.path, new OpenOption[]{i.a(), h.a()});
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        if (r3 != null) goto L27;
    L24:
        throw th;
    L27:
        r3.close();     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        th.addSuppressed(th);
        goto L24
    L4:
        if (WavRIFFHeader.isValidHeader(r3) == true) goto L6;
    L14:
        if (r3 == null) goto L16;
        r3.close();
    L16:
        return 0;
    L6:
        if (r3.position() >= r3.size()) goto L14;
        int r4 = readChunk(r3);     // Catch: Throwable -> L12
        if (r4 <= 0) goto L6;
        r3.truncate(r3.position());     // Catch: Throwable -> L12
        r3.close();
        return r4;
    }

    public static void main(String[] r3) throws Exception {
        recursiveDelete(com.google.common.io.a.a("E:\\MQ\\Schubert, F\\The Last Six Years, vol 4-Imogen Cooper", new String[0]));
    }

    private int readChunk(FileChannel r10) throws IOException, CannotReadException {
        ChunkHeader r3 = new ChunkHeader(ByteOrder.LITTLE_ENDIAN);
        if (r3.readHeader(r10) == true) goto L5;
        return 0;
    L5:
        String r4 = r3.getID();
        logger.config(this.loggingName + " Reading Chunk:" + r4 + ":starting at:" + Hex.asDecAndHex(r3.getStartLocationInFile()) + ":sizeIncHeader:" + (r3.getSize() + 8));
        WavChunkType r5 = WavChunkType.get(r4);
        if (r5 == null) goto L13;
        if (AnonymousClass1.$SwitchMap$org$jaudiotagger$audio$wav$WavChunkType[r5.ordinal()] == 1) goto L10;
        logger.config(this.loggingName + " Skipping chunk bytes:" + r3.getSize());
        r10.position(r10.position() + r3.getSize());
    L15:
        IffHeaderChunk.ensureOnEqualBoundary(r10, r3);
        return 0;
    L10:
        r10.position(r10.position() + r3.getSize());
        return (int) r10.position();
    L13:
        if (r3.getSize() < 0) goto L17;
        logger.severe(this.loggingName + " Skipping chunk bytes:" + r3.getSize() + " for" + r3.getID());
        r10.position(r10.position() + r3.getSize());
        goto L15
    L17:
        String r11 = this.loggingName + " Not a valid header, unable to read a sensible size:Header" + r3.getID() + "Size:" + r3.getSize();
        logger.severe(r11);
        throw new CannotReadException(r11);
    }

    private static void recursiveDelete(Path r5) throws Exception {
        File[] r6 = l.a(r5).listFiles();
        int r3 = r6.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L15;
        File r7 = r6[r4];
        if (r7.isFile() == false) goto L12;
        if (r7.getName().endsWith(".WAV") == false) goto L9;
    L10:
        new WavCleaner(c.a(r7)).clean();
    L14:
        r4 = r4 + 1;
        goto L3
    L9:
        if (r7.getName().endsWith(".wav") == true) goto L10;
    L12:
        if (r7.isDirectory() == false) goto L14;
        recursiveDelete(c.a(r7));
        goto L14
    }

    public void clean() throws Exception {
        System.out.println("EndOfDataChunk:" + Hex.asHex(findEndOfDataChunk()));
    }
}
