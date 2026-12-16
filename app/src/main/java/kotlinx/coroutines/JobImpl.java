package kotlinx.coroutines;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\n\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\tR\u0014\u0010\u0014\u001a\u00020\u00078PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\t¨\u0006\u0015"}, d2 = {"Lkotlinx/coroutines/JobImpl;", "Lkotlinx/coroutines/JobSupport;", "Lkotlinx/coroutines/CompletableJob;", "Lkotlinx/coroutines/Job;", "parent", "<init>", "(Lkotlinx/coroutines/Job;)V", "", "Y0", "()Z", CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, "", "exception", "a", "(Ljava/lang/Throwable;)Z", "c", "Z", "c0", "handlesException", "e0", "onCancelComplete", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@PublishedApi
public class JobImpl extends JobSupport implements CompletableJob {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f91158c;

    public JobImpl(Job r3) {
        super(true);
        n0(r3);
        this.f91158c = Y0();
    }

    private final boolean Y0() {
        ChildHandle r3 = h0();
        if ((r3 instanceof ChildHandleNode) == false) goto L5;
        ChildHandleNode r4 = (ChildHandleNode) r3;
    L7:
        if (r4 == null) goto L22;
        JobSupport r5 = r4.t();
        if (r5 == null) goto L22;
    L12:
        if (r5.c0() == true) goto L13;
        ChildHandle r6 = r5.h0();
        if ((r6 instanceof ChildHandleNode) == false) goto L18;
        ChildHandleNode r7 = (ChildHandleNode) r6;
    L19:
        if (r7 == null) goto L22;
        r5 = r7.t();
        if (r5 != null) goto L12;
    L18:
        r7 = null;
        goto L19
    L13:
        return true;
    L22:
        return false;
    L5:
        r4 = null;
        goto L7
    }

    @Override // kotlinx.coroutines.CompletableJob
    public boolean a(Throwable r5) {
        return t0(new CompletedExceptionally(r5, false, 2, null));
    }

    @Override // kotlinx.coroutines.JobSupport
    public boolean c0() {
        return this.f91158c;
    }

    @Override // kotlinx.coroutines.CompletableJob
    public boolean complete() {
        return t0(Unit.f86163a);
    }

    @Override // kotlinx.coroutines.JobSupport
    public boolean e0() {
        return true;
    }
}
