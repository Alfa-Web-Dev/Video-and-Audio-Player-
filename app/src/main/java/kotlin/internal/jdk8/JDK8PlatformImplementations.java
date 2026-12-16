package kotlin.internal.jdk8;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.internal.jdk7.JDK7PlatformImplementations;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.random.jdk8.PlatformThreadLocalRandom;
import kotlin.time.Clock;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lkotlin/internal/jdk8/JDK8PlatformImplementations;", "Lkotlin/internal/jdk7/JDK7PlatformImplementations;", "<init>", "()V", "", "version", "", "d", "(I)Z", "Lkotlin/random/Random;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/random/Random;", "Lkotlin/time/Clock;", "c", "()Lkotlin/time/Clock;", "ReflectSdkVersion", "kotlin-stdlib-jdk8"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class JDK8PlatformImplementations extends JDK7PlatformImplementations {

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lkotlin/internal/jdk8/JDK8PlatformImplementations$ReflectSdkVersion;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Integer;", "sdkVersion", "kotlin-stdlib-jdk8"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension
    private static final class ReflectSdkVersion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final ReflectSdkVersion f86436a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Integer f86437b = null;

        static {
            f86436a = new ReflectSdkVersion();
            Integer r3 = null;
            Object r4 = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);     // Catch: Throwable -> L14
            if ((r4 instanceof Integer) == false) goto L7;
            Integer r5 = (Integer) r4;     // Catch: Throwable -> L14
        L8:
            if (r5 != null) goto L10;
        L12:
            f86437b = r3;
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

    public JDK8PlatformImplementations() {
    }

    private final boolean d(int r3) {
        Integer r4 = ReflectSdkVersion.f86437b;
        if (r4 != null) goto L5;
        return true;
    L5:
        if (r4.intValue() >= r3) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // kotlin.internal.PlatformImplementations
    public Random b() {
        if (d(34) == false) goto L7;
        return new PlatformThreadLocalRandom();
    L7:
        return super.b();
    }

    @Override // kotlin.internal.PlatformImplementations
    public Clock c() {
        if (d(26) == false) goto L7;
        return new JDK8PlatformImplementations$getSystemClock$1();
    L7:
        return new JDK8PlatformImplementations$getSystemClock$2();
    }
}
