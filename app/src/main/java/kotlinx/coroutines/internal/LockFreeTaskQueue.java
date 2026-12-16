package kotlinx.coroutines.internal;

import androidx.exifinterface.media.ExifInterface;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R!\u0010\u0016\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00028\u00000\u0014j\b\u0012\u0004\u0012\u00028\u0000`\u00150\u00138\u0002X\u0082\u0004¨\u0006\u0017"}, d2 = {"Lkotlinx/coroutines/internal/LockFreeTaskQueue;", "", ExifInterface.LONGITUDE_EAST, "", "singleConsumer", "<init>", "(Z)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "element", "a", "(Ljava/lang/Object;)Z", "e", "()Ljava/lang/Object;", "", "c", "()I", "size", "Lkotlinx/atomicfu/AtomicRef;", "Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;", "Lkotlinx/coroutines/internal/Core;", "_cur", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class LockFreeTaskQueue<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f92665a = null;
    private volatile /* synthetic */ Object _cur$volatile;

    static {
        f92665a = AtomicReferenceFieldUpdater.newUpdater(LockFreeTaskQueue.class, Object.class, "_cur$volatile");
    }

    public LockFreeTaskQueue(boolean r3) {
        this._cur$volatile = new LockFreeTaskQueueCore(8, r3);
    }

    private static final /* synthetic */ AtomicReferenceFieldUpdater d() {
        return f92665a;
    }

    public final boolean a(Object r5) {
        AtomicReferenceFieldUpdater r3 = d();
    L3:
        LockFreeTaskQueueCore r4 = (LockFreeTaskQueueCore) r3.get(this);
        int r6 = r4.a(r5);
        if (r6 == 0) goto L12;
        if (r6 != 1) goto L7;
        androidx.concurrent.futures.a.a(d(), this, r4, r4.l());
        goto L3
    L7:
        if (r6 != 2) goto L3;
        return false;
    L12:
        return true;
    }

    public final void b() {
        AtomicReferenceFieldUpdater r3 = d();
    L3:
        LockFreeTaskQueueCore r4 = (LockFreeTaskQueueCore) r3.get(this);
        if (r4.d() == true) goto L5;
        androidx.concurrent.futures.a.a(d(), this, r4, r4.l());
        goto L3
    }

    public final int c() {
        return ((LockFreeTaskQueueCore) d().get(this)).g();
    }

    public final Object e() {
        AtomicReferenceFieldUpdater r3 = d();
    L3:
        LockFreeTaskQueueCore r4 = (LockFreeTaskQueueCore) r3.get(this);
        Object r5 = r4.m();
        if (r5 != LockFreeTaskQueueCore.f92669h) goto L5;
        androidx.concurrent.futures.a.a(d(), this, r4, r4.l());
        goto L3
    L5:
        return r5;
    }
}
