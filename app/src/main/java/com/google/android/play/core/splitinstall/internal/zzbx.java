package com.google.android.play.core.splitinstall.internal;

import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.Callable;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbx extends RuntimeException {
    private zzbx(Exception r3) {
        super("TunnelExceptions should always be unwrapped to deal with the checked exception underneath, this message should never be seen if TunnelException is used properly.", r3);
    }

    public static Object g(Callable r3) {
        r3.getClass();
        return r3.call();
    L8:
        e = move-exception;
        throw e;
    L5:
        e = move-exception;
        throw new zzbx(e);
    }

    public final synchronized Exception d() {
        monitor-enter(this);
        Throwable r3 = super.getCause();     // Catch: Throwable -> L6
        r3.getClass();     // Catch: Throwable -> L6
        Exception r4 = (Exception) r3;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }

    public final Exception f(Class r13) {
        Class[] r3 = {r13};
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r5 > 0) goto L33;
        Class r6 = r3[r5];
        if (RuntimeException.class.isAssignableFrom(r6) == true) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        Object[] r7 = new Object[2];
        r7[0] = "getCause";
        r7[1] = r6;
        int r8 = 0;
    L7:
        if (r8 >= 2) goto L16;
        Object r9 = r7[r8];
        if (r9 != null) goto L38;
        String r10 = "null";
    L15:
        r7[r8] = r10;
        r8 = r8 + 1;
        goto L7
    L38:
        r10 = r9.toString();     // Catch: Exception -> L13
    L13:
        e = move-exception;
        String r11 = r9.getClass().getName() + "@" + Integer.toHexString(System.identityHashCode(r9));
        Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(r11), e);
        r10 = "<" + r11 + " threw " + e.getClass().getName() + ">";
        goto L15
    L16:
        StringBuilder r12 = new StringBuilder(Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE);
        int r14 = 0;
    L18:
        if (r4 >= 2) goto L23;
        int r15 = "The cause of a TunnelException can never be a RuntimeException, but %s argument was %s".indexOf("%s", r14);
        if (r15 == (-1)) goto L23;
        r12.append("The cause of a TunnelException can never be a RuntimeException, but %s argument was %s", r14, r15);
        r12.append(r7[r4]);
        r14 = r15 + 2;
        r4 = r4 + 1;
    L23:
        r12.append("The cause of a TunnelException can never be a RuntimeException, but %s argument was %s", r14, 86);
        if (r4 >= 2) goto L30;
        r12.append(" [");
        int r16 = r4 + 1;
        r12.append(r7[r4]);
    L26:
        if (r16 >= 2) goto L28;
        r12.append(", ");
        r12.append(r7[r16]);
        r16 = r16 + 1;
        goto L26
    L28:
        r12.append(']');
    L30:
        throw new IllegalArgumentException(r12.toString());
    L33:
        if (r13.isInstance(d()) == true) goto L35;
        Exception r17 = d();
        ClassCastException r18 = new ClassCastException(String.format("getCause(%s) doesn't match underlying exception", new Object[]{r13}));
        r18.initCause(r17);
        throw r18;
    L35:
        return (Exception) r13.cast(d());
    }

    @Override // java.lang.Throwable
    public final /* bridge */ /* synthetic */ Throwable getCause() {
        return d();
    }
}
