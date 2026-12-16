package kotlinx.coroutines;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlinx.coroutines.internal.SystemPropsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u001a\u0010\u0005\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\" \u0010\n\u001a\u00020\u00008\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010\u0002\u0012\u0004\b\b\u0010\t\u001a\u0004\b\u0007\u0010\u0004\"\u001a\u0010\u0010\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"", "a", "Z", "getDEBUG", "()Z", "DEBUG", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getRECOVER_STACK_TRACES", "getRECOVER_STACK_TRACES$annotations", "()V", "RECOVER_STACK_TRACES", "Ljava/util/concurrent/atomic/AtomicLong;", "c", "Ljava/util/concurrent/atomic/AtomicLong;", "getCOROUTINE_ID", "()Ljava/util/concurrent/atomic/AtomicLong;", "COROUTINE_ID", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DebugKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f91111a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f91112b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicLong f91113c = null;

    static {
        String r3 = SystemPropsKt.d("kotlinx.coroutines.debug");
        boolean r4 = true;
        if (r3 == null) goto L17;
        int r5 = r3.hashCode();
        if (r5 == 0) goto L22;
        if (r5 == 3551) goto L19;
        if (r5 == 109935) goto L16;
        if (r5 != 3005871) goto L25;
        if (r3.equals("auto") == true) goto L17;
    L25:
        throw new IllegalStateException(("System property 'kotlinx.coroutines.debug' has unrecognized value '" + r3 + '\'').toString());
    L16:
        if (r3.equals("off") == false) goto L25;
    L19:
        if (r3.equals("on") == false) goto L25;
    L23:
        boolean r6 = true;
    L26:
        f91111a = r6;
        if (r6 == true) goto L29;
    L31:
        r4 = false;
    L32:
        f91112b = r4;
        f91113c = new AtomicLong(0);
        return;
    L29:
        if (SystemPropsKt.f("kotlinx.coroutines.stacktrace.recovery", true) == false) goto L31;
    L22:
        if (r3.equals("") == false) goto L25;
    L17:
        r6 = false;
        goto L26
    }
}
