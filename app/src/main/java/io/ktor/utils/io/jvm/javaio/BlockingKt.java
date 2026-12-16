package io.ktor.utils.io.jvm.javaio;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannel;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\b\u001a\u00020\u0007*\u00020\u00062\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\f\"\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0013"}, d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "Lkotlinx/coroutines/Job;", "parent", "Ljava/io/InputStream;", "e", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlinx/coroutines/Job;)Ljava/io/InputStream;", "Lio/ktor/utils/io/ByteWriteChannel;", "Ljava/io/OutputStream;", "f", "(Lio/ktor/utils/io/ByteWriteChannel;Lkotlinx/coroutines/Job;)Ljava/io/OutputStream;", "", "d", "()V", "", "a", "Ljava/lang/Object;", "CloseToken", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "FlushToken", "ktor-io"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class BlockingKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f84932a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f84933b = null;

    static {
        f84932a = new Object();
        f84933b = new Object();
    }

    public static final /* synthetic */ void a() {
        d();
    }

    public static final /* synthetic */ Object b() {
        return f84932a;
    }

    public static final /* synthetic */ Object c() {
        return f84933b;
    }

    private static final void d() {
        if (PollersKt.b() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("Using blocking primitives on this dispatcher is not allowed. Consider using async channel instead or use blocking primitives in withContext(Dispatchers.IO) instead.");
    }

    public static final InputStream e(ByteReadChannel r3, Job r4) {
        Intrinsics.h(r3, "<this>");
        return new InputAdapter(r4, r3);
    }

    public static final OutputStream f(ByteWriteChannel r3, Job r4) {
        Intrinsics.h(r3, "<this>");
        return new OutputAdapter(r4, r3);
    }

    public static /* synthetic */ OutputStream g(ByteWriteChannel r3, Job r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r4 = null;
    L6:
        return f(r3, r4);
    }
}
