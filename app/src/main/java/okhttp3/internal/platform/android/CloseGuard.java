package okhttp3.internal.platform.android;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u0004\u0018\u00010\u00012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0010R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010¨\u0006\u0014"}, d2 = {"Lokhttp3/internal/platform/android/CloseGuard;", "", "Ljava/lang/reflect/Method;", "getMethod", "openMethod", "warnIfOpenMethod", "<init>", "(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V", "", "closer", "a", "(Ljava/lang/String;)Ljava/lang/Object;", "closeGuardInstance", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)Z", "Ljava/lang/reflect/Method;", "c", "d", "Companion", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CloseGuard {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Companion f97131d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Method f97132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Method f97133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Method f97134c;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lokhttp3/internal/platform/android/CloseGuard$Companion;", "", "<init>", "()V", "Lokhttp3/internal/platform/android/CloseGuard;", "a", "()Lokhttp3/internal/platform/android/CloseGuard;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final CloseGuard a() {
            Method r3 = null;
            Class<?> r4 = Class.forName("dalvik.system.CloseGuard");     // Catch: Exception -> L5
            Method r5 = r4.getMethod("get", null);     // Catch: Exception -> L5
            Method r6 = r4.getMethod(TtmlNode.TEXT_EMPHASIS_MARK_OPEN, new Class[]{String.class});     // Catch: Exception -> L5
            Method r7 = r4.getMethod("warnIfOpen", null);     // Catch: Exception -> L5
            r3 = r5;
        L7:
            return new CloseGuard(r3, r6, r7);
        L5:
            r7 = null;
            r6 = null;
            goto L7
        }

        private Companion() {
        }
    }

    static {
        f97131d = new Companion(null);
    }

    public CloseGuard(Method r3, Method r4, Method r5) {
        this.f97132a = r3;
        this.f97133b = r4;
        this.f97134c = r5;
    }

    public final Object a(String r4) {
        Intrinsics.h(r4, "closer");
        Method r3 = this.f97132a;
        if (r3 != null) goto L8;
    L6:
        return null;
    L8:
        Object r5 = r3.invoke(null, null);     // Catch: Exception -> L7
        Method r6 = this.f97133b;     // Catch: Exception -> L7
        Intrinsics.e(r6);     // Catch: Exception -> L7
        r6.invoke(r5, new Object[]{r4});     // Catch: Exception -> L7
        return r5;
    }

    public final boolean b(Object r3) {
        if (r3 != null) goto L9;
        return false;
    L9:
        Method r4 = this.f97134c;     // Catch: Exception -> L8
        Intrinsics.e(r4);     // Catch: Exception -> L8
        r4.invoke(r3, null);     // Catch: Exception -> L8
        return true;
    L11:
        return false;
    }
}
