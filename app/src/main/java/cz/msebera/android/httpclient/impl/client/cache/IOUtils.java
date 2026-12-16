package cz.msebera.android.httpclient.impl.client.cache;

import cz.msebera.android.httpclient.HttpEntity;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes6.dex */
class IOUtils {
    IOUtils() {
    }

    static void closeSilently(Closeable r3) {
        r3.close();     // Catch: IOException -> L4
        return;
    }

    static void consume(HttpEntity r3) throws IOException {
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.isStreaming() == false) goto L10;
        InputStream r4 = r3.getContent();
        if (r4 == null) goto L11;
        r4.close();
        return;
    L11:
        return;
    }

    static void copy(InputStream r3, OutputStream r4) throws IOException {
        byte[] r5 = new byte[2048];
    L3:
        int r6 = r3.read(r5);
        if (r6 == (-1)) goto L6;
        r4.write(r5, 0, r6);
        goto L3
    }

    static void copyAndClose(InputStream r3, OutputStream r4) throws IOException {
        copy(r3, r4);     // Catch: IOException -> L4
        r3.close();     // Catch: IOException -> L4
        r4.close();     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        closeSilently(r3);
        closeSilently(r4);
        throw e;
    }

    static void copyFile(File r8, File r9) throws IOException {
        RandomAccessFile r3 = new RandomAccessFile(r8, "r");
        RandomAccessFile r10 = new RandomAccessFile(r9, "rw");
        FileChannel r4 = r3.getChannel();     // Catch: IOException -> L7
        FileChannel r7 = r10.getChannel();     // Catch: IOException -> L7
        r4.transferTo(0, r3.length(), r7);     // Catch: IOException -> L9
        r4.close();     // Catch: IOException -> L9
        r7.close();     // Catch: IOException -> L9
        r3.close();     // Catch: IOException -> L7
        r10.close();     // Catch: IOException -> L7
        return;
    L9:
        e = move-exception;
        closeSilently(r4);     // Catch: IOException -> L7
        closeSilently(r7);     // Catch: IOException -> L7
        throw e;     // Catch: IOException -> L7
    L7:
        e = move-exception;
        closeSilently(r3);
        closeSilently(r10);
        throw e;
    }
}
