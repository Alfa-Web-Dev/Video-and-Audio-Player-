package kotlinx.coroutines;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0002\"\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\"\u0014\u0010\t\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006\"\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0006\"\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0006\"\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006\"\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0012¨\u0006\u0015"}, d2 = {"", "g", "(Ljava/lang/Object;)Ljava/lang/Object;", CmcdData.STREAMING_FORMAT_HLS, "Lkotlinx/coroutines/internal/Symbol;", "a", "Lkotlinx/coroutines/internal/Symbol;", "COMPLETING_ALREADY", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "COMPLETING_WAITING_CHILDREN", "c", "COMPLETING_RETRY", "d", "TOO_LATE_TO_CANCEL", "e", "SEALED", "Lkotlinx/coroutines/Empty;", "f", "Lkotlinx/coroutines/Empty;", "EMPTY_NEW", "EMPTY_ACTIVE", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class JobSupportKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Symbol f91183a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Symbol f91184b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Symbol f91185c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Symbol f91186d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Symbol f91187e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Empty f91188f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Empty f91189g = null;

    static {
        f91183a = new Symbol("COMPLETING_ALREADY");
        f91184b = new Symbol("COMPLETING_WAITING_CHILDREN");
        f91185c = new Symbol("COMPLETING_RETRY");
        f91186d = new Symbol("TOO_LATE_TO_CANCEL");
        f91187e = new Symbol("SEALED");
        f91188f = new Empty(false);
        f91189g = new Empty(true);
    }

    public static final /* synthetic */ Symbol a() {
        return f91183a;
    }

    public static final /* synthetic */ Symbol b() {
        return f91185c;
    }

    public static final /* synthetic */ Empty c() {
        return f91189g;
    }

    public static final /* synthetic */ Empty d() {
        return f91188f;
    }

    public static final /* synthetic */ Symbol e() {
        return f91187e;
    }

    public static final /* synthetic */ Symbol f() {
        return f91186d;
    }

    public static final Object g(Object r3) {
        if ((r3 instanceof Incomplete) == true) goto L5;
        return r3;
    L5:
        return new IncompleteStateBox((Incomplete) r3);
    }

    public static final Object h(Object r3) {
        if ((r3 instanceof IncompleteStateBox) == false) goto L5;
        IncompleteStateBox r4 = (IncompleteStateBox) r3;
    L6:
        if (r4 == null) goto L11;
        Incomplete r5 = r4.f91149a;
        if (r5 == null) goto L11;
        return r5;
    L11:
        return r3;
    L5:
        r4 = null;
        goto L6
    }
}
