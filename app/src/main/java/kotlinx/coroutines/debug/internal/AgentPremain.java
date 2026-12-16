package kotlinx.coroutines.debug.internal;

import android.annotation.SuppressLint;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.instrument.ClassFileTransformer;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lkotlinx/coroutines/debug/internal/AgentPremain;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "enableCreationStackTraces", "DebugProbesTransformer", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({TtmlNode.COMBINE_ALL})
@IgnoreJRERequirement
public final class AgentPremain {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AgentPremain f91577a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f91578b = false;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/coroutines/debug/internal/AgentPremain$DebugProbesTransformer;", "Ljava/lang/instrument/ClassFileTransformer;", "<init>", "()V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DebugProbesTransformer implements ClassFileTransformer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final DebugProbesTransformer f91579a = null;

        static {
            f91579a = new DebugProbesTransformer();
        }

        private DebugProbesTransformer() {
        }
    }

    static {
        f91577a = new AgentPremain();
        Object r3 = null;
        Result.Companion r4 = Result.f86128b;     // Catch: Throwable -> L6
        String r5 = System.getProperty("kotlinx.coroutines.debug.enable.creation.stack.trace");     // Catch: Throwable -> L6
        if (r5 == null) goto L8;
        Boolean r6 = Boolean.valueOf(Boolean.parseBoolean(r5));     // Catch: Throwable -> L6
    L9:
        Object r7 = Result.b(r6);     // Catch: Throwable -> L6
    L13:
        if (Result.h(r7) == true) goto L16;
        r3 = r7;
    L16:
        Boolean r8 = (Boolean) r3;
        if (r8 == null) goto L19;
        boolean r9 = r8.booleanValue();
    L20:
        f91578b = r9;
        return;
    L19:
        r9 = DebugProbesImpl.f91623a.d();
        goto L20
    L8:
        r6 = null;
    L6:
        th = move-exception;
        Result.Companion r10 = Result.f86128b;
        r7 = Result.b(ResultKt.a(th));
        goto L13
    }

    private AgentPremain() {
    }
}
