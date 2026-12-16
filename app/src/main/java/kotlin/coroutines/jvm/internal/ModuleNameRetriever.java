package kotlin.coroutines.jvm.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\bÂ\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\f¨\u0006\u0011"}, d2 = {"Lkotlin/coroutines/jvm/internal/ModuleNameRetriever;", "", "<init>", "()V", "Lkotlin/coroutines/jvm/internal/BaseContinuationImpl;", "continuation", "Lkotlin/coroutines/jvm/internal/ModuleNameRetriever$Cache;", "a", "(Lkotlin/coroutines/jvm/internal/BaseContinuationImpl;)Lkotlin/coroutines/jvm/internal/ModuleNameRetriever$Cache;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/coroutines/jvm/internal/BaseContinuationImpl;)Ljava/lang/String;", "Lkotlin/coroutines/jvm/internal/ModuleNameRetriever$Cache;", "notOnJava9", "c", "cache", "Cache", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension
final class ModuleNameRetriever {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ModuleNameRetriever f86415a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Cache f86416b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Cache f86417c;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lkotlin/coroutines/jvm/internal/ModuleNameRetriever$Cache;", "", "Ljava/lang/reflect/Method;", "getModuleMethod", "getDescriptorMethod", "nameMethod", "<init>", "(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V", "a", "Ljava/lang/reflect/Method;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Cache {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f86418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f86419b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Method f86420c;

        public Cache(Method r3, Method r4, Method r5) {
            this.f86418a = r3;
            this.f86419b = r4;
            this.f86420c = r5;
        }
    }

    static {
        f86415a = new ModuleNameRetriever();
        f86416b = new Cache(null, null, null);
    }

    private ModuleNameRetriever() {
    }

    private final Cache a(BaseContinuationImpl r5) {
        Cache r3 = new Cache(Class.class.getDeclaredMethod("getModule", null), r5.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), r5.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));     // Catch: Exception -> L4
        f86417c = r3;     // Catch: Exception -> L4
        return r3;
    L4:
        Cache r6 = f86416b;
        f86417c = r6;
        return r6;
    }

    public final String b(BaseContinuationImpl r4) {
        Intrinsics.h(r4, "continuation");
        Cache r3 = f86417c;
        if (r3 != null) goto L6;
        r3 = a(r4);
    L6:
        if (r3 != f86416b) goto L8;
        return null;
    L8:
        Method r5 = r3.f86418a;
        if (r5 == null) goto L26;
        Object r6 = r5.invoke(r4.getClass(), null);
        if (r6 == null) goto L26;
        Method r7 = r3.f86419b;
        if (r7 == null) goto L26;
        Object r8 = r7.invoke(r6, null);
        if (r8 == null) goto L26;
        Method r9 = r3.f86420c;
        if (r9 == null) goto L21;
        Object r10 = r9.invoke(r8, null);
    L23:
        if ((r10 instanceof String) == false) goto L26;
        return (String) r10;
    L21:
        r10 = null;
    L26:
        return null;
    }
}
