package androidx.profileinstaller;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.FileLock;
import java.nio.charset.StandardCharsets;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes2.dex */
class Encoding {
    static final int SIZEOF_BYTE = 8;
    static final int UINT_16_SIZE = 2;
    static final int UINT_32_SIZE = 4;
    static final int UINT_8_SIZE = 1;

    private Encoding() {
    }

    static int bitsToBytes(int r3) {
        return ((r3 + 7) & (-8)) / 8;
    }

    static byte[] compress(@NonNull byte[] r3) throws IOException {
        Deflater r4 = new Deflater(1);
        ByteArrayOutputStream r5 = new ByteArrayOutputStream();
        DeflaterOutputStream r6 = new DeflaterOutputStream(r5, r4);     // Catch: Throwable -> L8
        r6.write(r3);     // Catch: Throwable -> L10
        r6.close();     // Catch: Throwable -> L8
        r4.end();
        return r5.toByteArray();
    L10:
        th = move-exception;
        r6.close();     // Catch: Throwable -> L13
    L15:
        throw th;     // Catch: Throwable -> L8
    L13:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        r4.end();
        throw th;
    }

    @NonNull
    static RuntimeException error(@Nullable String r3) {
        return new IllegalStateException(r3);
    }

    @NonNull
    static byte[] read(@NonNull InputStream r3, int r4) throws IOException {
        byte[] r5 = new byte[r4];
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L9;
        int r7 = r3.read(r5, r6, r4 - r6);
        if (r7 < 0) goto L8;
        r6 = r6 + r7;
        goto L3
    L8:
        throw error("Not enough bytes to read: " + r4);
    L9:
        return r5;
    }

    @NonNull
    static byte[] readCompressed(@NonNull InputStream r8, int r9, int r10) throws IOException {
        Inflater r3 = new Inflater();
        byte[] r4 = new byte[r10];     // Catch: Throwable -> L15
        byte[] r5 = new byte[2048];     // Catch: Throwable -> L15
        int r6 = 0;
        int r7 = 0;
    L5:
        if (r3.finished() == true) goto L22;
        if (r3.needsDictionary() == true) goto L22;
        if (r6 >= r9) goto L22;
        int r11 = r8.read(r5);     // Catch: Throwable -> L15
        if (r11 < 0) goto L21;
        r3.setInput(r5, 0, r11);     // Catch: Throwable -> L15
        r7 = r7 + r3.inflate(r4, r7, r10 - r7);
        r6 = r6 + r11;
        goto L5
    L17:
        e = move-exception;
        throw error(e.getMessage());     // Catch: Throwable -> L15
    L21:
        throw error("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + r9 + " bytes");     // Catch: Throwable -> L15
    L22:
        if (r6 != r9) goto L30;
        if (r3.finished() == false) goto L28;
        r3.end();
        return r4;
    L28:
        throw error("Inflater did not finish");     // Catch: Throwable -> L15
    L30:
        throw error("Didn't read enough bytes during decompression. expected=" + r9 + " actual=" + r6);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        r3.end();
        throw th;
    }

    @NonNull
    static String readString(InputStream r3, int r4) throws IOException {
        return new String(read(r3, r4), StandardCharsets.UTF_8);
    }

    static long readUInt(@NonNull InputStream r6, int r7) throws IOException {
        byte[] r8 = read(r6, r7);
        long r3 = 0;
        int r4 = 0;
    L3:
        if (r4 >= r7) goto L5;
        r3 = r3 + (((long) (r8[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << (r4 * 8));
        r4 = r4 + 1;
        goto L3
    L5:
        return r3;
    }

    static int readUInt16(@NonNull InputStream r3) throws IOException {
        return (int) readUInt(r3, 2);
    }

    static long readUInt32(@NonNull InputStream r3) throws IOException {
        return readUInt(r3, 4);
    }

    static int readUInt8(@NonNull InputStream r3) throws IOException {
        return (int) readUInt(r3, 1);
    }

    static int utf8Length(@NonNull String r3) {
        return r3.getBytes(StandardCharsets.UTF_8).length;
    }

    static void writeAll(@NonNull InputStream r3, @NonNull OutputStream r4, @Nullable FileLock r5) throws IOException {
        if (r5 == null) goto L11;
        if (r5.isValid() == false) goto L11;
        byte[] r6 = new byte[512];
    L6:
        int r7 = r3.read(r6);
        if (r7 <= 0) goto L9;
        r4.write(r6, 0, r7);
        goto L6
    L9:
        return;
    L11:
        throw new IOException("Unable to acquire a lock on the underlying file channel.");
    }

    static void writeCompressed(@NonNull OutputStream r3, byte[] r4) throws IOException {
        writeUInt32(r3, r4.length);
        byte[] r5 = compress(r4);
        writeUInt32(r3, r5.length);
        r3.write(r5);
    }

    static void writeString(@NonNull OutputStream r3, @NonNull String r4) throws IOException {
        r3.write(r4.getBytes(StandardCharsets.UTF_8));
    }

    static void writeUInt(@NonNull OutputStream r6, long r7, int r9) throws IOException {
        byte[] r3 = new byte[r9];
        int r4 = 0;
    L3:
        if (r4 >= r9) goto L5;
        r3[r4] = (byte) ((r7 >> (r4 * 8)) & 255);
        r4 = r4 + 1;
        goto L3
    L5:
        r6.write(r3);
    }

    static void writeUInt16(@NonNull OutputStream r3, int r4) throws IOException {
        writeUInt(r3, r4, 2);
    }

    static void writeUInt32(@NonNull OutputStream r3, long r4) throws IOException {
        writeUInt(r3, r4, 4);
    }

    static void writeUInt8(@NonNull OutputStream r3, int r4) throws IOException {
        writeUInt(r3, r4, 1);
    }
}
