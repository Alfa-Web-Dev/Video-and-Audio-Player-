package org.chromium.net.internal;

import org.chromium.net.internal.com.google.protobuf.GeneratedMessageLite;
import org.chromium.net.internal.com.google.protobuf.zzbn;
import org.chromium.net.internal.com.google.protobuf.zzbt;
import org.chromium.net.internal.com.google.protobuf.zzbz;

/* JADX INFO: loaded from: classes7.dex */
public final class zzm extends GeneratedMessageLite<zzm, zzk> implements zzbt {
    private static final zzm DEFAULT_INSTANCE = null;
    public static final int ENABLED_FIELD_NUMBER = 1;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile zzbz<zzm> PARSER;
    private int bitField0_;
    private boolean enabled_;
    private zzbn<String, org.chromium.net.internal.com.google.protobuf.zzp> params_;

    static {
        zzm r3 = new zzm();
        DEFAULT_INSTANCE = r3;
        GeneratedMessageLite.o(zzm.class, r3);
    }

    private zzm() {
        this.params_ = zzbn.g();
    }

    static /* bridge */ /* synthetic */ zzm y() {
        return DEFAULT_INSTANCE;
    }

    public static zzm z() {
        return DEFAULT_INSTANCE;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.GeneratedMessageLite
    protected final Object u(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L38;
        if (r6 == 2) goto L36;
        if (r6 == 3) goto L34;
        zzo r7 = null;
        if (r6 == 4) goto L32;
        if (r6 == 5) goto L30;
        if (r6 != 6) goto L28;
        zzbz<zzm> r8 = PARSER;
        if (r8 == null) goto L17;
        return r8;
    L17:
        monitor-enter(zzm.class);
        zzbz r9 = PARSER;     // Catch: Throwable -> L21
        if (r9 != null) goto L23;
        r9 = new org.chromium.net.internal.com.google.protobuf.zzaq(DEFAULT_INSTANCE);     // Catch: Throwable -> L21
        PARSER = r9;     // Catch: Throwable -> L21
    L23:
        monitor-exit(zzm.class);     // Catch: Throwable -> L21
        return r9;
    L21:
        th = move-exception;
        throw th;
    L28:
        throw null;
    L30:
        return DEFAULT_INSTANCE;
    L32:
        return new zzk(r7);
    L34:
        return new zzm();
    L36:
        return GeneratedMessageLite.x(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0001\u0000\u0000\u0001ဇ\u0000\u00022", new Object[]{"bitField0_", "enabled_", "params_", zzl.f98634a});
    L38:
        return (byte) 1;
    }
}
