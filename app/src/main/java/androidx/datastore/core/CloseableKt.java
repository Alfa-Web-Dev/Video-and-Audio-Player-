package androidx.datastore.core;

import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a9\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\u0004\b\u0001\u0010\u0001*\u0002H\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00010\u0005H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0007"}, d2 = {"use", "R", "T", "Landroidx/datastore/core/Closeable;", "block", "Lkotlin/Function1;", "(Landroidx/datastore/core/Closeable;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "datastore-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CloseableKt {
    public static final <T extends Closeable, R> R use(@NotNull T r3, @NotNull Function1<? super T, ? extends R> r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "block");
        R r5 = (R) r4.invoke(r3);
        InlineMarker.b(1);
        r3.close();     // Catch: Throwable -> L7
        th = null;
    L8:
        if (th != null) goto L11;
        InlineMarker.a(1);
        return r5;
    L11:
        throw th;
    L7:
        th = th;
    L12:
        th = move-exception;
        InlineMarker.b(1);
        r3.close();     // Catch: Throwable -> L16
    L18:
        throw th;
    L16:
        th = move-exception;
        ExceptionsKt.a(th, th);
        goto L18
    }
}
