package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0004\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002¨\u0006\u0004"}, d2 = {"", "a", "I", "MAX_CHARS_IN_POOL", "kotlinx-serialization-json"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ArrayPoolsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f93259a = 0;

    static {
        Result.Companion r3 = Result.f86128b;     // Catch: Throwable -> L4
        String r4 = System.getProperty("kotlinx.serialization.json.pool.size");     // Catch: Throwable -> L4
        Intrinsics.g(r4, "getProperty(...)");     // Catch: Throwable -> L4
        Object r5 = Result.b(StringsKt.y(r4));     // Catch: Throwable -> L4
    L7:
        if (Result.h(r5) == false) goto L9;
        r5 = null;
    L9:
        Integer r6 = (Integer) r5;
        if (r6 == null) goto L12;
        int r7 = r6.intValue();
    L13:
        f93259a = r7;
        return;
    L12:
        r7 = 2097152;
    L4:
        th = move-exception;
        Result.Companion r8 = Result.f86128b;
        r5 = Result.b(ResultKt.a(th));
        goto L7
    }

    public static final /* synthetic */ int a() {
        return f93259a;
    }
}
