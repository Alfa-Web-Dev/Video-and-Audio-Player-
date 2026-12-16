package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class ParsingLoadable<T> implements Loader.Loadable {
    private volatile long bytesLoaded;
    private final DataSource dataSource;
    public final DataSpec dataSpec;
    private final Parser<? extends T> parser;
    private volatile T result;
    public final int type;

    public interface Parser<T> {
        T parse(Uri r3, InputStream r4) throws IOException;
    }

    public ParsingLoadable(DataSource r3, Uri r4, int r5, Parser<? extends T> r6) {
        this(r3, new DataSpec(r4, 3), r5, r6);
    }

    public static <T> T load(DataSource r3, Parser<? extends T> r4, Uri r5) throws IOException {
        ParsingLoadable r6 = new ParsingLoadable(r3, r5, 0, r4);
        r6.load();
        return (T) r6.getResult();
    }

    public long bytesLoaded() {
        return this.bytesLoaded;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.Loader.Loadable
    public final void cancelLoad() {
    }

    public final T getResult() {
        return this.result;
    }

    public ParsingLoadable(DataSource r3, DataSpec r4, int r5, Parser<? extends T> r6) {
        this.dataSource = r3;
        this.dataSpec = r4;
        this.type = r5;
        this.parser = r6;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.Loader.Loadable
    public final void load() throws IOException {
        DataSourceInputStream r3 = new DataSourceInputStream(this.dataSource, this.dataSpec);
        r3.open();     // Catch: Throwable -> L6
        this.result = this.parser.parse(this.dataSource.getUri(), r3);     // Catch: Throwable -> L6
        this.bytesLoaded = r3.bytesRead();
        Util.closeQuietly(r3);
        return;
    L6:
        th = move-exception;
        this.bytesLoaded = r3.bytesRead();
        Util.closeQuietly(r3);
        throw th;
    }
}
