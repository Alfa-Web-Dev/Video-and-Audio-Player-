package androidx.media3.exoplayer.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSourceInputStream;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.StatsDataSource;
import androidx.media3.exoplayer.source.LoadEventInfo;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class ParsingLoadable<T> implements Loader.Loadable {
    private final StatsDataSource dataSource;
    public final DataSpec dataSpec;
    public final long loadTaskId;
    private final Parser<? extends T> parser;

    @Nullable
    private volatile T result;
    public final int type;

    public interface Parser<T> {
        T parse(Uri r3, InputStream r4) throws IOException;
    }

    public ParsingLoadable(DataSource r3, Uri r4, int r5, Parser<? extends T> r6) {
        this(r3, new DataSpec.Builder().setUri(r4).setFlags(1).build(), r5, r6);
    }

    public static <T> T load(DataSource r3, Parser<? extends T> r4, Uri r5, int r6) throws IOException {
        ParsingLoadable r7 = new ParsingLoadable(r3, r5, r6, r4);
        r7.load();
        return (T) Preconditions.t(r7.getResult());
    }

    public long bytesLoaded() {
        return this.dataSource.getBytesRead();
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public final void cancelLoad() {
    }

    public Map<String, List<String>> getResponseHeaders() {
        return this.dataSource.getLastResponseHeaders();
    }

    @Nullable
    public final T getResult() {
        return this.result;
    }

    public Uri getUri() {
        return this.dataSource.getLastOpenedUri();
    }

    public ParsingLoadable(DataSource r3, DataSpec r4, int r5, Parser<? extends T> r6) {
        this.dataSource = new StatsDataSource(r3);
        this.dataSpec = r4;
        this.type = r5;
        this.parser = r6;
        this.loadTaskId = LoadEventInfo.getNewId();
    }

    public static <T> T load(DataSource r3, Parser<? extends T> r4, DataSpec r5, int r6) throws IOException {
        ParsingLoadable r7 = new ParsingLoadable(r3, r5, r6, r4);
        r7.load();
        return (T) Preconditions.t(r7.getResult());
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public final void load() throws IOException {
        this.dataSource.resetBytesRead();
        DataSourceInputStream r3 = new DataSourceInputStream(this.dataSource, this.dataSpec);
        r3.open();     // Catch: Throwable -> L6
        Uri r4 = (Uri) Preconditions.t(this.dataSource.getUri());     // Catch: Throwable -> L6
        this.result = this.parser.parse(r4, r3);     // Catch: Throwable -> L6
        Util.closeQuietly(r3);
        return;
    L6:
        th = move-exception;
        Util.closeQuietly(r3);
        throw th;
    }
}
