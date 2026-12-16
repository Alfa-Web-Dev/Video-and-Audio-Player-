package com.mbridge.msdk.playercommon.exoplayer2.offline;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public abstract class DownloadAction {
    public final byte[] data;
    public final boolean isRemoveAction;
    public final String type;
    public final Uri uri;
    public final int version;

    public static abstract class Deserializer {
        public final String type;
        public final int version;

        public Deserializer(String r3, int r4) {
            this.type = r3;
            this.version = r4;
        }

        public abstract DownloadAction readFromStream(int r3, DataInputStream r4) throws IOException;
    }

    protected DownloadAction(String r3, int r4, Uri r5, boolean r6, @Nullable byte[] r7) {
        this.type = r3;
        this.version = r4;
        this.uri = r5;
        this.isRemoveAction = r6;
        if (r7 != null) goto L6;
        r7 = new byte[0];
    L6:
        this.data = r7;
    }

    public static DownloadAction deserializeFromStream(Deserializer[] r6, InputStream r7) throws IOException {
        DataInputStream r3 = new DataInputStream(r7);
        String r8 = r3.readUTF();
        int r4 = r3.readInt();
        int r5 = r6.length;
        int r9 = 0;
    L3:
        if (r9 >= r5) goto L12;
        Deserializer r10 = r6[r9];
        if (r8.equals(r10.type) == false) goto L10;
        if (r10.version < r4) goto L10;
        return r10.readFromStream(r4, r3);
    L10:
        r9 = r9 + 1;
        goto L3
    L12:
        throw new DownloadException("No deserializer found for:" + r8 + ", " + r4);
    }

    public static void serializeToStream(DownloadAction r3, OutputStream r4) throws IOException {
        DataOutputStream r5 = new DataOutputStream(r4);
        r5.writeUTF(r3.type);
        r5.writeInt(r3.version);
        r3.writeToStream(r5);
        r5.flush();
    }

    protected abstract Downloader createDownloader(DownloaderConstructorHelper r3);

    public boolean equals(@Nullable Object r4) {
        if (r4 != null) goto L5;
    L19:
        return false;
    L5:
        if (getClass() != r4.getClass()) goto L19;
        DownloadAction r5 = (DownloadAction) r4;
        if (this.type.equals(r5.type) == false) goto L19;
        if (this.version != r5.version) goto L19;
        if (this.uri.equals(r5.uri) == false) goto L19;
        if (this.isRemoveAction != r5.isRemoveAction) goto L19;
        if (Arrays.equals(this.data, r5.data) == false) goto L19;
        return true;
    }

    public int hashCode() {
        return (((this.uri.hashCode() * 31) + (this.isRemoveAction ? 1 : 0)) * 31) + Arrays.hashCode(this.data);
    }

    public boolean isSameMedia(DownloadAction r3) {
        return this.uri.equals(r3.uri);
    }

    public final byte[] toByteArray() {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        serializeToStream(this, r3);     // Catch: IOException -> L6
        return r3.toByteArray();
    L7:
        throw new IllegalStateException();
    }

    protected abstract void writeToStream(DataOutputStream r3) throws IOException;
}
