package kotlinx.coroutines.internal;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0005\"\u001a\u0010\u0001\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "ANDROID_DETECTED", "Z", "a", "()Z", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class FastServiceLoaderKt {
    static {
        Result.Companion r3 = Result.f86128b;     // Catch: Throwable -> L4
        Object r4 = Result.b(Class.forName("android.os.Build"));     // Catch: Throwable -> L4
    L6:
        Result.i(r4);
        return;
    L4:
        th = move-exception;
        Result.Companion r5 = Result.f86128b;
        r4 = Result.b(ResultKt.a(th));
        goto L6
    }

    public static final boolean a() {
        return true;
    }
}
