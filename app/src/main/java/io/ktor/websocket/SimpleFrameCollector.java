package io.ktor.websocket;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.util.NIOKt;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0010\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u001c\u0010\u0014\u001a\n \u0013*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u0011\u0010\u0017\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0016¨\u0006\u0018"}, d2 = {"Lio/ktor/websocket/SimpleFrameCollector;", "", "", "length", "Ljava/nio/ByteBuffer;", "bb", "", "c", "(ILjava/nio/ByteBuffer;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/nio/ByteBuffer;)V", "maskKey", "d", "(Ljava/lang/Integer;)Ljava/nio/ByteBuffer;", "a", "I", "remaining", "Ljava/nio/ByteBuffer;", "buffer", "kotlin.jvm.PlatformType", "maskBuffer", "", "()Z", "hasRemaining", "ktor-websockets"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SimpleFrameCollector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f85201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f85202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ByteBuffer f85203c;

    public final boolean a() {
        if (this.f85201a <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final void b(ByteBuffer r4) {
        Intrinsics.h(r4, "bb");
        int r3 = this.f85201a;
        ByteBuffer r5 = this.f85202b;
        Intrinsics.e(r5);
        this.f85201a = r3 - NIOKt.c(r4, r5, this.f85201a);
    }

    public final void c(int r3, ByteBuffer r4) {
        Intrinsics.h(r4, "bb");
        if (this.f85201a != 0) goto L12;
        this.f85201a = r3;
        ByteBuffer r5 = this.f85202b;
        if (r5 == null) goto L8;
        Intrinsics.e(r5);
        if (r5.capacity() < r3) goto L8;
    L9:
        ByteBuffer r6 = this.f85202b;
        Intrinsics.e(r6);
        r6.clear();
        b(r4);
        return;
    L8:
        this.f85202b = ByteBuffer.allocate(r3);
        goto L9
    L12:
        throw new IllegalStateException("remaining should be 0");
    }

    public final ByteBuffer d(Integer r3) {
        ByteBuffer r4 = this.f85202b;
        Intrinsics.e(r4);
        r4.flip();
        ByteBuffer r5 = r4.slice();
        if (r3 == null) goto L5;
        this.f85203c.clear();
        this.f85203c.asIntBuffer().put(r3.intValue());
        this.f85203c.clear();
        Intrinsics.g(r5, "view");
        ByteBuffer r6 = this.f85203c;
        Intrinsics.g(r6, "maskBuffer");
        UtilsKt.a(r5, r6);
    L5:
        this.f85202b = null;
        ByteBuffer r7 = r5.asReadOnlyBuffer();
        Intrinsics.g(r7, "buffer!!.run {\n        f….asReadOnlyBuffer()\n    }");
        return r7;
    }
}
