package org.chromium.net.internal.com.google.protobuf;

import java.io.IOException;
import org.chromium.net.internal.com.google.protobuf.zzb;
import org.chromium.net.internal.com.google.protobuf.zzc;

/* JADX INFO: loaded from: classes7.dex */
public abstract class zzc<MessageType extends zzc<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> implements zzbs {
    protected int memoizedHashCode;

    public zzc() {
        this.memoizedHashCode = 0;
    }

    private final String c(String r3) {
        return "Serializing " + getClass().getName() + " to a " + r3 + " threw an IOException (should never happen).";
    }

    public final byte[] a() {
        int r3 = zzx();     // Catch: IOException -> L4
        byte[] r4 = new byte[r3];     // Catch: IOException -> L4
        zzx r5 = new zzx(r4, 0, r3, null);     // Catch: IOException -> L4
        b(r5);     // Catch: IOException -> L4
        r5.x();     // Catch: IOException -> L4
        return r4;
    L4:
        e = move-exception;
        throw new RuntimeException(c("byte array"), e);
    }

    int d(zzcd r3) {
        throw null;
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzbs
    public final zzp zzt() {
        int r3 = zzx();     // Catch: IOException -> L4
        zzp r4 = zzp.f98531b;     // Catch: IOException -> L4
        byte[] r5 = new byte[r3];     // Catch: IOException -> L4
        zzx r6 = new zzx(r5, 0, r3, null);     // Catch: IOException -> L4
        b(r6);     // Catch: IOException -> L4
        return zzm.a(r6, r5);
    L4:
        e = move-exception;
        throw new RuntimeException(c("ByteString"), e);
    }
}
