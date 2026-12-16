package org.chromium.net.internal.com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.chromium.net.internal.com.google.protobuf.GeneratedMessageLite;
import org.chromium.net.internal.com.google.protobuf.zzap;

/* JADX INFO: loaded from: classes7.dex */
public abstract class GeneratedMessageLite<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends zzap<MessageType, BuilderType>> extends zzc<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static final Map<Class<?>, GeneratedMessageLite<?, ?>> defaultInstanceMap = null;
    private int memoizedSerializedSize;
    protected zzco unknownFields;

    static {
        defaultInstanceMap = new ConcurrentHashMap();
    }

    public GeneratedMessageLite() {
        this.memoizedSerializedSize = -1;
        this.unknownFields = zzco.c();
    }

    static GeneratedMessageLite g(Class r4) {
        Map<Class<?>, GeneratedMessageLite<?, ?>> r3 = defaultInstanceMap;
        GeneratedMessageLite<?, ?> r5 = r3.get(r4);
        if (r5 == null) goto L17;
    L9:
        if (r5 != null) goto L16;
        GeneratedMessageLite r6 = ((GeneratedMessageLite) zzcu.e(r4)).h();
        if (r6 == null) goto L15;
        r3.put(r4, r6);
        return r6;
    L15:
        throw new IllegalStateException();
    L16:
        return r5;
    L17:
        Class.forName(r4.getName(), true, r4.getClassLoader());     // Catch: ClassNotFoundException -> L6
        r5 = r3.get(r4);
    L6:
        e = move-exception;
        throw new IllegalStateException("Class initialization cannot fail.", e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected static GeneratedMessageLite j(GeneratedMessageLite r7, InputStream r8) {
        zzag r3 = zzag.a();
        int r4 = r8.read();     // Catch: IOException -> L39 zzbe -> L42
        GeneratedMessageLite r5 = null;
        Object[] r6 = 0;
        if (r4 == (-1)) goto L28;
        int r9 = zzu.f98550f;     // Catch: IOException -> L39 zzbe -> L42
        if ((r4 & 128) == 0) goto L27;
        r4 = r4 & 127;
        int r10 = 7;
    L12:
        if (r10 >= 32) goto L21;
        int r11 = r8.read();     // Catch: IOException -> L39 zzbe -> L42
        if (r11 == (-1)) goto L19;
        r4 = r4 | ((r11 & 127) << r10);     // Catch: IOException -> L39 zzbe -> L42
        if ((r11 & 128) == 0) goto L27;
        r10 = r10 + 7;     // Catch: IOException -> L39 zzbe -> L42
        goto L12
    L19:
        throw new zzbe("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");     // Catch: IOException -> L39 zzbe -> L42
    L21:
        if (r10 >= 64) goto L38;
        int r12 = r8.read();     // Catch: IOException -> L39 zzbe -> L42
        if (r12 == (-1)) goto L36;
        if ((r12 & 128) == 0) goto L27;
        r10 = r10 + 7;
        goto L21
    L36:
        throw new zzbe("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");     // Catch: IOException -> L39 zzbe -> L42
    L38:
        throw new zzbe("CodedInputStream encountered a malformed varint.");     // Catch: IOException -> L39 zzbe -> L42
    L27:
        zzt r13 = new zzt(new zza(r8, r4), 4096, r6 == true ? 1 : 0);
        r5 = k(r7, r13, r3);
        r13.b(0);
    L28:
        if (r5 != null) goto L30;
    L34:
        return r5;
    L30:
        if (t(r5, true) == true) goto L34;
        throw new zzcm(r5).d();
    L42:
        e = move-exception;
        if (e.g() == true) goto L46;
        throw e;
    L46:
        throw new zzbe(e);
    L39:
        e = move-exception;
        throw new zzbe(e);
    }

    static GeneratedMessageLite k(GeneratedMessageLite r3, zzu r4, zzag r5) {
        GeneratedMessageLite r6 = r3.i();
        zzcd r7 = zzca.a().b(r6.getClass());     // Catch: RuntimeException -> L5 IOException -> L11 zzcm -> L18 zzbe -> L21
        r7.a(r6, zzv.Q(r4), r5);     // Catch: RuntimeException -> L5 IOException -> L11 zzcm -> L18 zzbe -> L21
        r7.zzd(r6);     // Catch: RuntimeException -> L5 IOException -> L11 zzcm -> L18 zzbe -> L21
        return r6;
    L21:
        e = move-exception;
        if (e.g() == true) goto L25;
        throw e;
    L25:
        throw new zzbe(e);
    L11:
        e = move-exception;
        if ((e.getCause() instanceof zzbe) == false) goto L17;
        throw ((zzbe) e.getCause());
    L17:
        throw new zzbe(e);
    L18:
        e = move-exception;
        throw e.d();
    L5:
        e = move-exception;
        if ((e.getCause() instanceof zzbe) == true) goto L9;
        throw e;
    L9:
        throw ((zzbe) e.getCause());
    }

    protected static zzax l() {
        return zzcb.e();
    }

    protected static void o(Class r3, GeneratedMessageLite r4) {
        r4.n();
        defaultInstanceMap.put(r3, r4);
    }

    static /* synthetic */ boolean q(GeneratedMessageLite r3, boolean r4) {
        return t(r3, false);
    }

    private final int s(zzcd r3) {
        if (r3 != null) goto L6;
        Class<?> r4 = getClass();
        return zzca.a().b(r4).zza(this);
    L6:
        return r3.zza(this);
    }

    private static final boolean t(GeneratedMessageLite r4, boolean r5) {
        byte r3 = ((Byte) r4.u(1, null, null)).byteValue();
        if (r3 != 1) goto L5;
        return true;
    L5:
        if (r3 != 0) goto L8;
        return false;
    L8:
        boolean r6 = zzca.a().b(r4.getClass()).zzi(r4);
        if (r5 == false) goto L14;
        if (true == r6) goto L12;
        GeneratedMessageLite r7 = null;
    L13:
        r4.u(2, r7, null);
        goto L14
    L12:
        r7 = r4;
    L14:
        return r6;
    }

    static Object w(Method r3, Object r4, Object... r5) {
        return r3.invoke(r4, r5);
    L15:
        e = move-exception;
        throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
    L4:
        e = move-exception;
        Throwable r6 = e.getCause();
        if ((r6 instanceof RuntimeException) == true) goto L14;
        if ((r6 instanceof Error) == false) goto L12;
        throw ((Error) r6);
    L12:
        throw new RuntimeException("Unexpected exception thrown by generated accessor method.", r6);
    L14:
        throw ((RuntimeException) r6);
    }

    protected static Object x(zzbs r3, String r4, Object[] r5) {
        return new zzcc(r3, r4, r5);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzbs
    public final void b(zzaa r3) {
        zzca.a().b(getClass()).b(this, zzab.n(r3));
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzc
    final int d(zzcd r4) {
        if (r() == false) goto L9;
        int r5 = s(r4);
        if (r5 < 0) goto L8;
        return r5;
    L8:
        throw new IllegalStateException("serialized size must be non-negative, was " + r5);
    L9:
        int r3 = this.memoizedSerializedSize & Integer.MAX_VALUE;
        if (r3 == Integer.MAX_VALUE) goto L12;
        return r3;
    L12:
        int r6 = s(r4);
        p(r6);
        return r6;
    }

    protected final zzap e() {
        return (zzap) u(5, null, null);
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L9;
        return false;
    L9:
        if (getClass() == r4.getClass()) goto L11;
        return false;
    L11:
        Class<?> r3 = getClass();
        return zzca.a().b(r3).zzh(this, (GeneratedMessageLite) r4);
    }

    public final zzap f() {
        return (zzap) u(5, null, null);
    }

    public final GeneratedMessageLite h() {
        return (GeneratedMessageLite) u(6, null, null);
    }

    public final int hashCode() {
        if (r() == true) goto L9;
        int r3 = this.memoizedHashCode;
        if (r3 != 0) goto L10;
        int r4 = v();
        this.memoizedHashCode = r4;
        return r4;
    L10:
        return r3;
    L9:
        return v();
    }

    final GeneratedMessageLite i() {
        return (GeneratedMessageLite) u(4, null, null);
    }

    protected final void m() {
        zzca.a().b(getClass()).zzd(this);
        n();
    }

    final void n() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    final void p(int r4) {
        if (r4 < 0) goto L6;
        this.memoizedSerializedSize = r4 | (this.memoizedSerializedSize & Integer.MIN_VALUE);
        return;
    L6:
        throw new IllegalStateException("serialized size must be non-negative, was " + r4);
    }

    final boolean r() {
        if ((this.memoizedSerializedSize & Integer.MIN_VALUE) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final String toString() {
        return zzbu.a(this, super.toString());
    }

    protected abstract Object u(int r3, Object r4, Object r5);

    final int v() {
        return zzca.a().b(getClass()).zzb(this);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzbs
    public final /* bridge */ /* synthetic */ zzbr zzI() {
        return f();
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzbs
    public final zzbz zzJ() {
        return (zzbz) u(7, null, null);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzbt
    public /* bridge */ /* synthetic */ zzbs zzu() {
        return h();
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzbt
    public final boolean zzw() {
        return t(this, true);
    }

    @Override // org.chromium.net.internal.com.google.protobuf.zzbs
    public final int zzx() {
        return d(null);
    }
}
