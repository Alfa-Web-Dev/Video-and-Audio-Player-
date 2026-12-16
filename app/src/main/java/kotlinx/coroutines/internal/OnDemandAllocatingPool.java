package kotlinx.coroutines.internal;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0005R\u000b\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004R\u0013\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\t8\u0002X\u0082\u0004¨\u0006\u000b"}, d2 = {"Lkotlinx/coroutines/internal/OnDemandAllocatingPool;", "T", "", "", "c", "()Ljava/lang/String;", InAppPurchaseConstants.METHOD_TO_STRING, "Lkotlinx/atomicfu/AtomicInt;", "controlState", "Lkotlinx/atomicfu/AtomicArray;", "elements", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class OnDemandAllocatingPool<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f92683b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ AtomicReferenceArray f92684a;
    private volatile /* synthetic */ int controlState$volatile;

    static {
        f92683b = AtomicIntegerFieldUpdater.newUpdater(OnDemandAllocatingPool.class, "controlState$volatile");
    }

    private static final /* synthetic */ AtomicIntegerFieldUpdater a() {
        return f92683b;
    }

    private final /* synthetic */ AtomicReferenceArray b() {
        return this.f92684a;
    }

    public final String c() {
        int r3 = a().get(this);
        IntRange r4 = RangesKt.u(0, Integer.MAX_VALUE & r3);
        ArrayList r5 = new ArrayList(CollectionsKt.y(r4, 10));
        Iterator<Integer> r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r5.add(b().get(((IntIterator) r6).nextInt()));
        goto L4
    L6:
        String r7 = r5.toString();
        if ((r3 & Integer.MIN_VALUE) == 0) goto L9;
        String r8 = "[closed]";
    L11:
        return r7 + r8;
    L9:
        r8 = "";
        goto L11
    }

    public String toString() {
        return "OnDemandAllocatingPool(" + c() + ')';
    }
}
