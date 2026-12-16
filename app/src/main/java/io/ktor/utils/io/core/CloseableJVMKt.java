package io.ktor.utils.io.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\"\u001d\u0010\t\u001a\u0004\u0018\u00010\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b*\n\u0010\u000b\"\u00020\n2\u00020\n¨\u0006\f"}, d2 = {"", "other", "", "a", "(Ljava/lang/Throwable;Ljava/lang/Throwable;)V", "Ljava/lang/reflect/Method;", "Lkotlin/Lazy;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/reflect/Method;", "AddSuppressedMethod", "Ljava/io/Closeable;", "Closeable", "ktor-io"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class CloseableJVMKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Lazy f84796a = null;

    static {
        f84796a = LazyKt.b(CloseableJVMKt$AddSuppressedMethod$2.f84797i);
    }

    public static final void a(Throwable r3, Throwable r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "other");
        Method r5 = b();
        if (r5 == null) goto L6;
        r5.invoke(r3, new Object[]{r4});
        return;
    }

    private static final Method b() {
        return (Method) f84796a.getValue();
    }
}
