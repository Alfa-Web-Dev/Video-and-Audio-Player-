package androidx.datastore.core;

import kotlin.Metadata;
import kotlin.contracts.ExperimentalContracts;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aH\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u0002H\u00010\u0006H\u0081\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0002\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"withTryLock", "R", "Lkotlinx/coroutines/sync/Mutex;", "owner", "", "block", "Lkotlin/Function1;", "", "(Lkotlinx/coroutines/sync/Mutex;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "datastore-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MutexUtilsKt {
    @ExperimentalContracts
    public static final <R> R withTryLock(@NotNull Mutex r3, @Nullable Object r4, @NotNull Function1<? super Boolean, ? extends R> r5) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r5, "block");
        boolean r6 = r3.tryLock(r4);
        R r7 = (R) r5.invoke(Boolean.valueOf(r6));
        InlineMarker.b(1);
        if (r6 == false) goto L7;
        r3.unlock(r4);
    L7:
        InlineMarker.a(1);
        return r7;
    L9:
        th = move-exception;
        InlineMarker.b(1);
        if (r6 == false) goto L13;
        r3.unlock(r4);
    L13:
        InlineMarker.a(1);
        throw th;
    }

    public static /* synthetic */ Object withTryLock$default(Mutex r3, Object r4, Function1 r5, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L5;
        r4 = null;
    L5:
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r5, "block");
        boolean r8 = r3.tryLock(r4);
        Object r9 = r5.invoke(Boolean.valueOf(r8));     // Catch: Throwable -> L12
        InlineMarker.b(1);
        if (r8 == false) goto L10;
        r3.unlock(r4);
    L10:
        InlineMarker.a(1);
        return r9;
    L12:
        th = move-exception;
        InlineMarker.b(1);
        if (r8 == false) goto L16;
        r3.unlock(r4);
    L16:
        InlineMarker.a(1);
        throw th;
    }
}
