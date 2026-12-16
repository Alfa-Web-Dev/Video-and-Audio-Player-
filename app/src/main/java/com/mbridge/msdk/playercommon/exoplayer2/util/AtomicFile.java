package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.util.Log;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class AtomicFile {
    private static final String TAG = "AtomicFile";
    private final File backupName;
    private final File baseName;

    private static final class AtomicFileOutputStream extends OutputStream {
        private boolean closed;
        private final FileOutputStream fileOutputStream;

        public AtomicFileOutputStream(File r3) throws FileNotFoundException {
            this.closed = false;
            this.fileOutputStream = new FileOutputStream(r3);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.closed == false) goto L5;
            return;
        L5:
            this.closed = true;
            flush();
            this.fileOutputStream.getFD().sync();     // Catch: IOException -> L8
        L10:
            this.fileOutputStream.close();
            return;
        L8:
            e = move-exception;
            Log.w(AtomicFile.TAG, "Failed to sync file descriptor:", e);
            goto L10
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.fileOutputStream.flush();
        }

        @Override // java.io.OutputStream
        public void write(int r3) throws IOException {
            this.fileOutputStream.write(r3);
        }

        @Override // java.io.OutputStream
        public void write(@NonNull byte[] r3) throws IOException {
            this.fileOutputStream.write(r3);
        }

        @Override // java.io.OutputStream
        public void write(@NonNull byte[] r3, int r4, int r5) throws IOException {
            this.fileOutputStream.write(r3, r4, r5);
        }
    }

    public AtomicFile(File r3) {
        this.baseName = r3;
        this.backupName = new File(r3.getPath() + ".bak");
    }

    private void restoreBackup() {
        if (this.backupName.exists() == false) goto L6;
        this.baseName.delete();
        this.backupName.renameTo(this.baseName);
        return;
    }

    public void delete() {
        this.baseName.delete();
        this.backupName.delete();
    }

    public void endWrite(OutputStream r3) throws IOException {
        r3.close();
        this.backupName.delete();
    }

    public InputStream openRead() throws FileNotFoundException {
        restoreBackup();
        return new FileInputStream(this.baseName);
    }

    public OutputStream startWrite() throws IOException {
        if (this.baseName.exists() == true) goto L5;
    L24:
        return new AtomicFileOutputStream(this.baseName);
    L12:
        e = move-exception;
        if (this.baseName.getParentFile().mkdirs() == false) goto L21;
        return new AtomicFileOutputStream(this.baseName);
    L17:
        e = move-exception;
        throw new IOException("Couldn't create " + this.baseName, e);
    L21:
        throw new IOException("Couldn't create directory " + this.baseName, e);
    L5:
        if (this.backupName.exists() == false) goto L7;
        this.baseName.delete();
        goto L24
    L7:
        if (this.baseName.renameTo(this.backupName) == true) goto L24;
        Log.w(TAG, "Couldn't rename file " + this.baseName + " to backup file " + this.backupName);
        goto L24
    }
}
