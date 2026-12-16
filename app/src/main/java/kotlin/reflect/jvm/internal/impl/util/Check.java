package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;

/* JADX INFO: loaded from: classes7.dex */
public interface Check {

    public static final class DefaultImpls {
        public static String a(Check r3, FunctionDescriptor r4) {
            Intrinsics.h(r4, "functionDescriptor");
            if (r3.b(r4) == false) goto L5;
            return null;
        L5:
            return r3.getDescription();
        }
    }

    String a(FunctionDescriptor r3);

    boolean b(FunctionDescriptor r3);

    String getDescription();
}
