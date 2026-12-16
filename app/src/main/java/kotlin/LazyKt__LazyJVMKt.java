package kotlin;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a/\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"T", "Lkotlin/Function0;", "initializer", "Lkotlin/Lazy;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;", "Lkotlin/LazyThreadSafetyMode;", "mode", "a", "(Lkotlin/LazyThreadSafetyMode;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/LazyKt")
class LazyKt__LazyJVMKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f86116a = null;

        static {
            int[] r3 = new int[LazyThreadSafetyMode.values().length];
            r3[LazyThreadSafetyMode.f86117a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r3[LazyThreadSafetyMode.f86118b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r3[LazyThreadSafetyMode.f86119c.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            f86116a = r3;
        }
    }

    public static Lazy a(LazyThreadSafetyMode r3, Function0 r4) {
        Intrinsics.h(r3, "mode");
        Intrinsics.h(r4, "initializer");
        int r5 = WhenMappings.f86116a[r3.ordinal()];
        int r6 = 2;
        if (r5 == 1) goto L13;
        if (r5 == 2) goto L12;
        if (r5 != 3) goto L10;
        return new UnsafeLazyImpl(r4);
    L10:
        throw new NoWhenBranchMatchedException();
    L12:
        return new SafePublicationLazyImpl(r4);
    L13:
        DefaultConstructorMarker r7 = null;
        return new SynchronizedLazyImpl(r4, r7, r6, r7);
    }

    public static Lazy b(Function0 r3) {
        Intrinsics.h(r3, "initializer");
        DefaultConstructorMarker r4 = null;
        return new SynchronizedLazyImpl(r3, r4, 2, r4);
    }
}
