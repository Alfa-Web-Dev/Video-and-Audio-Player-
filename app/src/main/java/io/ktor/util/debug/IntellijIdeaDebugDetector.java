package io.ktor.util.debug;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0007\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lio/ktor/util/debug/IntellijIdeaDebugDetector;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/Lazy;", "isDebuggerConnected", "()Z", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class IntellijIdeaDebugDetector {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final IntellijIdeaDebugDetector f84035a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Lazy f84036b = null;

    static {
        f84035a = new IntellijIdeaDebugDetector();
        f84036b = LazyKt.b(IntellijIdeaDebugDetector$isDebuggerConnected$2.f84037i);
    }

    private IntellijIdeaDebugDetector() {
    }
}
