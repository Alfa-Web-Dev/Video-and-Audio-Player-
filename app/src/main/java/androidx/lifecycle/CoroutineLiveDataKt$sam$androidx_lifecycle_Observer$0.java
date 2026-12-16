package androidx.lifecycle;

import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class CoroutineLiveDataKt$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private final /* synthetic */ Function1 function;

    CoroutineLiveDataKt$sam$androidx_lifecycle_Observer$0(Function1 r3) {
        Intrinsics.h(r3, "function");
        this.function = r3;
    }

    public final boolean equals(@Nullable Object r3) {
        if ((r3 instanceof Observer) == true) goto L5;
    L8:
        return false;
    L5:
        if ((r3 instanceof FunctionAdapter) == false) goto L8;
        return Intrinsics.c(getFunctionDelegate(), ((FunctionAdapter) r3).getFunctionDelegate());
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    @NotNull
    public final Function<?> getFunctionDelegate() {
        return this.function;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.Observer
    public final /* synthetic */ void onChanged(Object r3) {
        this.function.invoke(r3);
    }
}
