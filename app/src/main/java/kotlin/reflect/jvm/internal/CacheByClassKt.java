package kotlin.reflect.jvm.internal;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0016\u0010\u0004\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lkotlin/Function1;", "Ljava/lang/Class;", "compute", "Lkotlin/reflect/jvm/internal/CacheByClass;", "a", "(Lkotlin/jvm/functions/Function1;)Lkotlin/reflect/jvm/internal/CacheByClass;", "kotlin-reflection"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public final class CacheByClassKt {
    static {
        Result.Companion r3 = Result.f86128b;     // Catch: Throwable -> L4
        Object r4 = Result.b(Class.forName("java.lang.ClassValue"));     // Catch: Throwable -> L4
    L7:
        if (Result.i(r4) == false) goto L9;
        Class r5 = (Class) r4;
        r4 = Boolean.TRUE;
    L9:
        Object r6 = Result.b(r4);
        Boolean r7 = Boolean.FALSE;
        if (Result.h(r6) == false) goto L12;
        r6 = r7;
    L12:
        ((Boolean) r6).getClass();
        return;
    L4:
        th = move-exception;
        Result.Companion r8 = Result.f86128b;
        r4 = Result.b(ResultKt.a(th));
        goto L7
    }

    public static final CacheByClass a(Function1 r3) {
        Intrinsics.h(r3, "compute");
        return new ConcurrentHashMapCache(r3);
    }
}
