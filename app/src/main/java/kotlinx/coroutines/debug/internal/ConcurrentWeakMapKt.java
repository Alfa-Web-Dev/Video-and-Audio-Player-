package kotlinx.coroutines.debug.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\"\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t\"\u0014\u0010\r\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f\"\u0014\u0010\u000f\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\f¨\u0006\u0010"}, d2 = {"", "Lkotlinx/coroutines/debug/internal/Marked;", "d", "(Ljava/lang/Object;)Lkotlinx/coroutines/debug/internal/Marked;", "", "e", "()Ljava/lang/Void;", "Lkotlinx/coroutines/internal/Symbol;", "a", "Lkotlinx/coroutines/internal/Symbol;", "REHASH", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/coroutines/debug/internal/Marked;", "MARKED_NULL", "c", "MARKED_TRUE", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ConcurrentWeakMapKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Symbol f91599a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Marked f91600b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Marked f91601c = null;

    static {
        f91599a = new Symbol("REHASH");
        f91600b = new Marked(null);
        f91601c = new Marked(Boolean.TRUE);
    }

    public static final /* synthetic */ Symbol a() {
        return f91599a;
    }

    public static final /* synthetic */ Marked b(Object r3) {
        return d(r3);
    }

    public static final /* synthetic */ Void c() {
        return e();
    }

    private static final Marked d(Object r3) {
        if (r3 != null) goto L6;
        return f91600b;
    L6:
        if (Intrinsics.c(r3, Boolean.TRUE) == false) goto L10;
        return f91601c;
    L10:
        return new Marked(r3);
    }

    private static final Void e() {
        throw new UnsupportedOperationException("not implemented");
    }
}
