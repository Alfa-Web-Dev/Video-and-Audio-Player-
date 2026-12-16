package io.ktor.client.plugins;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lkotlinx/coroutines/CompletableJob;", "requestJob", "Lkotlinx/coroutines/Job;", "clientEngineJob", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/coroutines/CompletableJob;Lkotlinx/coroutines/Job;)V", "ktor-client-core"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class HttpRequestLifecycleKt {
    public static final /* synthetic */ void a(CompletableJob r3, Job r4) {
        b(r3, r4);
    }

    private static final void b(final CompletableJob r3, Job r4) {
        final DisposableHandle r5 = r4.g(new HttpRequestLifecycleKt$attachToClientEngineJob$handler$1(r3));
        r3.g(new HttpRequestLifecycleKt$attachToClientEngineJob$1(r5));
    }
}
