package io.ktor.utils.io.nio;

import androidx.media3.exoplayer.upstream.CmcdData;
import io.ktor.utils.io.bits.MemoryJvmKt;
import io.ktor.utils.io.core.Output;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001J-\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0014ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006\u0012"}, d2 = {"Lio/ktor/utils/io/nio/ChannelAsOutput;", "Lio/ktor/utils/io/core/Output;", "Lio/ktor/utils/io/bits/Memory;", "source", "", "offset", "length", "", "B", "(Ljava/nio/ByteBuffer;II)V", "y", "()V", "Ljava/nio/channels/WritableByteChannel;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/nio/channels/WritableByteChannel;", "getChannel", "()Ljava/nio/channels/WritableByteChannel;", "channel", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
final class ChannelAsOutput extends Output {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final WritableByteChannel f85003i;

    @Override // io.ktor.utils.io.core.Output
    protected void B(ByteBuffer r3, int r4, int r5) {
        Intrinsics.h(r3, "source");
        ByteBuffer r6 = MemoryJvmKt.d(r3, r4, r5);
    L4:
        if (r6.hasRemaining() == false) goto L6;
        this.f85003i.write(r6);
        goto L4
    }

    @Override // io.ktor.utils.io.core.Output
    protected void y() {
        this.f85003i.close();
    }
}
