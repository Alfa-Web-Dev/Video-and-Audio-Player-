package androidx.media3.datasource;

import android.media.MediaDataSource;
import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class MediaDataSourceAdapter extends BaseDataSource {
    private long bytesRemaining;
    private final MediaDataSource mediaDataSource;
    private boolean opened;
    private long position;

    @Nullable
    private Uri uri;

    public MediaDataSourceAdapter(MediaDataSource r3, boolean r4) {
        super(r4);
        this.mediaDataSource = r3;
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() throws IOException {
        this.uri = null;
        if (this.opened == false) goto L6;
        this.opened = false;
        transferEnded();
        return;
    }

    @Override // androidx.media3.datasource.DataSource
    @Nullable
    public Uri getUri() {
        return this.uri;
    }

    @Override // androidx.media3.datasource.DataSource
    public long open(DataSpec r8) throws IOException {
        this.uri = r8.uri;
        this.position = r8.position;
        transferInitializing(r8);
        if (this.mediaDataSource.getSize() == (-1)) goto L10;
        if (this.position <= this.mediaDataSource.getSize()) goto L10;
        throw new DataSourceException(2008);
    L10:
        if (this.mediaDataSource.getSize() != (-1)) goto L12;
        this.bytesRemaining = -1;
    L13:
        long r3 = r8.length;
        if (r3 == (-1)) goto L20;
        long r4 = this.bytesRemaining;
        if (r4 == (-1)) goto L19;
        r3 = Math.min(r4, r3);
    L19:
        this.bytesRemaining = r3;
    L20:
        this.opened = true;
        transferStarted(r8);
        long r5 = r8.length;
        if (r5 == (-1)) goto L24;
        return r5;
    L24:
        return this.bytesRemaining;
    L12:
        this.bytesRemaining = this.mediaDataSource.getSize() - this.position;
        goto L13
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] r13, int r14, int r15) throws DataSourceException {
        if (r15 != 0) goto L5;
        return 0;
    L5:
        long r3 = this.bytesRemaining;
        if (r3 != 0) goto L9;
        return -1;
    L9:
        if (r3 == (-1)) goto L23;
        r15 = (int) Math.min(r3, r15);
    L23:
        int r16 = this.mediaDataSource.readAt(this.position, r13, r14, r15);     // Catch: IOException -> L20
        if (r16 != (-1)) goto L15;
        return -1;
    L15:
        long r4 = r16;
        this.position += r4;
        long r17 = this.bytesRemaining;
        if (r17 == (-1)) goto L18;
        this.bytesRemaining = r17 - r4;
    L18:
        bytesTransferred(r16);
        return r16;
    L20:
        e = move-exception;
        throw new DataSourceException(e, 2000);
    }
}
