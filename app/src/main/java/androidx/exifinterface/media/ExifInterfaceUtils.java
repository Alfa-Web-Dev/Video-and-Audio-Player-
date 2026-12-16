package androidx.exifinterface.media;

import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.system.ErrnoException;
import android.system.Os;
import android.util.Log;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import java.io.Closeable;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
class ExifInterfaceUtils {
    private static final String TAG = "ExifInterfaceUtils";

    @RequiresApi(21)
    static class Api21Impl {
        private Api21Impl() {
        }

        @DoNotInline
        static void close(FileDescriptor r3) throws ErrnoException {
            Os.close(r3);
        }

        @DoNotInline
        static FileDescriptor dup(FileDescriptor r3) throws ErrnoException {
            return Os.dup(r3);
        }

        @DoNotInline
        static long lseek(FileDescriptor r3, long r4, int r5) throws ErrnoException {
            return Os.lseek(r3, r4, r5);
        }
    }

    @RequiresApi(23)
    static class Api23Impl {
        private Api23Impl() {
        }

        @DoNotInline
        static void setDataSource(MediaMetadataRetriever r3, MediaDataSource r4) {
            r3.setDataSource(r4);
        }
    }

    private ExifInterfaceUtils() {
    }

    static String byteArrayToHexString(byte[] r4) {
        StringBuilder r3 = new StringBuilder(r4.length * 2);
        int r5 = 0;
    L4:
        if (r5 >= r4.length) goto L7;
        r3.append(String.format("%02x", new Object[]{Byte.valueOf(r4[r5])}));
        r5 = r5 + 1;
        goto L4
    L7:
        return r3.toString();
    }

    static void closeFileDescriptor(FileDescriptor r3) {
        Api21Impl.close(r3);     // Catch: Exception -> L4
        return;
    L4:
        Log.e(TAG, "Error closing fd.");
    }

    static void closeQuietly(Closeable r3) {
        if (r3 != null) goto L9;
        return;
    L9:
        r3.close();     // Catch: Exception -> L8 RuntimeException -> L5
        return;
    L5:
        e = move-exception;
        throw e;
    }

    static long[] convertToLongArray(Object r4) {
        if ((r4 instanceof int[]) == false) goto L10;
        int[] r5 = (int[]) r4;
        long[] r3 = new long[r5.length];
        int r6 = 0;
    L6:
        if (r6 >= r5.length) goto L8;
        r3[r6] = r5[r6];
        r6 = r6 + 1;
        goto L6
    L8:
        return r3;
    L10:
        if ((r4 instanceof long[]) == true) goto L12;
        return null;
    L12:
        return (long[]) r4;
    }

    static int copy(InputStream r5, OutputStream r6) throws IOException {
        byte[] r3 = new byte[8192];
        int r4 = 0;
    L3:
        int r7 = r5.read(r3);
        if (r7 == (-1)) goto L6;
        r4 = r4 + r7;
        r6.write(r3, 0, r7);
        goto L3
    L6:
        return r4;
    }

    static long parseSubSeconds(String r6) {
        int r3 = Math.min(r6.length(), 3);     // Catch: NumberFormatException -> L6
        long r4 = Long.parseLong(r6.substring(0, r3));     // Catch: NumberFormatException -> L6
    L3:
        if (r3 >= 3) goto L5;
        r4 = r4 * 10;
        r3 = r3 + 1;
        goto L3
    L5:
        return r4;
    L6:
        return 0;
    }

    static boolean startsWith(byte[] r4, byte[] r5) {
        if (r4 == null) goto L18;
        if (r5 == null) goto L18;
        if (r4.length >= r5.length) goto L9;
        return false;
    L9:
        int r3 = 0;
    L11:
        if (r3 >= r5.length) goto L16;
        if (r4[r3] != r5[r3]) goto L14;
        r3 = r3 + 1;
        goto L11
    L14:
        return false;
    L16:
        return true;
    L18:
        return false;
    }

    static void copy(InputStream r5, OutputStream r6, int r7) throws IOException {
        byte[] r3 = new byte[8192];
    L3:
        if (r7 <= 0) goto L9;
        int r4 = Math.min(r7, 8192);
        int r8 = r5.read(r3, 0, r4);
        if (r8 != r4) goto L8;
        r7 = r7 - r8;
        r6.write(r3, 0, r8);
        goto L3
    L8:
        throw new IOException("Failed to copy the given amount of bytes from the inputstream to the output stream.");
    }
}
