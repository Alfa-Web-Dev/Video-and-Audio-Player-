package kotlinx.serialization.json.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010¨\u0006\u0012"}, d2 = {"Lkotlinx/serialization/json/internal/ByteArrayPoolBase;", "", "<init>", "()V", "", "size", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)[B", "array", "", "a", "([B)V", "Lkotlin/collections/ArrayDeque;", "Lkotlin/collections/ArrayDeque;", "arrays", "I", "bytesTotal", "kotlinx-serialization-json"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension
public class ByteArrayPoolBase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque f93262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f93263b;

    public ByteArrayPoolBase() {
        this.f93262a = new ArrayDeque();
    }

    protected final void a(byte[] r3) {
        Intrinsics.h(r3, "array");
        monitor-enter(this);
    L7:
        th = move-exception;
        throw th;
    L5:
        if ((this.f93263b + r3.length) >= ArrayPoolsKt.a()) goto L9;
        this.f93263b += r3.length / 2;     // Catch: Throwable -> L7
        this.f93262a.addLast(r3);     // Catch: Throwable -> L7
    L9:
        Unit r4 = Unit.f86163a;     // Catch: Throwable -> L7
        monitor-exit(this);
    }

    protected final byte[] b(int r4) {
        monitor-enter(this);
        byte[] r3 = (byte[]) this.f93262a.y();     // Catch: Throwable -> L7
        if (r3 == null) goto L9;
        this.f93263b -= r3.length / 2;     // Catch: Throwable -> L7
    L10:
        monitor-exit(this);
        if (r3 == null) goto L13;
        return r3;
    L13:
        return new byte[r4];
    L9:
        r3 = null;
    L7:
        th = move-exception;
        throw th;
    }
}
