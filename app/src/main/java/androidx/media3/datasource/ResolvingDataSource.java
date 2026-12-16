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
public final class ResolvingDataSource implements DataSource {
    private final Resolver resolver;
    private final DataSource upstreamDataSource;
    private boolean upstreamOpened;

    public static final class Factory implements DataSource.Factory {
        private final Resolver resolver;
        private final DataSource.Factory upstreamFactory;

        public Factory(DataSource.Factory r3, Resolver r4) {
            this.upstreamFactory = r3;
            this.resolver = r4;
        }

        @Override // androidx.media3.datasource.DataSource.Factory
        public /* bridge */ /* synthetic */ DataSource createDataSource() {
            return createDataSource();
        }

        @Override // androidx.media3.datasource.DataSource.Factory
        public ResolvingDataSource createDataSource() {
            return new ResolvingDataSource(this.upstreamFactory.createDataSource(), this.resolver);
        }
    }

    public interface Resolver {
        DataSpec resolveDataSpec(DataSpec r3) throws IOException;

        default Uri resolveReportedUri(Uri r3) {
            return r3;
        }
    }

    public ResolvingDataSource(DataSource r3, Resolver r4) {
        this.upstreamDataSource = r3;
        this.resolver = r4;
    }

    @Override // androidx.media3.datasource.DataSource
    public void addTransferListener(TransferListener r3) {
        Preconditions.t(r3);
        this.upstreamDataSource.addTransferListener(r3);
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() throws IOException {
        if (this.upstreamOpened == false) goto L6;
        this.upstreamOpened = false;
        this.upstreamDataSource.close();
        return;
    }

    @Override // androidx.media3.datasource.DataSource
    public Map<String, List<String>> getResponseHeaders() {
        return this.upstreamDataSource.getResponseHeaders();
    }

    @Override // androidx.media3.datasource.DataSource
    @Nullable
    public Uri getUri() {
        Uri r3 = this.upstreamDataSource.getUri();
        if (r3 != null) goto L7;
        return null;
    L7:
        return this.resolver.resolveReportedUri(r3);
    }

    @Override // androidx.media3.datasource.DataSource
    public long open(DataSpec r3) throws IOException {
        DataSpec r4 = this.resolver.resolveDataSpec(r3);
        this.upstreamOpened = true;
        return this.upstreamDataSource.open(r4);
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] r3, int r4, int r5) throws IOException {
        return this.upstreamDataSource.read(r3, r4, r5);
    }
}
