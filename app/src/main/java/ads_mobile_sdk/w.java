package ads_mobile_sdk;

import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class w extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f17199a = null;

    static {
        f17199a = new w();
    }

    public w() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        WeakReference r4 = (WeakReference) r3;
        Intrinsics.h(r4, "it");
        if (r4.get() != null) goto L5;
        boolean r5 = true;
    L7:
        return Boolean.valueOf(r5);
    L5:
        r5 = false;
        goto L7
    }
}
