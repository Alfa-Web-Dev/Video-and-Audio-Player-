package com.mbridge.msdk.playercommon.exoplayer2.offline;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.offline.FilterableManifest;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.ParsingLoadable;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class FilteringManifestParser<T extends FilterableManifest<T, K>, K> implements ParsingLoadable.Parser<T> {
    private final ParsingLoadable.Parser<T> parser;
    private final List<K> trackKeys;

    public FilteringManifestParser(ParsingLoadable.Parser<T> r3, List<K> r4) {
        this.parser = r3;
        this.trackKeys = r4;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.ParsingLoadable.Parser
    public /* bridge */ /* synthetic */ Object parse(Uri r3, InputStream r4) throws IOException {
        return parse(r3, r4);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.ParsingLoadable.Parser
    public T parse(Uri r3, InputStream r4) throws IOException {
        T r5 = this.parser.parse(r3, r4);
        List<K> r6 = this.trackKeys;
        if (r6 != null) goto L5;
        return r5;
    L5:
        if (r6.isEmpty() == false) goto L8;
        return r5;
    L8:
        return (T) r5.copy(this.trackKeys);
    }
}
