package com.google.android.gms.internal.play_billing;

import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
final class zzit implements PrivilegedExceptionAction {
    zzit() {
    }

    @Override // java.security.PrivilegedExceptionAction
    public final /* bridge */ /* synthetic */ Object run() throws Exception {
        Field[] r3 = Unsafe.class.getDeclaredFields();
        int r4 = r3.length;
        int r5 = 0;
    L4:
        if (r5 >= r4) goto L10;
        Field r6 = r3[r5];
        r6.setAccessible(true);
        Object r7 = r6.get(null);
        if (Unsafe.class.isInstance(r7) == true) goto L8;
        r5 = r5 + 1;
        goto L4
    L8:
        return (Unsafe) Unsafe.class.cast(r7);
    L10:
        return null;
    }
}
