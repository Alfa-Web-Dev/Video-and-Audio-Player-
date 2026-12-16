package kotlin.reflect.jvm.internal.impl.util;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractModifierChecks {
    public AbstractModifierChecks() {
    }

    public final CheckResult a(FunctionDescriptor r4) {
        Intrinsics.h(r4, "functionDescriptor");
        Iterator r3 = b().iterator();
    L4:
        if (r3.hasNext() == false) goto L10;
        Checks r5 = (Checks) r3.next();
        if (r5.b(r4) == false) goto L4;
        return r5.a(r4);
    L10:
        return CheckResult.IllegalFunctionName.f90553b;
    }

    public abstract List b();
}
