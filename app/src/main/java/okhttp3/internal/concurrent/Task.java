package okhttp3.internal.concurrent;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\b&\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u000fR\"\u0010\u001f\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u0017\u0010\n\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lokhttp3/internal/concurrent/Task;", "", "", "name", "", "cancelable", "<init>", "(Ljava/lang/String;Z)V", "", "f", "()J", "Lokhttp3/internal/concurrent/TaskQueue;", "queue", "", "e", "(Lokhttp3/internal/concurrent/TaskQueue;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "()Z", "c", "Lokhttp3/internal/concurrent/TaskQueue;", "d", "()Lokhttp3/internal/concurrent/TaskQueue;", "setQueue$okhttp", "J", "g", "(J)V", "nextExecuteNanoTime", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public abstract class Task {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f96698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f96699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TaskQueue f96700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f96701d;

    public Task(String r3, boolean r4) {
        Intrinsics.h(r3, "name");
        this.f96698a = r3;
        this.f96699b = r4;
        this.f96701d = -1;
    }

    public final boolean a() {
        return this.f96699b;
    }

    public final String b() {
        return this.f96698a;
    }

    public final long c() {
        return this.f96701d;
    }

    public final TaskQueue d() {
        return this.f96700c;
    }

    public final void e(TaskQueue r3) {
        Intrinsics.h(r3, "queue");
        TaskQueue r4 = this.f96700c;
        if (r4 != r3) goto L5;
        return;
    L5:
        if (r4 != null) goto L9;
        this.f96700c = r3;
        return;
    L9:
        throw new IllegalStateException("task is in multiple queues");
    }

    public abstract long f();

    public final void g(long r3) {
        this.f96701d = r3;
    }

    public String toString() {
        return this.f96698a;
    }

    public /* synthetic */ Task(String r3, boolean r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L5;
        r4 = true;
    L5:
        this(r3, r4);
    }
}
