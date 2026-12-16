package io.ktor.utils.io.core;

import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ljava/nio/ByteBuffer;", "it", "", "a", "(Ljava/nio/ByteBuffer;)V"}, k = 3, mv = {1, 6, 0})
final class ByteReadPacketExtensionsKt$ByteReadPacket$2 extends Lambda implements Function1<ByteBuffer, Unit> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ByteReadPacketExtensionsKt$ByteReadPacket$2 f84795i = null;

    static {
        f84795i = new ByteReadPacketExtensionsKt$ByteReadPacket$2();
    }

    ByteReadPacketExtensionsKt$ByteReadPacket$2() {
        super(1);
    }

    public final void a(ByteBuffer r3) {
        Intrinsics.h(r3, "it");
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r3) {
        a((ByteBuffer) r3);
        return Unit.f86163a;
    }
}
