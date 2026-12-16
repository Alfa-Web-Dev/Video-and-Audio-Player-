package androidx.media3.datasource;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class TeeDataSource implements DataSource {
    private long bytesRemaining;
    private final DataSink dataSink;
    private boolean dataSinkNeedsClosing;
    private final DataSource upstream;

    public TeeDataSource(DataSource r3, DataSink r4) {
        this.upstream = (DataSource) Preconditions.t(r3);
        this.dataSink = (DataSink) Preconditions.t(r4);
    }

    @Override // androidx.media3.datasource.DataSource
    public void addTransferListener(TransferListener r3) {
        Preconditions.t(r3);
        this.upstream.addTransferListener(r3);
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() throws IOException {
        this.upstream.close();     // Catch: Throwable -> L8
        if (this.dataSinkNeedsClosing == false) goto L15;
        this.dataSinkNeedsClosing = false;
        this.dataSink.close();
        return;
    L15:
        return;
    L8:
        th = move-exception;
        if (this.dataSinkNeedsClosing == false) goto L12;
        this.dataSinkNeedsClosing = false;
        this.dataSink.close();
    L12:
        throw th;
    }

    @Override // androidx.media3.datasource.DataSource
    public Map<String, List<String>> getResponseHeaders() {
        return this.upstream.getResponseHeaders();
    }

    @Override // androidx.media3.datasource.DataSource
    @Nullable
    public Uri getUri() {
        return this.upstream.getUri();
    }

    @Override // androidx.media3.datasource.DataSource
    public long open(DataSpec r9) throws IOException {
        long r3 = this.upstream.open(r9);
        this.bytesRemaining = r3;
        if (r3 != 0) goto L6;
        return 0;
    L6:
        if (r9.length == (-1)) goto L8;
    L10:
        this.dataSinkNeedsClosing = true;
        this.dataSink.open(r9);
        return this.bytesRemaining;
    L8:
        if (r3 == (-1)) goto L10;
        r9 = r9.subrange(0, r3);
        goto L10
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] r5, int r6, int r7) throws IOException {
        if (this.bytesRemaining != 0) goto L6;
        return -1;
    L6:
        int r8 = this.upstream.read(r5, r6, r7);
        if (r8 <= 0) goto L11;
        this.dataSink.write(r5, r6, r8);
        long r9 = this.bytesRemaining;
        if (r9 == (-1)) goto L11;
        this.bytesRemaining = r9 - ((long) r8);
    L11:
        return r8;
    }
}
