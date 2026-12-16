package io.ktor.utils.io.streams;

import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.utils.io.core.ByteReadPacket;
import java.io.InputStream;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"io/ktor/utils/io/streams/StreamsKt$inputStream$1", "Ljava/io/InputStream;", "", "read", "()I", "available", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class StreamsKt$inputStream$1 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ByteReadPacket f85021a;

    @Override // java.io.InputStream
    public int available() {
        return (int) Math.min(this.f85021a.h0(), 2147483647L);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f85021a.release();
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.f85021a.M() == false) goto L7;
        return -1;
    L7:
        return this.f85021a.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }
}
