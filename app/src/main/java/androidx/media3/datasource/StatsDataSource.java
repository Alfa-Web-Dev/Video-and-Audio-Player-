package androidx.media3.datasource;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class StatsDataSource implements DataSource {
    private long bytesRead;
    private final DataSource dataSource;
    private Uri lastOpenedUri;
    private Map<String, List<String>> lastResponseHeaders;

    public StatsDataSource(DataSource r3) {
        this.dataSource = (DataSource) Preconditions.t(r3);
        this.lastOpenedUri = Uri.EMPTY;
        this.lastResponseHeaders = Collections.EMPTY_MAP;
    }

    @Override // androidx.media3.datasource.DataSource
    public void addTransferListener(TransferListener r3) {
        Preconditions.t(r3);
        this.dataSource.addTransferListener(r3);
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() throws IOException {
        this.dataSource.close();
    }

    public long getBytesRead() {
        return this.bytesRead;
    }

    public Uri getLastOpenedUri() {
        return this.lastOpenedUri;
    }

    public Map<String, List<String>> getLastResponseHeaders() {
        return this.lastResponseHeaders;
    }

    @Override // androidx.media3.datasource.DataSource
    public Map<String, List<String>> getResponseHeaders() {
        return this.dataSource.getResponseHeaders();
    }

    @Override // androidx.media3.datasource.DataSource
    @Nullable
    public Uri getUri() {
        return this.dataSource.getUri();
    }

    @Override // androidx.media3.datasource.DataSource
    public long open(DataSpec r3) throws IOException {
        this.lastOpenedUri = r3.uri;
        this.lastResponseHeaders = Collections.EMPTY_MAP;
        long r4 = this.dataSource.open(r3);     // Catch: Throwable -> L9
        Uri r5 = getUri();
        if (r5 == null) goto L7;
        this.lastOpenedUri = r5;
    L7:
        this.lastResponseHeaders = getResponseHeaders();
        return r4;
    L9:
        th = move-exception;
        Uri r6 = getUri();
        if (r6 == null) goto L13;
        this.lastOpenedUri = r6;
    L13:
        this.lastResponseHeaders = getResponseHeaders();
        throw th;
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] r3, int r4, int r5) throws IOException {
        int r6 = this.dataSource.read(r3, r4, r5);
        if (r6 == (-1)) goto L5;
        this.bytesRead += (long) r6;
    L5:
        return r6;
    }

    public void resetBytesRead() {
        this.bytesRead = 0;
    }
}
