package kotlin.io;

import java.io.Closeable;
import kotlin.Metadata;
import kotlin.jvm.JvmName;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u0003*\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Ljava/io/Closeable;", "", "cause", "", "a", "(Ljava/io/Closeable;Ljava/lang/Throwable;)V", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName
public final class CloseableKt {
    public static final void a(Closeable r3, Throwable r4) {
        if (r3 == null) goto L13;
        if (r4 != null) goto L11;
        r3.close();
        return;
    L11:
        r3.close();     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        kotlin.ExceptionsKt.a(r4, th);
        return;
    }
}
