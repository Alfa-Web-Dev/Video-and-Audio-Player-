package io.ktor.utils.io.core;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.pool.ObjectPool;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0004¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001a\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\u0011\u0010$\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0011\u0010(\u001a\u00020%8F¢\u0006\u0006\u001a\u0004\b&\u0010'\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006)"}, d2 = {"Lio/ktor/utils/io/core/BytePacketBuilder;", "Lio/ktor/utils/io/core/Output;", "Lio/ktor/utils/io/pool/ObjectPool;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "pool", "<init>", "(Lio/ktor/utils/io/pool/ObjectPool;)V", "", "y", "()V", "Lio/ktor/utils/io/bits/Memory;", "source", "", "offset", "length", "B", "(Ljava/nio/ByteBuffer;II)V", "", "value", "E0", "(C)Lio/ktor/utils/io/core/BytePacketBuilder;", "", "F0", "(Ljava/lang/CharSequence;)Lio/ktor/utils/io/core/BytePacketBuilder;", "startIndex", "endIndex", "K0", "(Ljava/lang/CharSequence;II)Lio/ktor/utils/io/core/BytePacketBuilder;", "Lio/ktor/utils/io/core/ByteReadPacket;", "M0", "()Lio/ktor/utils/io/core/ByteReadPacket;", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "O0", "()I", "size", "", "P0", "()Z", "isEmpty", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class BytePacketBuilder extends Output {
    public /* synthetic */ BytePacketBuilder(ObjectPool r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L5;
        r3 = ChunkBuffer.f84826j.c();
    L5:
        this(r3);
    }

    @Override // io.ktor.utils.io.core.Output
    protected final void B(ByteBuffer r3, int r4, int r5) {
        Intrinsics.h(r3, "source");
    }

    public BytePacketBuilder E0(char r3) {
        return (BytePacketBuilder) super.j(r3);
    }

    public BytePacketBuilder F0(CharSequence r3) {
        return (BytePacketBuilder) super.k(r3);
    }

    public BytePacketBuilder K0(CharSequence r3, int r4, int r5) {
        return (BytePacketBuilder) super.l(r3, r4, r5);
    }

    public final ByteReadPacket M0() {
        int r3 = O0();
        ChunkBuffer r4 = X();
        if (r4 != null) goto L7;
        return ByteReadPacket.f84791i.a();
    L7:
        return new ByteReadPacket(r4, r3, I());
    }

    public final int O0() {
        return O();
    }

    public final boolean P0() {
        if (O() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // io.ktor.utils.io.core.Output, java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(char r3) {
        return E0(r3);
    }

    @Override // io.ktor.utils.io.core.Output
    public /* bridge */ /* synthetic */ Output j(char r3) {
        return E0(r3);
    }

    @Override // io.ktor.utils.io.core.Output
    public /* bridge */ /* synthetic */ Output k(CharSequence r3) {
        return F0(r3);
    }

    @Override // io.ktor.utils.io.core.Output
    public /* bridge */ /* synthetic */ Output l(CharSequence r3, int r4, int r5) {
        return K0(r3, r4, r5);
    }

    public String toString() {
        return "BytePacketBuilder(" + O0() + " bytes written)";
    }

    @Override // io.ktor.utils.io.core.Output
    protected final void y() {
    }

    @Override // io.ktor.utils.io.core.Output, java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(CharSequence r3) {
        return F0(r3);
    }

    public BytePacketBuilder(ObjectPool r3) {
        Intrinsics.h(r3, "pool");
        super(r3);
    }

    @Override // io.ktor.utils.io.core.Output, java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(CharSequence r3, int r4, int r5) {
        return K0(r3, r4, r5);
    }
}
