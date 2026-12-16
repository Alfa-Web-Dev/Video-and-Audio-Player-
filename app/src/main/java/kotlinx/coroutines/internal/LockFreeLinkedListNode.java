package kotlinx.coroutines.internal;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.InternalCoroutinesApi;

/* JADX INFO: loaded from: classes7.dex */
@InternalCoroutinesApi
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\t\u001a\u00060\u0000j\u0002`\u00072\n\u0010\b\u001a\u00060\u0000j\u0002`\u0007H\u0082\u0010¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00020\f2\n\u0010\u000b\u001a\u00060\u0000j\u0002`\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0007H\u0082\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u0000j\u0002`\u0007¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u0000j\u0002`\u00072\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001c\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u0000j\u0002`\u00072\n\u0010\u000b\u001a\u00060\u0000j\u0002`\u0007H\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0007H\u0001¢\u0006\u0004\b \u0010\u0010J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0015\u0010)\u001a\u00060\u0000j\u0002`\u00078F¢\u0006\u0006\u001a\u0004\b(\u0010\u0010R\u0015\u0010+\u001a\u00060\u0000j\u0002`\u00078F¢\u0006\u0006\u001a\u0004\b*\u0010\u0010R\u0011\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00010,8\u0002X\u0082\u0004R\u0011\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00000,8\u0002X\u0082\u0004R\u0013\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040,8\u0002X\u0082\u0004¨\u00060"}, d2 = {"Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "", "<init>", "()V", "Lkotlinx/coroutines/internal/Removed;", CmcdData.STREAMING_FORMAT_SS, "()Lkotlinx/coroutines/internal/Removed;", "Lkotlinx/coroutines/internal/Node;", "current", CmcdData.STREAMING_FORMAT_HLS, "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "next", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "g", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "node", "", "e", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Z", "", "permissionsBitmask", "c", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;I)Z", "forbiddenElementsBit", "f", "(I)V", "d", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Z", CampaignEx.JSON_KEY_AD_Q, "()Z", "r", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "p", "isRemoved", "j", "()Ljava/lang/Object;", CampaignEx.JSON_KEY_AD_K, "nextNode", CmcdData.STREAM_TYPE_LIVE, "prevNode", "Lkotlinx/atomicfu/AtomicRef;", "_next", "_prev", "_removedRef", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public class LockFreeLinkedListNode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f92662a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f92663b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f92664c = null;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        f92662a = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_next$volatile");
        f92663b = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_prev$volatile");
        f92664c = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_removedRef$volatile");
    }

    public LockFreeLinkedListNode() {
        this._next$volatile = this;
        this._prev$volatile = this;
    }

    private final LockFreeLinkedListNode g() {
    L2:
        LockFreeLinkedListNode r3 = (LockFreeLinkedListNode) n().get(this);
        LockFreeLinkedListNode r4 = r3;
    L3:
        LockFreeLinkedListNode r5 = null;
    L4:
        Object r6 = m().get(r4);
        if (r6 == this) goto L6;
        if (p() == true) goto L14;
        if ((r6 instanceof Removed) == true) goto L17;
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        r5 = r4;
        r4 = (LockFreeLinkedListNode) r6;
        goto L4
    L17:
        if (r5 != null) goto L19;
        r4 = (LockFreeLinkedListNode) n().get(r4);
        goto L4
    L19:
        if (androidx.concurrent.futures.a.a(m(), r5, r4, ((Removed) r6).f92685a) == false) goto L2;
        r4 = r5;
        goto L3
    L14:
        return null;
    L6:
        if (r3 == r4) goto L11;
        if (androidx.concurrent.futures.a.a(n(), this, r3, r4) == false) goto L2;
    L11:
        return r4;
    }

    private final LockFreeLinkedListNode h(LockFreeLinkedListNode r3) {
    L3:
        if (r3.p() == false) goto L4;
        r3 = (LockFreeLinkedListNode) n().get(r3);
        goto L3
    L4:
        return r3;
    }

    private final void i(LockFreeLinkedListNode r4) {
        AtomicReferenceFieldUpdater r3 = n();
    L3:
        LockFreeLinkedListNode r5 = (LockFreeLinkedListNode) r3.get(r4);
        if (j() != r4) goto L16;
        if (androidx.concurrent.futures.a.a(n(), r4, r5, this) == false) goto L3;
        if (p() == false) goto L15;
        r4.g();
        return;
    L15:
        return;
    }

    private static final /* synthetic */ AtomicReferenceFieldUpdater m() {
        return f92662a;
    }

    private static final /* synthetic */ AtomicReferenceFieldUpdater n() {
        return f92663b;
    }

    private static final /* synthetic */ AtomicReferenceFieldUpdater o() {
        return f92664c;
    }

    private final Removed s() {
        Removed r3 = (Removed) o().get(this);
        if (r3 != null) goto L6;
        Removed r4 = new Removed(this);
        o().set(this, r4);
        return r4;
    L6:
        return r3;
    }

    public final boolean c(LockFreeLinkedListNode r4, int r5) {
    L2:
        LockFreeLinkedListNode r3 = l();
        if ((r3 instanceof ListClosed) == true) goto L5;
        if (r3.d(r4, this) == false) goto L2;
        return true;
    L5:
        if ((((ListClosed) r3).f92661d & r5) == 0) goto L7;
        return false;
    L7:
        if (r3.c(r4, r5) == false) goto L17;
        return true;
    L17:
        return false;
    }

    public final boolean d(LockFreeLinkedListNode r3, LockFreeLinkedListNode r4) {
        n().set(r3, this);
        m().set(r3, r4);
        if (androidx.concurrent.futures.a.a(m(), this, r4, r3) == true) goto L6;
        return false;
    L6:
        r3.i(r4);
        return true;
    }

    public final boolean e(LockFreeLinkedListNode r3) {
        n().set(r3, this);
        m().set(r3, this);
    L4:
        if (j() != this) goto L5;
        if (androidx.concurrent.futures.a.a(m(), this, this, r3) == false) goto L4;
        r3.i(this);
        return true;
    L5:
        return false;
    }

    public final void f(int r3) {
        c(new ListClosed(r3), r3);
    }

    public final Object j() {
        return m().get(this);
    }

    public final LockFreeLinkedListNode k() {
        Object r3 = j();
        if ((r3 instanceof Removed) == false) goto L5;
        Removed r4 = (Removed) r3;
    L6:
        if (r4 == null) goto L11;
        LockFreeLinkedListNode r5 = r4.f92685a;
        if (r5 == null) goto L11;
        return r5;
    L11:
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (LockFreeLinkedListNode) r3;
    L5:
        r4 = null;
        goto L6
    }

    public final LockFreeLinkedListNode l() {
        LockFreeLinkedListNode r3 = g();
        if (r3 == null) goto L5;
        return r3;
    L5:
        return h((LockFreeLinkedListNode) n().get(this));
    }

    public boolean p() {
        return j() instanceof Removed;
    }

    public boolean q() {
        if (r() != null) goto L6;
        return true;
    L6:
        return false;
    }

    public final LockFreeLinkedListNode r() {
    L2:
        Object r3 = j();
        if ((r3 instanceof Removed) == true) goto L5;
        if (r3 == this) goto L8;
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        LockFreeLinkedListNode r4 = (LockFreeLinkedListNode) r3;
        Removed r5 = r4.s();
        if (androidx.concurrent.futures.a.a(m(), this, r3, r5) == false) goto L2;
        r4.g();
        return null;
    L8:
        return (LockFreeLinkedListNode) r3;
    L5:
        return ((Removed) r3).f92685a;
    }

    public String toString() {
        return new AnonymousClass1(this) + '@' + DebugStringsKt.b(this);
    }
}
