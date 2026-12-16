package kotlin.jdk7;

import androidx.documentfile.provider.a;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmName;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0004*\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006*\u001a\b\u0007\u0010\n\"\u00020\u00002\u00020\u0000B\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t¨\u0006\u000b"}, d2 = {"Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "", "cause", "", "a", "(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V", "Lkotlin/SinceKotlin;", "version", MBridgeConstans.NATIVE_VIDEO_VERSION, "AutoCloseable", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName
public final class AutoCloseableKt {
    public static final void a(AutoCloseable r3, Throwable r4) {
        if (r3 == null) goto L13;
        if (r4 != null) goto L11;
        a.a(r3);
        return;
    L11:
        a.a(r3);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        ExceptionsKt.a(r4, th);
        return;
    }
}
