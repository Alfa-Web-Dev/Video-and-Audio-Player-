package com.mbridge.msdk.playercommon.exoplayer2.offline;

import com.mbridge.msdk.playercommon.exoplayer2.util.AtomicFile;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class ActionFile {
    static final int VERSION = 0;
    private final File actionFile;
    private final AtomicFile atomicFile;

    public ActionFile(File r3) {
        this.actionFile = r3;
        this.atomicFile = new AtomicFile(r3);
    }

    public DownloadAction[] load(DownloadAction.Deserializer... r7) throws IOException {
        int r3 = 0;
        if (this.actionFile.exists() == true) goto L21;
        return new DownloadAction[0];
    L21:
        InputStream r4 = this.atomicFile.openRead();     // Catch: Throwable -> L13
        DataInputStream r5 = new DataInputStream(r4);     // Catch: Throwable -> L13
        int r6 = r5.readInt();     // Catch: Throwable -> L13
        if (r6 > 0) goto L18;
        int r8 = r5.readInt();     // Catch: Throwable -> L13
        DownloadAction[] r9 = new DownloadAction[r8];     // Catch: Throwable -> L13
    L10:
        if (r3 >= r8) goto L15;
        r9[r3] = DownloadAction.deserializeFromStream(r7, r5);     // Catch: Throwable -> L13
        r3 = r3 + 1;
        goto L10
    L15:
        Util.closeQuietly(r4);
        return r9;
    L18:
        throw new IOException("Unsupported action file version: " + r6);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        Util.closeQuietly(null);
        throw th;
    }

    public void store(DownloadAction... r6) throws IOException {
        DataOutputStream r3 = null;
        DataOutputStream r4 = new DataOutputStream(this.atomicFile.startWrite());     // Catch: Throwable -> L14
        int r5 = 0;
        r4.writeInt(0);     // Catch: Throwable -> L8
        r4.writeInt(r6.length);     // Catch: Throwable -> L8
        int r7 = r6.length;     // Catch: Throwable -> L8
    L6:
        if (r5 >= r7) goto L10;
        DownloadAction.serializeToStream(r6[r5], r4);     // Catch: Throwable -> L8
        r5 = r5 + 1;     // Catch: Throwable -> L8
        goto L6
    L10:
        this.atomicFile.endWrite(r4);     // Catch: Throwable -> L8
        Util.closeQuietly(null);
        return;
    L8:
        th = th;
        r3 = r4;
    L15:
        Util.closeQuietly(r3);
        throw th;
    L14:
        th = th;
        goto L15
    }
}
