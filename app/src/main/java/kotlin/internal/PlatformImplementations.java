package kotlin.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.FallbackThreadLocalRandom;
import kotlin.random.Random;
import kotlin.time.Clock;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lkotlin/internal/PlatformImplementations;", "", "<init>", "()V", "", "cause", "exception", "", "a", "(Ljava/lang/Throwable;Ljava/lang/Throwable;)V", "Lkotlin/random/Random;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/random/Random;", "Lkotlin/time/Clock;", "c", "()Lkotlin/time/Clock;", "ReflectThrowable", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension
public class PlatformImplementations {

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\n"}, d2 = {"Lkotlin/internal/PlatformImplementations$ReflectThrowable;", "", "<init>", "()V", "Ljava/lang/reflect/Method;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/reflect/Method;", "addSuppressed", "c", "getSuppressed", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension
    private static final class ReflectThrowable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final ReflectThrowable f86425a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Method f86426b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Method f86427c = null;

        static {
            f86425a = new ReflectThrowable();
            Method[] r3 = Throwable.class.getMethods();
            Intrinsics.e(r3);
            int r4 = r3.length;
            int r5 = 0;
            int r6 = 0;
        L3:
            Method r7 = null;
            if (r6 >= r4) goto L11;
            Method r8 = r3[r6];
            if (Intrinsics.c(r8.getName(), "addSuppressed") == false) goto L10;
            Class<?>[] r9 = r8.getParameterTypes();
            Intrinsics.g(r9, "getParameterTypes(...)");
            if (Intrinsics.c(ArraysKt.U0(r9), Throwable.class) == false) goto L10;
        L12:
            f86426b = r8;
            int r10 = r3.length;
        L13:
            if (r5 >= r10) goto L18;
            Method r11 = r3[r5];
            if (Intrinsics.c(r11.getName(), "getSuppressed") == true) goto L16;
            r5 = r5 + 1;
            goto L13
        L16:
            r7 = r11;
        L18:
            f86427c = r7;
            return;
        L10:
            r6 = r6 + 1;
            goto L3
        L11:
            r8 = null;
            goto L12
        }

        private ReflectThrowable() {
        }
    }

    public PlatformImplementations() {
    }

    public void a(Throwable r3, Throwable r4) {
        Intrinsics.h(r3, "cause");
        Intrinsics.h(r4, "exception");
        Method r5 = ReflectThrowable.f86426b;
        if (r5 == null) goto L6;
        r5.invoke(r3, new Object[]{r4});
        return;
    }

    public Random b() {
        return new FallbackThreadLocalRandom();
    }

    public Clock c() {
        throw new UnsupportedOperationException("getSystemClock should not be called on the base PlatformImplementations.");
    }
}
