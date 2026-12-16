package kotlin.ranges;

import androidx.collection.a;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.ULong;
import kotlin.internal.UProgressionUtilKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0017\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010 \u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b\"\u0010\u001c¨\u0006%"}, d2 = {"Lkotlin/ranges/ULongProgression;", "", "Lkotlin/ULong;", "start", "endInclusive", "", "step", "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "iterator", "()Ljava/util/Iterator;", "", "isEmpty", "()Z", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "J", "e", "()J", "first", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f", "last", "c", "getStep", "d", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ULongProgression implements Iterable<ULong>, KMappedMarker {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Companion f86729d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f86730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f86731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f86732c;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/ranges/ULongProgression$Companion;", "", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f86729d = new Companion(null);
    }

    public /* synthetic */ ULongProgression(long r3, long r4, long r5, DefaultConstructorMarker r7) {
        this(r3, r4, r5);
    }

    public final long e() {
        return this.f86730a;
    }

    public boolean equals(Object r5) {
        if ((r5 instanceof ULongProgression) == true) goto L5;
        return false;
    L5:
        if (isEmpty() == true) goto L7;
    L8:
        ULongProgression r6 = (ULongProgression) r5;
        if (this.f86730a == r6.f86730a) goto L11;
        return false;
    L11:
        if (this.f86731b == r6.f86731b) goto L13;
        return false;
    L13:
        if (this.f86732c != r6.f86732c) goto L21;
        return true;
    L21:
        return false;
    L7:
        if (((ULongProgression) r5).isEmpty() == false) goto L8;
        return true;
    }

    public final long f() {
        return this.f86731b;
    }

    public int hashCode() {
        if (isEmpty() == false) goto L6;
        return -1;
    L6:
        long r3 = this.f86730a;
        int r4 = ((int) ULong.b(r3 ^ ULong.b(r3 >>> 32))) * 31;
        long r5 = this.f86731b;
        int r6 = (r4 + ((int) ULong.b(r5 ^ ULong.b(r5 >>> 32)))) * 31;
        long r7 = this.f86732c;
        return r6 + ((int) ((r7 >>> 32) ^ r7));
    }

    public boolean isEmpty() {
        long r3 = this.f86732c;
        long r4 = this.f86730a;
        long r5 = this.f86731b;
        if (r3 <= 0) goto L9;
        if (a.a(r4, r5) <= 0) goto L7;
        return true;
    L7:
        return false;
    L9:
        if (a.a(r4, r5) >= 0) goto L11;
        return true;
    L11:
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator<ULong> iterator() {
        return new ULongProgressionIterator(this.f86730a, this.f86731b, this.f86732c, null);
    }

    public String toString() {
        if (this.f86732c <= 0) goto L7;
        StringBuilder r3 = new StringBuilder();
        r3.append(ULong.f(this.f86730a));
        r3.append("..");
        r3.append(ULong.f(this.f86731b));
        r3.append(" step ");
        long r4 = this.f86732c;
    L5:
        r3.append(r4);
        return r3.toString();
    L7:
        r3 = new StringBuilder();
        r3.append(ULong.f(this.f86730a));
        r3.append(" downTo ");
        r3.append(ULong.f(this.f86731b));
        r3.append(" step ");
        r4 = -this.f86732c;
        goto L5
    }

    private ULongProgression(long r3, long r5, long r7) {
        if (r7 == 0) goto L11;
        if (r7 == Long.MIN_VALUE) goto L9;
        this.f86730a = r3;
        this.f86731b = UProgressionUtilKt.c(r3, r5, r7);
        this.f86732c = r7;
        return;
    L9:
        throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
    L11:
        throw new IllegalArgumentException("Step must be non-zero.");
    }
}
