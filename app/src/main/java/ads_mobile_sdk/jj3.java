package ads_mobile_sdk;

import java.util.List;
import java.util.concurrent.Executor;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public interface jj3 extends it1 {
    Object a(List r3, Executor r4, Continuation r5);

    void a(e50 r3);

    default void a(xm0 r3) {
        Intrinsics.h(r3, "debugModeProvider");
    }

    void a(boolean r3);

    Object b(Continuation r3);

    Object c(Continuation r3);

    Object d(Continuation r3);

    Object e(Continuation r3);
}
