package androidx.media3.exoplayer.offline;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.media3.common.StreamKey;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.offline.FilterableManifest;
import androidx.media3.exoplayer.upstream.ParsingLoadable;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class FilteringManifestParser<T extends FilterableManifest<T>> implements ParsingLoadable.Parser<T> {
    private final ParsingLoadable.Parser<? extends T> parser;

    @Nullable
    private final List<StreamKey> streamKeys;

    public FilteringManifestParser(ParsingLoadable.Parser<? extends T> r3, @Nullable List<StreamKey> r4) {
        this.parser = r3;
        this.streamKeys = r4;
    }

    @Override // androidx.media3.exoplayer.upstream.ParsingLoadable.Parser
    public /* bridge */ /* synthetic */ Object parse(Uri r3, InputStream r4) throws IOException {
        return parse(r3, r4);
    }

    @Override // androidx.media3.exoplayer.upstream.ParsingLoadable.Parser
    public T parse(Uri r3, InputStream r4) throws IOException {
        T r5 = this.parser.parse(r3, r4);
        List<StreamKey> r6 = this.streamKeys;
        if (r6 != null) goto L5;
        return r5;
    L5:
        if (r6.isEmpty() == false) goto L8;
        return r5;
    L8:
        return (T) r5.copy(this.streamKeys);
    }
}
