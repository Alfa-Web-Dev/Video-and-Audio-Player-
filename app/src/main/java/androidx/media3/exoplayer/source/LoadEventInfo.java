package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.DataSpec;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class LoadEventInfo {
    private static final AtomicLong idSource = null;
    public final long bytesLoaded;
    public final DataSpec dataSpec;
    public final long elapsedRealtimeMs;
    public final long loadDurationMs;
    public final long loadTaskId;
    public final Map<String, List<String>> responseHeaders;
    public final Uri uri;

    static {
        idSource = new AtomicLong();
    }

    public LoadEventInfo(long r13, DataSpec r15, long r16) {
        this(r13, r15, r15.uri, Collections.EMPTY_MAP, r16, 0, 0);
    }

    public static long getNewId() {
        return idSource.getAndIncrement();
    }

    public LoadEventInfo copyWithTaskIdAndDurationMs(long r13, long r15) {
        return new LoadEventInfo(r13, this.dataSpec, this.uri, this.responseHeaders, this.elapsedRealtimeMs, r15, this.bytesLoaded);
    }

    public LoadEventInfo(long r3, DataSpec r4, Uri r5, Map<String, List<String>> r6, long r7, long r8, long r10) {
        this.loadTaskId = r3;
        this.dataSpec = r4;
        this.uri = r5;
        this.responseHeaders = r6;
        this.elapsedRealtimeMs = r7;
        this.loadDurationMs = r8;
        this.bytesLoaded = r10;
    }
}
