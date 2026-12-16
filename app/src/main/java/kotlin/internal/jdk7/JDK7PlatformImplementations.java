package kotlin.internal.jdk7;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.internal.PlatformImplementations;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lkotlin/internal/jdk7/JDK7PlatformImplementations;", "Lkotlin/internal/PlatformImplementations;", "<init>", "()V", "", "version", "", "d", "(I)Z", "", "cause", "exception", "", "a", "(Ljava/lang/Throwable;Ljava/lang/Throwable;)V", "ReflectSdkVersion", "kotlin-stdlib-jdk7"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class JDK7PlatformImplementations extends PlatformImplementations {

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lkotlin/internal/jdk7/JDK7PlatformImplementations$ReflectSdkVersion;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Integer;", "sdkVersion", "kotlin-stdlib-jdk7"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension
    private static final class ReflectSdkVersion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final ReflectSdkVersion f86434a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Integer f86435b = null;

        static {
            f86434a = new ReflectSdkVersion();
            Integer r3 = null;
            Object r4 = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);     // Catch: Throwable -> L14
            if ((r4 instanceof Integer) == false) goto L7;
            Integer r5 = (Integer) r4;     // Catch: Throwable -> L14
        L8:
            if (r5 != null) goto L10;
        L12:
            f86435b = r3;
            return;
        L10:
            if (r5.intValue() <= 0) goto L12;
            r3 = r5;
        L7:
            r5 = null;
            goto L8
        }

        private ReflectSdkVersion() {
        }
    }

    public JDK7PlatformImplementations() {
    }

    private final boolean d(int r3) {
        Integer r4 = ReflectSdkVersion.f86435b;
        if (r4 != null) goto L5;
        return true;
    L5:
        if (r4.intValue() >= r3) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // kotlin.internal.PlatformImplementations
    public void a(Throwable r3, Throwable r4) {
        Intrinsics.h(r3, "cause");
        Intrinsics.h(r4, "exception");
        if (d(19) == false) goto L6;
        r3.addSuppressed(r4);
        return;
    L6:
        super.a(r3, r4);
    }
}
