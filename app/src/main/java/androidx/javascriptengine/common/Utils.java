package androidx.javascriptengine.common;

import android.content.res.AssetFileDescriptor;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes.dex */
public class Utils {
    private static final String TAG = "JavaScriptEngineUtils";

    private Utils() {
        throw new AssertionError();
    }

    public static /* synthetic */ void a(byte[] r3, OutputStream r4) {
        writeByteArrayToStream(r3, r4);
    }

    public static void checkAssetFileDescriptor(AssetFileDescriptor r6, boolean r7) {
        if (r6.getStartOffset() < 0) goto L33;
        if (r6.getLength() == (-1)) goto L12;
        if (r6.getLength() >= 0) goto L12;
        throw new IllegalArgumentException("AssetFileDescriptor should have valid length");
    L12:
        if (r6.getDeclaredLength() == (-1)) goto L19;
        if (r6.getDeclaredLength() >= 0) goto L19;
        throw new IllegalArgumentException("AssetFileDescriptor should have valid declared length");
    L19:
        if (r6.getLength() == (-1)) goto L21;
    L25:
        if (r7 == false) goto L27;
        return;
    L27:
        if (r6.getLength() == (-1)) goto L30;
        return;
    L30:
        throw new UnsupportedOperationException("AssetFileDescriptor should have known length");
    L21:
        if (r6.getStartOffset() == 0) goto L25;
        throw new UnsupportedOperationException("AssetFileDescriptor offset should be 0 for unknown length");
    L33:
        throw new IllegalArgumentException("AssetFileDescriptor offset should be >= 0");
    }

    public static void closeQuietly(Closeable r3) {
        if (r3 != null) goto L7;
        return;
    L7:
        r3.close();     // Catch: IOException -> L6
        return;
    }

    public static RuntimeException exceptionToRuntimeException(Exception r3) {
        if ((r3 instanceof RuntimeException) == false) goto L7;
        return (RuntimeException) r3;
    L7:
        return new RuntimeException(r3);
    }

    public static int getLastUTF8StartingByteIndex(byte[] r3) {
        int r4 = r3.length - 1;
    L3:
        if (r4 < 0) goto L8;
        if (isUTF8ContinuationByte(r3[r4]) == false) goto L6;
        r4 = r4 - 1;
        goto L3
    L6:
        return r4;
    L8:
        return -1;
    }

    public static boolean isUTF8ContinuationByte(byte r3) {
        if ((r3 & (-64)) != (-128)) goto L6;
        return true;
    L6:
        return false;
    }

    public static int readNBytes(InputStream r3, byte[] r4, int r5, int r6) throws IOException {
        int r7 = 0;
    L3:
        if (r7 >= r6) goto L8;
        int r8 = r3.read(r4, r5 + r7, r6 - r7);
        if (r8 < 0) goto L8;
        r7 = r7 + r8;
    L8:
        return r7;
    }

    public static byte[] readToBytes(AssetFileDescriptor r6, int r7, boolean r8) throws IOException, LengthLimitExceededException {
        checkAssetFileDescriptor(r6, false);     // Catch: Throwable -> L9
        int r3 = (int) r6.getLength();     // Catch: Throwable -> L9
        if (r6.getLength() <= r7) goto L11;
        if (r8 == false) goto L8;
    L12:
        byte[] r9 = new byte[r7];     // Catch: Throwable -> L9
        ParcelFileDescriptor r4 = r6.getParcelFileDescriptor();     // Catch: Throwable -> L9
    L20:
        th = move-exception;
        if (r4 != null) goto L32;
    L26:
        throw th;     // Catch: Throwable -> L9
    L32:
        r4.close();     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L9
        goto L26
    L14:
        if (readNBytes(new FileInputStream(r4.getFileDescriptor()), r9, 0, r7) != r7) goto L19;
        r4.close();     // Catch: Throwable -> L9
        r6.close();
        return r9;
    L19:
        throw new IOException("Couldn't read " + r7 + " bytes from the AssetFileDescriptor");     // Catch: Throwable -> L20
    L8:
        throw new LengthLimitExceededException("AssetFileDescriptor.getLength() should be <= " + r7);     // Catch: Throwable -> L9
    L11:
        r7 = r3;
    L9:
        th = move-exception;
        r6.close();
        throw th;
    }

    public static String readToString(AssetFileDescriptor r3, int r4, boolean r5) throws IOException, LengthLimitExceededException {
        byte[] r6 = readToBytes(r3, r4, r5);
        int r7 = r6.length;
        if (r5 == false) goto L6;
        r7 = getLastUTF8StartingByteIndex(r6);
    L6:
        return new String(r6, 0, r7, StandardCharsets.UTF_8);
    }

    public static void writeByteArrayToStream(byte[] r3, OutputStream r4) {
        r4.write(r3);     // Catch: Throwable -> L5 IOException -> L7
        r4.flush();     // Catch: Throwable -> L5 IOException -> L7
        closeQuietly(r4);
        return;
    L5:
        th = move-exception;
        closeQuietly(r4);
        throw th;
    L7:
        e = move-exception;
        Log.e(TAG, "Writing to outputStream failed", e);     // Catch: Throwable -> L5
        closeQuietly(r4);
    }

    public static AssetFileDescriptor writeBytesIntoPipeAsync(final byte[] r8, ExecutorService r9) throws IOException {
        ParcelFileDescriptor[] r3 = ParcelFileDescriptor.createPipe();
        ParcelFileDescriptor r4 = r3[0];
        final ParcelFileDescriptor.AutoCloseOutputStream r5 = new ParcelFileDescriptor.AutoCloseOutputStream(r3[1]);
        r9.execute(new b(r8, r5));     // Catch: RejectedExecutionException -> L6
        return new AssetFileDescriptor(r4, 0, r8.length);
    L6:
        e = move-exception;
        closeQuietly(r5);
        throw e;
    }
}
