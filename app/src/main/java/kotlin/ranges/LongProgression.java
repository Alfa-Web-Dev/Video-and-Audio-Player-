package kotlin.ranges;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.LongIterator;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0016\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\u001b¨\u0006$"}, d2 = {"Lkotlin/ranges/LongProgression;", "", "", "start", "endInclusive", "step", "<init>", "(JJJ)V", "Lkotlin/collections/LongIterator;", "g", "()Lkotlin/collections/LongIterator;", "", "isEmpty", "()Z", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "J", "e", "()J", "first", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f", "last", "c", "getStep", "d", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class LongProgression implements Iterable<Long>, KMappedMarker {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Companion f86705d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f86706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f86707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f86708c;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/ranges/LongProgression$Companion;", "", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f86705d = new Companion(null);
    }

    public LongProgression(long r3, long r5, long r7) {
        if (r7 == 0) goto L11;
        if (r7 == Long.MIN_VALUE) goto L9;
        this.f86706a = r3;
        this.f86707b = ProgressionUtilKt.d(r3, r5, r7);
        this.f86708c = r7;
        return;
    L9:
        throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
    L11:
        throw new IllegalArgumentException("Step must be non-zero.");
    }

    public final long e() {
        return this.f86706a;
    }

    public boolean equals(Object r5) {
        if ((r5 instanceof LongProgression) == true) goto L5;
        return false;
    L5:
        if (isEmpty() == true) goto L7;
    L8:
        LongProgression r6 = (LongProgression) r5;
        if (this.f86706a == r6.f86706a) goto L11;
        return false;
    L11:
        if (this.f86707b == r6.f86707b) goto L13;
        return false;
    L13:
        if (this.f86708c != r6.f86708c) goto L21;
        return true;
    L21:
        return false;
    L7:
        if (((LongProgression) r5).isEmpty() == false) goto L8;
        return true;
    }

    public final long f() {
        return this.f86707b;
    }

    public LongIterator g() {
        return new LongProgressionIterator(this.f86706a, this.f86707b, this.f86708c);
    }

    public int hashCode() {
        if (isEmpty() == false) goto L6;
        return -1;
    L6:
        long r3 = 31;
        long r4 = this.f86706a;
        long r5 = this.f86707b;
        long r6 = r3 * (((r4 ^ (r4 >>> 32)) * r3) + (r5 ^ (r5 >>> 32)));
        long r7 = this.f86708c;
        return (int) (r6 + (r7 ^ (r7 >>> 32)));
    }

    public boolean isEmpty() {
        long r3 = this.f86708c;
        long r4 = this.f86706a;
        long r5 = this.f86707b;
        if (r3 <= 0) goto L9;
        if (r4 <= r5) goto L7;
        return true;
    L7:
        return false;
    L9:
        if (r4 >= r5) goto L11;
        return true;
    L11:
        return false;
    }

    @Override // java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator<Long> iterator() {
        return g();
    }

    public String toString() {
        if (this.f86708c <= 0) goto L7;
        StringBuilder r3 = new StringBuilder();
        r3.append(this.f86706a);
        r3.append("..");
        r3.append(this.f86707b);
        r3.append(" step ");
        long r4 = this.f86708c;
    L5:
        r3.append(r4);
        return r3.toString();
    L7:
        r3 = new StringBuilder();
        r3.append(this.f86706a);
        r3.append(" downTo ");
        r3.append(this.f86707b);
        r3.append(" step ");
        r4 = -this.f86708c;
        goto L5
    }
}
