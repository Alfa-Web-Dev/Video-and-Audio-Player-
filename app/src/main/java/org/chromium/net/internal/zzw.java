package org.chromium.net.internal;

import java.util.List;
import org.chromium.net.internal.com.google.protobuf.GeneratedMessageLite;
import org.chromium.net.internal.com.google.protobuf.zzbt;
import org.chromium.net.internal.com.google.protobuf.zzbz;

/* JADX INFO: loaded from: classes7.dex */
public final class zzw extends GeneratedMessageLite<zzw, zzs> implements zzbt {
    public static final int CONSTRAINED_VALUES_FIELD_NUMBER = 8;
    private static final zzw DEFAULT_INSTANCE = null;
    private static volatile zzbz<zzw> PARSER;
    private org.chromium.net.internal.com.google.protobuf.zzax<zzu> constrainedValues_;

    static {
        zzw r3 = new zzw();
        DEFAULT_INSTANCE = r3;
        GeneratedMessageLite.o(zzw.class, r3);
    }

    private zzw() {
        this.constrainedValues_ = GeneratedMessageLite.l();
    }

    public static zzw A() {
        return DEFAULT_INSTANCE;
    }

    static /* bridge */ /* synthetic */ zzw z() {
        return DEFAULT_INSTANCE;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.GeneratedMessageLite
    protected final Object u(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L38;
        if (r6 == 2) goto L36;
        if (r6 == 3) goto L34;
        zzv r7 = null;
        if (r6 == 4) goto L32;
        if (r6 == 5) goto L30;
        if (r6 != 6) goto L28;
        zzbz<zzw> r8 = PARSER;
        if (r8 == null) goto L17;
        return r8;
    L17:
        monitor-enter(zzw.class);
        zzbz r9 = PARSER;     // Catch: Throwable -> L21
        if (r9 != null) goto L23;
        r9 = new org.chromium.net.internal.com.google.protobuf.zzaq(DEFAULT_INSTANCE);     // Catch: Throwable -> L21
        PARSER = r9;     // Catch: Throwable -> L21
    L23:
        monitor-exit(zzw.class);     // Catch: Throwable -> L21
        return r9;
    L21:
        th = move-exception;
        throw th;
    L28:
        throw null;
    L30:
        return DEFAULT_INSTANCE;
    L32:
        return new zzs(r7);
    L34:
        return new zzw();
    L36:
        return GeneratedMessageLite.x(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\b\b\u0001\u0000\u0001\u0000\b\u001b", new Object[]{"constrainedValues_", zzu.class});
    L38:
        return (byte) 1;
    }

    public final List y() {
        return this.constrainedValues_;
    }
}
