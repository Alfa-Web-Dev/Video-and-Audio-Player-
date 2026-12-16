package kotlinx.coroutines.internal;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \f*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0002/0B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\f\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\f\u0010\rJ3\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u000b2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0000j\b\u0012\u0004\u0012\u00028\u0000`\u000b2\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0000j\b\u0012\u0004\u0012\u00028\u0000`\u000b2\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0005¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010!R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\"R\u0014\u0010#\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010!R\u0011\u0010%\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b$\u0010\u001aR\u0011\u0010(\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b&\u0010'R%\u0010*\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u000b0)8\u0002X\u0082\u0004R\u000b\u0010,\u001a\u00020+8\u0002X\u0082\u0004R\u0013\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010-8\u0002X\u0082\u0004¨\u00061"}, d2 = {"Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;", "", ExifInterface.LONGITUDE_EAST, "", "capacity", "", "singleConsumer", "<init>", "(IZ)V", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "element", "Lkotlinx/coroutines/internal/Core;", "e", "(ILjava/lang/Object;)Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;", "oldHead", "newHead", "n", "(II)Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;", "", CampaignEx.JSON_KEY_AD_K, "()J", "state", "c", "(J)Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "d", "()Z", "a", "(Ljava/lang/Object;)I", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/Object;", CmcdData.STREAM_TYPE_LIVE, "()Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;", "I", "Z", "mask", "j", "isEmpty", "g", "()I", "size", "Lkotlinx/atomicfu/AtomicRef;", "_next", "Lkotlinx/atomicfu/AtomicLong;", "_state", "Lkotlinx/atomicfu/AtomicArray;", "array", "Placeholder", "Companion", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class LockFreeTaskQueueCore<E> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Companion f92666e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f92667f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f92668g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Symbol f92669h = null;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f92670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f92671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f92672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final /* synthetic */ AtomicReferenceArray f92673d;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0006\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000bJ\u0011\u0010\u000e\u001a\u00020\b*\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0011R\u0014\u0010\u001a\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0011R\u0014\u0010\u001c\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0016R\u0014\u0010\u001d\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0011R\u0014\u0010\u001f\u001a\u00020\u001e8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u0011R\u0014\u0010\"\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u0011R\u0014\u0010#\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u0011¨\u0006$"}, d2 = {"Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion;", "", "<init>", "()V", "", "other", "d", "(JJ)J", "", "newHead", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JI)J", "newTail", "c", "a", "(J)I", "INITIAL_CAPACITY", "I", "CAPACITY_BITS", "MAX_CAPACITY_MASK", "HEAD_SHIFT", "HEAD_MASK", "J", "TAIL_SHIFT", "TAIL_MASK", "FROZEN_SHIFT", "FROZEN_MASK", "CLOSED_SHIFT", "CLOSED_MASK", "MIN_ADD_SPIN_CAPACITY", "Lkotlinx/coroutines/internal/Symbol;", "REMOVE_FROZEN", "Lkotlinx/coroutines/internal/Symbol;", "ADD_SUCCESS", "ADD_FROZEN", "ADD_CLOSED", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final int a(long r3) {
            if ((r3 & 2305843009213693952L) == 0) goto L6;
            return 2;
        L6:
            return 1;
        }

        public final long b(long r3, int r5) {
            return d(r3, 1073741823) | ((long) r5);
        }

        public final long c(long r3, int r5) {
            return d(r3, 1152921503533105152L) | (((long) r5) << 30);
        }

        public final long d(long r3, long r4) {
            return r3 & (~r4);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkotlinx/coroutines/internal/LockFreeTaskQueueCore$Placeholder;", "", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "<init>", "(I)V", "a", "I", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Placeholder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f92674a;

        public Placeholder(int r3) {
            this.f92674a = r3;
        }
    }

    static {
        f92666e = new Companion(null);
        f92667f = AtomicReferenceFieldUpdater.newUpdater(LockFreeTaskQueueCore.class, Object.class, "_next$volatile");
        f92668g = AtomicLongFieldUpdater.newUpdater(LockFreeTaskQueueCore.class, "_state$volatile");
        f92669h = new Symbol("REMOVE_FROZEN");
    }

    public LockFreeTaskQueueCore(int r3, boolean r4) {
        this.f92670a = r3;
        this.f92671b = r4;
        int r5 = r3 - 1;
        this.f92672c = r5;
        this.f92673d = new AtomicReferenceArray(r3);
        if (r5 > 1073741823) goto L10;
        if ((r3 & r5) != 0) goto L8;
        return;
    L8:
        throw new IllegalStateException("Check failed.");
    L10:
        throw new IllegalStateException("Check failed.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final LockFreeTaskQueueCore b(long r7) {
        LockFreeTaskQueueCore r3 = new LockFreeTaskQueueCore(this.f92670a * 2, this.f92671b);
        int r4 = (int) (1073741823 & r7);
        int r5 = (int) ((1152921503533105152L & r7) >> 30);
    L3:
        int r6 = this.f92672c;
        if ((r4 & r6) == (r6 & r5)) goto L9;
        Object r8 = f().get(this.f92672c & r4);
        if (r8 != null) goto L8;
        r8 = new Placeholder(r4);
    L8:
        r3.f().set(r3.f92672c & r4, r8);
        r4 = r4 + 1;
        goto L3
    L9:
        i().set(r3, f92666e.d(r7, 1152921504606846976L));
        return r3;
    }

    private final LockFreeTaskQueueCore c(long r5) {
        AtomicReferenceFieldUpdater r3 = h();
    L3:
        LockFreeTaskQueueCore r4 = (LockFreeTaskQueueCore) r3.get(this);
        if (r4 != null) goto L5;
        androidx.concurrent.futures.a.a(h(), this, null, b(r5));
        goto L3
    L5:
        return r4;
    }

    private final LockFreeTaskQueueCore e(int r3, Object r4) {
        Object r5 = f().get(this.f92672c & r3);
        if ((r5 instanceof Placeholder) == true) goto L5;
        return null;
    L5:
        if (((Placeholder) r5).f92674a != r3) goto L10;
        f().set(r3 & this.f92672c, r4);
        return this;
    L10:
        return null;
    }

    private final /* synthetic */ AtomicReferenceArray f() {
        return this.f92673d;
    }

    private static final /* synthetic */ AtomicReferenceFieldUpdater h() {
        return f92667f;
    }

    private static final /* synthetic */ AtomicLongFieldUpdater i() {
        return f92668g;
    }

    private final long k() {
        AtomicLongFieldUpdater r3 = i();
    L3:
        long r4 = r3.get(this);
        if ((r4 & 1152921504606846976L) != 0) goto L5;
        long r5 = 1152921504606846976L | r4;
        if (r3.compareAndSet(this, r4, r5) == false) goto L3;
        return r5;
    L5:
        return r4;
    }

    private final LockFreeTaskQueueCore n(int r8, int r9) {
        AtomicLongFieldUpdater r10 = i();
    L3:
        long r3 = r10.get(this);
        int r6 = (int) (1073741823 & r3);
        if ((1152921504606846976L & r3) != 0) goto L6;
        if (i().compareAndSet(this, r3, f92666e.b(r3, r9)) == false) goto L3;
        f().set(this.f92672c & r6, null);
        return null;
    L6:
        return l();
    }

    public final int a(Object r13) {
        AtomicLongFieldUpdater r3 = i();
    L3:
        long r4 = r3.get(this);
        if ((3458764513820540928L & r4) != 0) goto L6;
        int r5 = (int) (1073741823 & r4);
        int r9 = (int) ((1152921503533105152L & r4) >> 30);
        int r10 = this.f92672c;
        if (((r9 + 2) & r10) == (r5 & r10)) goto L9;
        if (this.f92671b == true) goto L19;
        if (f().get(r9 & r10) == null) goto L19;
        int r6 = this.f92670a;
        if (r6 < 1024) goto L18;
        if (((r9 - r5) & 1073741823) <= (r6 >> 1)) goto L3;
    L18:
        return 1;
    L19:
        int r7 = (r9 + 1) & 1073741823;
        if (i().compareAndSet(this, r4, f92666e.c(r4, r7)) == false) goto L3;
        f().set(r9 & r10, r13);
        LockFreeTaskQueueCore r8 = this;
    L23:
        if ((i().get(r8) & 1152921504606846976L) == 0) goto L26;
        r8 = r8.l().e(r9, r13);
        if (r8 != null) goto L23;
        return 0;
    L26:
        return 0;
    L9:
        return 1;
    L6:
        return f92666e.a(r4);
    }

    public final boolean d() {
        AtomicLongFieldUpdater r3 = i();
    L3:
        long r4 = r3.get(this);
        if ((r4 & 2305843009213693952L) != 0) goto L5;
        if ((1152921504606846976L & r4) != 0) goto L8;
        if (r3.compareAndSet(this, r4, 2305843009213693952L | r4) == false) goto L3;
        return true;
    L8:
        return false;
    L5:
        return true;
    }

    public final int g() {
        long r3 = i().get(this);
        int r4 = (int) (1073741823 & r3);
        return (((int) ((r3 & 1152921503533105152L) >> 30)) - r4) & 1073741823;
    }

    public final boolean j() {
        long r3 = i().get(this);
        if (((int) (1073741823 & r3)) != ((int) ((r3 & 1152921503533105152L) >> 30))) goto L6;
        return true;
    L6:
        return false;
    }

    public final LockFreeTaskQueueCore l() {
        return c(k());
    }

    public final Object m() {
        AtomicLongFieldUpdater r3 = i();
    L3:
        long r4 = r3.get(this);
        if ((1152921504606846976L & r4) != 0) goto L6;
        int r7 = (int) (1073741823 & r4);
        int r5 = this.f92672c;
        if ((((int) ((1152921503533105152L & r4) >> 30)) & r5) == (r5 & r7)) goto L9;
        Object r9 = f().get(this.f92672c & r7);
        if (r9 == null) goto L13;
        if ((r9 instanceof Placeholder) == true) goto L17;
        int r10 = (r7 + 1) & 1073741823;
        if (i().compareAndSet(this, r4, f92666e.b(r4, r10)) == true) goto L20;
        if (this.f92671b == false) goto L3;
        LockFreeTaskQueueCore<E> r6 = this;
    L25:
        r6 = r6.n(r7, r10);
        if (r6 != null) goto L25;
        return r9;
    L20:
        f().set(this.f92672c & r7, null);
        return r9;
    L17:
        return null;
    L13:
        if (this.f92671b == false) goto L3;
        return null;
    L9:
        return null;
    L6:
        return f92669h;
    }
}
