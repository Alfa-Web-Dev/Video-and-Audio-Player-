package io.ktor.utils.io.core;

import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ljava/nio/ByteBuffer;", "it", "", "a", "(Ljava/nio/ByteBuffer;)V"}, k = 3, mv = {1, 6, 0})
public final class ByteReadPacketExtensionsKt$ByteReadPacket$1 extends Lambda implements Function1<ByteBuffer, Unit> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ Function1 f84793i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ byte[] f84794j;

    public final void a(ByteBuffer r3) {
        Intrinsics.h(r3, "it");
        this.f84793i.invoke(this.f84794j);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object r3) {
        a((ByteBuffer) r3);
        return Unit.f86163a;
    }
}
