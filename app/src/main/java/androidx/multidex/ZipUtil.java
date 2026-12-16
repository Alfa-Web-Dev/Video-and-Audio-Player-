package androidx.multidex;

import androidx.media3.muxer.MuxerUtil;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.zip.CRC32;
import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes2.dex */
final class ZipUtil {
    private static final int BUFFER_SIZE = 16384;
    private static final int ENDHDR = 22;
    private static final int ENDSIG = 101010256;

    static class CentralDirectory {
        long offset;
        long size;

        CentralDirectory() {
        }
    }

    ZipUtil() {
    }

    static long computeCrcOfCentralDir(RandomAccessFile r9, CentralDirectory r10) throws IOException {
        CRC32 r3 = new CRC32();
        long r4 = r10.size;
        r9.seek(r10.offset);
        int r11 = (int) Math.min(16384, r4);
        byte[] r5 = new byte[16384];
        int r12 = r9.read(r5, 0, r11);
    L4:
        if (r12 == (-1)) goto L10;
        r3.update(r5, 0, r12);
        r4 = r4 - ((long) r12);
        if (r4 == 0) goto L10;
        r12 = r9.read(r5, 0, (int) Math.min(16384, r4));
    L10:
        return r3.getValue();
    }

    static CentralDirectory findCentralDirectory(RandomAccessFile r8) throws IOException, ZipException {
        long r3 = r8.length();
        long r4 = r3 - 22;
        long r5 = 0;
        if (r4 < 0) goto L19;
        long r6 = r3 - 65558;
        if (r6 < 0) goto L8;
        r5 = r6;
    L8:
        int r7 = Integer.reverseBytes(ENDSIG);
    L9:
        r8.seek(r4);
        if (r8.readInt() == r7) goto L11;
        r4 = r4 - 1;
        if (r4 >= r5) goto L9;
        throw new ZipException("End Of Central Directory signature not found");
    L11:
        r8.skipBytes(2);
        r8.skipBytes(2);
        r8.skipBytes(2);
        r8.skipBytes(2);
        CentralDirectory r9 = new CentralDirectory();
        r9.size = ((long) Integer.reverseBytes(r8.readInt())) & MuxerUtil.UNSIGNED_INT_MAX_VALUE;
        r9.offset = ((long) Integer.reverseBytes(r8.readInt())) & MuxerUtil.UNSIGNED_INT_MAX_VALUE;
        return r9;
    L19:
        throw new ZipException("File too short to be a zip file: " + r8.length());
    }

    static long getZipCrc(File r3) throws IOException {
        RandomAccessFile r4 = new RandomAccessFile(r3, "r");
        long r5 = computeCrcOfCentralDir(r4, findCentralDirectory(r4));     // Catch: Throwable -> L6
        r4.close();
        return r5;
    L6:
        th = move-exception;
        r4.close();
        throw th;
    }
}
