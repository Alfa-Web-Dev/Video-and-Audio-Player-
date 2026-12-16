package ads_mobile_sdk;

import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.selects.SelectClause1;
import kotlinx.coroutines.selects.SelectClause2;

/* JADX INFO: loaded from: classes.dex */
public final class s43 implements Channel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Channel f14184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Channel f14185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MutableSharedFlow f14186c;

    public s43(Channel r3, MutableSharedFlow r4) {
        this.f14185b = r3;
        this.f14186c = r4;
        this.f14184a = r3;
    }

    public final Object a(Unit r6, Continuation r7) {
        if ((r7 instanceof r43) == false) goto L7;
        r43 r3 = (r43) r7;
        int r4 = r3.f13522e;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f13522e = r4 - Integer.MIN_VALUE;
    L8:
        Object r8 = r3.f13520c;
        Object r5 = IntrinsicsKt.g();
        int r9 = r3.f13522e;
        if (r9 == 0) goto L16;
        if (r9 == 1) goto L15;
        if (r9 != 2) goto L14;
        ResultKt.b(r8);
    L24:
        return Unit.f86163a;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        r6 = r3.f13519b;
        s43 r10 = r3.f13518a;
        ResultKt.b(r8);
    L20:
        MutableSharedFlow r11 = r10.f14186c;
        r3.f13518a = null;
        r3.f13519b = null;
        r3.f13522e = 2;
        if (r11.emit(r6, r3) != r5) goto L24;
    L22:
        return r5;
    L16:
        ResultKt.b(r8);
        Channel r12 = this.f14185b;
        r3.f13518a = this;
        r3.f13519b = r6;
        r3.f13522e = 1;
        if (r12.send(r6, r3) == r5) goto L22;
        r10 = this;
    L7:
        r3 = new r43(this, r7);
        goto L8
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final void cancel(CancellationException r3) {
        this.f14184a.cancel(r3);
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final boolean close(Throwable r3) {
        return this.f14184a.close(r3);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final SelectClause1 getOnReceive() {
        return this.f14184a.getOnReceive();
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final SelectClause1 getOnReceiveCatching() {
        return this.f14184a.getOnReceiveCatching();
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final SelectClause2 getOnSend() {
        return this.f14184a.getOnSend();
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final void invokeOnClose(Function1 r3) {
        Intrinsics.h(r3, "handler");
        this.f14184a.invokeOnClose(r3);
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final boolean isClosedForSend() {
        return this.f14184a.isClosedForSend();
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final ChannelIterator iterator() {
        return this.f14184a.iterator();
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final Object receive(Continuation r3) {
        return this.f14184a.receive(r3);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    /* JADX INFO: renamed from: receiveCatching-JP2dKIU, reason: not valid java name */
    public final Object mo1receiveCatchingJP2dKIU(Continuation r3) {
        Object r4 = this.f14184a.mo1receiveCatchingJP2dKIU(r3);
        IntrinsicsKt.g();
        return r4;
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    public final /* bridge */ /* synthetic */ Object send(Object r3, Continuation r4) {
        return a((Unit) r3, r4);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    /* JADX INFO: renamed from: tryReceive-PtdJZtk, reason: not valid java name */
    public final Object mo2tryReceivePtdJZtk() {
        return this.f14184a.mo2tryReceivePtdJZtk();
    }

    @Override // kotlinx.coroutines.channels.SendChannel
    /* JADX INFO: renamed from: trySend-JP2dKIU, reason: not valid java name */
    public final Object mo3trySendJP2dKIU(Object r4) {
        Unit r5 = (Unit) r4;
        Intrinsics.h(r5, "element");
        Object r3 = this.f14185b.mo3trySendJP2dKIU(r5);
        MutableSharedFlow r6 = this.f14186c;
        if ((r3 instanceof ChannelResult.Failed) == true) goto L5;
        Unit r7 = (Unit) r3;
        r6.g(r5);
    L5:
        return r3;
    }
}
