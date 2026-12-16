package ads_mobile_sdk;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class xv {
    public static Object a(String r3, Function1 r4) {
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r4, "block");
        if (StringsKt.w0(r3) == false) goto L5;
        return null;
    L5:
        return r4.invoke(r3);
    }
}
