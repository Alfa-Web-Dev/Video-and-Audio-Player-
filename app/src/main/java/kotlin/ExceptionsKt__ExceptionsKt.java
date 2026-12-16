package kotlin;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.PrintWriter;
import java.io.StringWriter;
import kotlin.internal.PlatformImplementationsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Throwable;)Ljava/lang/String;", "exception", "", "a", "(Ljava/lang/Throwable;Ljava/lang/Throwable;)V", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/ExceptionsKt")
class ExceptionsKt__ExceptionsKt {
    public static void a(Throwable r3, Throwable r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "exception");
        if (r3 == r4) goto L6;
        PlatformImplementationsKt.f86428a.a(r3, r4);
        return;
    }

    public static String b(Throwable r3) {
        Intrinsics.h(r3, "<this>");
        StringWriter r4 = new StringWriter();
        PrintWriter r5 = new PrintWriter(r4);
        r3.printStackTrace(r5);
        r5.flush();
        String r6 = r4.toString();
        Intrinsics.g(r6, "toString(...)");
        return r6;
    }
}
