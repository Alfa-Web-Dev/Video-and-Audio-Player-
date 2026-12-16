package kotlinx.coroutines.channels;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.ads.RequestConfiguration;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000\u0002B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0001\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0001\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0013\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0018\u0010\u0014J!\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u0019\u0010\u0010J+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010 \u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b \u0010!J)\u0010&\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u001d\u0010)\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u001c¢\u0006\u0004\b)\u0010*R\u001c\u0010-\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068F¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00102\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0013\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r038\u0002X\u0082\u0004¨\u00065"}, d2 = {"Lkotlinx/coroutines/channels/ChannelSegment;", ExifInterface.LONGITUDE_EAST, "Lkotlinx/coroutines/internal/Segment;", "", "id", "prev", "Lkotlinx/coroutines/channels/BufferedChannel;", "channel", "", "pointers", "<init>", "(JLkotlinx/coroutines/channels/ChannelSegment;Lkotlinx/coroutines/channels/BufferedChannel;I)V", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "value", "", "(ILjava/lang/Object;)V", "element", RequestConfiguration.MAX_AD_CONTENT_RATING_G, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(I)Ljava/lang/Object;", "D", "w", "(I)V", "B", "F", TypedValues.TransitionType.S_FROM, TypedValues.TransitionType.S_TO, "", "v", "(ILjava/lang/Object;Ljava/lang/Object;)Z", "update", "x", "(ILjava/lang/Object;)Ljava/lang/Object;", "", "cause", "Lkotlin/coroutines/CoroutineContext;", "context", CmcdData.STREAMING_FORMAT_SS, "(ILjava/lang/Throwable;Lkotlin/coroutines/CoroutineContext;)V", "receiver", "C", "(IZ)V", "e", "Lkotlinx/coroutines/channels/BufferedChannel;", "_channel", "y", "()Lkotlinx/coroutines/channels/BufferedChannel;", "r", "()I", "numberOfSlots", "Lkotlinx/atomicfu/AtomicArray;", "data", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class ChannelSegment<E> extends Segment<ChannelSegment<E>> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BufferedChannel f91327e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final /* synthetic */ AtomicReferenceArray f91328f;

    public ChannelSegment(long r3, ChannelSegment r4, BufferedChannel r5, int r6) {
        super(r3, r4, r6);
        this.f91327e = r5;
        this.f91328f = new AtomicReferenceArray(BufferedChannelKt.f91298b * 2);
    }

    private final void E(int r3, Object r4) {
        z().set(r3 * 2, r4);
    }

    private final /* synthetic */ AtomicReferenceArray z() {
        return this.f91328f;
    }

    public final Object A(int r3) {
        return z().get(r3 * 2);
    }

    public final Object B(int r3) {
        return z().get((r3 * 2) + 1);
    }

    public final void C(int r5, boolean r6) {
        if (r6 == false) goto L4;
        y().v1((this.f92688c * ((long) BufferedChannelKt.f91298b)) + ((long) r5));
    L4:
        t();
    }

    public final Object D(int r3) {
        Object r4 = A(r3);
        w(r3);
        return r4;
    }

    public final void F(int r3, Object r4) {
        z().set((r3 * 2) + 1, r4);
    }

    public final void G(int r3, Object r4) {
        E(r3, r4);
    }

    @Override // kotlinx.coroutines.internal.Segment
    public int r() {
        return BufferedChannelKt.f91298b;
    }

    @Override // kotlinx.coroutines.internal.Segment
    public void s(int r4, Throwable r5, CoroutineContext r6) {
        int r7 = BufferedChannelKt.f91298b;
        if (r4 < r7) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == false) goto L8;
        r4 = r4 - r7;
    L8:
        Object r8 = A(r4);
    L9:
        Object r9 = B(r4);
        if ((r9 instanceof Waiter) == true) goto L40;
        if ((r9 instanceof WaiterEB) == true) goto L40;
        if (r9 == BufferedChannelKt.j()) goto L34;
        if (r9 == BufferedChannelKt.i()) goto L34;
        if (r9 == BufferedChannelKt.p()) goto L9;
        if (r9 == BufferedChannelKt.q()) goto L9;
        if (r9 != BufferedChannelKt.f()) goto L27;
        return;
    L27:
        if (r9 != BufferedChannelKt.f91300d) goto L30;
        return;
    L30:
        if (r9 != BufferedChannelKt.z()) goto L33;
        return;
    L33:
        throw new IllegalStateException(("unexpected state: " + r9).toString());
    L34:
        w(r4);
        if (r3 == false) goto L64;
        Function1 r10 = y().f91270b;
        if (r10 == null) goto L65;
        OnUndeliveredElementKt.a(r10, r8, r6);
        return;
    L65:
        return;
    L64:
        return;
    L40:
        if (r3 == false) goto L42;
        Symbol r11 = BufferedChannelKt.j();
    L44:
        if (v(r4, r9, r11) == false) goto L9;
        w(r4);
        C(r4, !r3);
        if (r3 == false) goto L66;
        Function1 r12 = y().f91270b;
        if (r12 == null) goto L67;
        OnUndeliveredElementKt.a(r12, r8, r6);
        return;
    L67:
        return;
    L66:
        return;
    L42:
        r11 = BufferedChannelKt.i();
        goto L44
    L5:
        r3 = false;
        goto L6
    }

    public final boolean v(int r3, Object r4, Object r5) {
        return io.ktor.utils.io.pool.a.a(z(), (r3 * 2) + 1, r4, r5);
    }

    public final void w(int r3) {
        E(r3, null);
    }

    public final Object x(int r3, Object r4) {
        return z().getAndSet((r3 * 2) + 1, r4);
    }

    public final BufferedChannel y() {
        BufferedChannel r3 = this.f91327e;
        Intrinsics.e(r3);
        return r3;
    }
}
