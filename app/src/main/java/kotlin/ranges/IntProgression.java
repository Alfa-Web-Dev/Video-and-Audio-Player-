package kotlin.ranges;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.IntIterator;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0016\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0013R\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u0013¨\u0006\""}, d2 = {"Lkotlin/ranges/IntProgression;", "", "", "start", "endInclusive", "step", "<init>", "(III)V", "Lkotlin/collections/IntIterator;", CmcdData.STREAMING_FORMAT_HLS, "()Lkotlin/collections/IntIterator;", "", "isEmpty", "()Z", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "I", "e", "first", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f", "last", "c", "g", "d", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class IntProgression implements Iterable<Integer>, KMappedMarker {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Companion f86695d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f86696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f86697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f86698c;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lkotlin/ranges/IntProgression$Companion;", "", "<init>", "()V", "", "rangeStart", "rangeEnd", "step", "Lkotlin/ranges/IntProgression;", "a", "(III)Lkotlin/ranges/IntProgression;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final IntProgression a(int r3, int r4, int r5) {
            return new IntProgression(r3, r4, r5);
        }

        private Companion() {
        }
    }

    static {
        f86695d = new Companion(null);
    }

    public IntProgression(int r3, int r4, int r5) {
        if (r5 == 0) goto L11;
        if (r5 == Integer.MIN_VALUE) goto L9;
        this.f86696a = r3;
        this.f86697b = ProgressionUtilKt.c(r3, r4, r5);
        this.f86698c = r5;
        return;
    L9:
        throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
    L11:
        throw new IllegalArgumentException("Step must be non-zero.");
    }

    public final int e() {
        return this.f86696a;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof IntProgression) == true) goto L5;
        return false;
    L5:
        if (isEmpty() == true) goto L7;
    L8:
        IntProgression r4 = (IntProgression) r3;
        if (this.f86696a == r4.f86696a) goto L11;
        return false;
    L11:
        if (this.f86697b == r4.f86697b) goto L13;
        return false;
    L13:
        if (this.f86698c != r4.f86698c) goto L21;
        return true;
    L21:
        return false;
    L7:
        if (((IntProgression) r3).isEmpty() == false) goto L8;
        return true;
    }

    public final int f() {
        return this.f86697b;
    }

    public final int g() {
        return this.f86698c;
    }

    public IntIterator h() {
        return new IntProgressionIterator(this.f86696a, this.f86697b, this.f86698c);
    }

    public int hashCode() {
        if (isEmpty() == false) goto L7;
        return -1;
    L7:
        return (((this.f86696a * 31) + this.f86697b) * 31) + this.f86698c;
    }

    public boolean isEmpty() {
        if (this.f86698c <= 0) goto L9;
        if (this.f86696a <= this.f86697b) goto L7;
        return true;
    L7:
        return false;
    L9:
        if (this.f86696a >= this.f86697b) goto L11;
        return true;
    L11:
        return false;
    }

    @Override // java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator<Integer> iterator() {
        return h();
    }

    public String toString() {
        if (this.f86698c <= 0) goto L7;
        StringBuilder r3 = new StringBuilder();
        r3.append(this.f86696a);
        r3.append("..");
        r3.append(this.f86697b);
        r3.append(" step ");
        int r4 = this.f86698c;
    L5:
        r3.append(r4);
        return r3.toString();
    L7:
        r3 = new StringBuilder();
        r3.append(this.f86696a);
        r3.append(" downTo ");
        r3.append(this.f86697b);
        r3.append(" step ");
        r4 = -this.f86698c;
        goto L5
    }
}
