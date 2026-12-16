package io.ktor.utils.io.jvm.javaio;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmName;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\"\"\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007\"\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\t¨\u0006\u000b"}, d2 = {"", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "Ljava/lang/ThreadLocal;", "Lio/ktor/utils/io/jvm/javaio/Parking;", "Ljava/lang/Thread;", "a", "Ljava/lang/ThreadLocal;", "parkingImplLocal", "()Lio/ktor/utils/io/jvm/javaio/Parking;", "parkingImpl", "ktor-io"}, k = 2, mv = {1, 6, 0}, xi = 48)
@JvmName
public final class PollersKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f84954a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f84955b = 0;

    static {
        f84954a = new ThreadLocal();
    }

    public static final Parking a() {
        Parking r3 = (Parking) f84954a.get();
        if (r3 == null) goto L5;
        return r3;
    L5:
        return DefaultParking.f84934a;
    }

    public static final boolean b() {
        if (a() == ProhibitParking.f84956a) goto L6;
        return true;
    L6:
        return false;
    }
}
